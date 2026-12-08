package com.jwebmp.plugins.jstree;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.jstree.enumerations.JSTreeClientEvent;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.core.http.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Serves a rendered JWebMP page that uses {@link JSTree} from a Vert.x HTTP server and, when a Chromium based browser is
 * installed, drives jsTree in a real headless browser against the jQuery builds that the supported jQuery plugin resolves
 * ({@code jquery ^4.0.0}: 4.0.0 and 4.1.0, with jQuery Migrate 4.0.2).
 * <p>
 * The page is produced by the real page entry point, the browser loads jQuery, jQuery Migrate and jsTree from the same origin,
 * runs the script the page serves for the tree, interacts with the rendered tree and posts a report back to the server.
 * jsTree 3.3.17 declares jQuery 3 as its dependency, so this is what proves that it runs on jQuery 4.
 */
class JSTreeBrowserIntegrationTest {
    private static final JsonMapper JSON = JsonMapper.builder().build();

    private Vertx vertx;
    private HttpServer server;
    private int port;
    private CompletableFuture<String> report;
    private volatile String servedHtml;

    /**
     * The tree that the browser exercises: Root (closed) with Child 1 and Child 2 (which has Grand), Root 2, and a second,
     * empty tree
     */
    static Page<?> page() {
        JSTree<?> tree = new JSTree<>();
        tree.setID("tree");
        JSTreeListItem<?> root = new JSTreeListItem<>("Root");
        root.setID("root");
        tree.addRoot(root);
        JSTreeListItem<?> c1 = new JSTreeListItem<>("Child 1");
        c1.setID("c1");
        JSTreeListItem<?> c2 = new JSTreeListItem<>("Child 2");
        c2.setID("c2");
        JSTreeListItem<?> grand = new JSTreeListItem<>("Grand");
        grand.setID("g1");
        root.getChildItems().add(c1);
        root.getChildItems().add(c2);
        c2.getChildItems().add(grand);
        JSTreeListItem<?> r2 = new JSTreeListItem<>("Root 2");
        r2.setID("r2");
        tree.addRoot(r2);
        tree.enableCheckBoxes().enableChangedEvents();
        tree.getOptions().getCheckbox().setThreeState(true);
        tree.getOptions().getCore().setAnimation(0);
        for (JSTreeClientEvent event : List.of(JSTreeClientEvent.Ready, JSTreeClientEvent.SelectNode, JSTreeClientEvent.OpenNode,
                JSTreeClientEvent.CloseNode, JSTreeClientEvent.Changed)) {
            tree.onClientEvent(event, "window.EV.push('" + event.getEventName().replace(".jstree", "") + ":' + (data.node ? data.node.id : ''));");
        }

        JSTree<?> empty = new JSTree<>();
        empty.setID("empty");

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(tree));
        page.getBody().add(new DivSimple<>().add(empty));
        return page;
    }

    private static String resource(String name) {
        try (InputStream in = JSTreeBrowserIntegrationTest.class.getResourceAsStream("/browser/" + name)) {
            return in == null ? null : new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    /** Page, with the libraries from the server and the interaction script that runs once the tree is ready */
    private static String html(String jquery, boolean migrate) {
        Page<?> page = page();
        String html = page.toString(true);
        String libraries = "<meta charset=\"utf-8\"><link rel=\"stylesheet\" href=\"/lib/jstree-3.3.17-default.min.css\">"
                + "<script src=\"/lib/jquery-" + jquery + ".min.js\"></script>"
                + (migrate ? "<script src=\"/lib/jquery-migrate-4.0.2.js\"></script>" : "")
                + "<script src=\"/lib/jstree-3.3.17.min.js\"></script>";
        String driver = "<script>" + resource("driver.js") + "</script>";
        // the page renders its head after the body, which a browser ignores, so the libraries go in at the start of the body
        return html.replace("<body id=\"body\">", "<body id=\"body\">" + libraries)
                   .replace("</body>", driver + "<script>" + page.renderJavascript() + "</script></body>");
    }

    @BeforeEach
    void startServer() throws Exception {
        report = new CompletableFuture<>();
        vertx = Vertx.vertx();
        server = vertx.createHttpServer().requestHandler(request -> {
            String path = request.path();
            if (request.method() == HttpMethod.POST && path.equals("/result")) {
                request.bodyHandler(body -> {
                    report.complete(body.toString(StandardCharsets.UTF_8));
                    request.response().end();
                });
            } else if (path.equals("/")) {
                // rendered on the test thread: the page entry point must not be called on the event loop
                request.response().putHeader("Content-Type", "text/html; charset=UTF-8").end(servedHtml);
            } else if (path.startsWith("/lib/")) {
                String content = resource(path.substring("/lib/".length()));
                if (content == null || path.contains("..")) {
                    request.response().setStatusCode(404).end();
                } else {
                    request.response()
                           .putHeader("Content-Type", path.endsWith(".css") ? "text/css" : "text/javascript; charset=UTF-8")
                           .end(Buffer.buffer(content.getBytes(StandardCharsets.UTF_8)));
                }
            } else {
                request.response().setStatusCode(404).end();
            }
        });
        server.listen(0, "127.0.0.1").toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        port = server.actualPort();
    }

    @AfterEach
    void stopServer() throws Exception {
        if (vertx != null) {
            vertx.close().toCompletionStage().toCompletableFuture().get(30, TimeUnit.SECONDS);
        }
    }

    /**
     * jQuery 4.0.0 and 4.1.0 with Migrate 4.0.2 are the supported baseline. The Migrate-less runs show that the library does not
     * depend on Migrate's compatibility shims.
     */
    @ParameterizedTest(name = "jQuery {0}, Migrate {1}")
    @CsvSource({"4.0.0, true", "4.1.0, true", "4.0.0, false", "4.1.0, false"})
    void jsTreeRendersAndRaisesItsEventsOnJQuery4(String jquery, boolean migrate, @TempDir Path profile) throws Exception {
        Path browser = findBrowser();
        Assumptions.assumeTrue(browser != null, "No Chromium based browser found, set -Djstree.browser=<path>");
        servedHtml = html(jquery, migrate);

        JsonNode result = runBrowser(browser, profile, "http://127.0.0.1:" + port + "/");

        System.out.println("[jstree-browser] " + result);
        assertEquals(jquery, result.get("jquery").asString(), result.toString());
        assertEquals(migrate ? "4.0.2" : "none", result.get("migrate").asString(), result.toString());
        assertEquals("3.3.17", result.get("jstree").asString(), result.toString());

        for (JsonNode step : result.get("steps")) {
            assertTrue(step.get("ok").asBoolean(), "Step failed: " + step + " in " + result);
        }
        assertTrue(result.get("steps").size() >= 10, result.toString());
        assertEquals(0, result.get("errors").size(), "The page raised errors: " + result.get("errors"));
        // jQuery Migrate reports every deprecated or removed jQuery API that is used: jsTree must not use any
        assertEquals(0, result.get("migrateWarnings").size(), "jQuery Migrate warnings: " + result.get("migrateWarnings"));

        String events = result.get("events").toString();
        for (String expected : List.of("\"ready:\"", "\"open_node:root\"", "\"close_node:root\"", "\"select_node:r2\"", "\"changed:r2\"",
                "\"select_node:c1\"")) {
            assertTrue(events.contains(expected), expected + " missing in " + events);
        }
    }

    private JsonNode runBrowser(Path browser, Path profile, String url) throws Exception {
        Process process = new ProcessBuilder(browser.toString(), "--headless=new", "--disable-gpu", "--no-sandbox", "--no-first-run",
                "--disable-extensions", "--user-data-dir=" + profile.toAbsolutePath(), url)
                .redirectErrorStream(true)
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .start();
        try {
            String body = report.get(60, TimeUnit.SECONDS);
            return JSON.readTree(body);
        } finally {
            process.descendants().forEach(ProcessHandle::destroyForcibly);
            process.destroyForcibly();
            process.waitFor(30, TimeUnit.SECONDS);
            deleteQuietly(profile);
        }
    }

    private static void deleteQuietly(Path directory) {
        try (var files = Files.walk(directory)) {
            files.sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        } catch (Exception ignored) {
            // the temporary directory is removed by JUnit as well
        }
    }

    private static Path findBrowser() {
        String configured = System.getProperty("jstree.browser");
        List<String> candidates = configured != null
                ? List.of(configured)
                : List.of(
                        "C:/Program Files/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Google/Chrome/Application/chrome.exe",
                        "C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe",
                        "/usr/bin/google-chrome",
                        "/usr/bin/chromium",
                        "/usr/bin/chromium-browser");
        return candidates.stream().map(Path::of).filter(Files::isExecutable).findFirst().orElse(null);
    }
}
