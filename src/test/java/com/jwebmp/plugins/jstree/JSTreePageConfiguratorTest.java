package com.jwebmp.plugins.jstree;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.services.IPageConfigurator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JSTreePageConfiguratorTest {

    @Test
    void declaresTheNpmPackageAtItsCurrentStableVersion() {
        TsDependency dependency = JSTreePageConfigurator.class.getAnnotation(TsDependency.class);
        assertNotNull(dependency);
        assertEquals("jstree", dependency.value());
        assertEquals("^3.3.17", dependency.version());
    }

    @Test
    void scriptAndStylesheetsUseThePathsThatShipInTheNpmPackage() {
        NgScript script = JSTreePageConfigurator.class.getAnnotation(NgScript.class);
        assertEquals("node_modules/jstree/dist/jstree.min.js", script.value());
        // jQuery (sortOrder 1) and jQuery Migrate (sortOrder 2) must be loaded before the plugin
        assertTrue(script.sortOrder() > 2, "jstree must load after jQuery and jQuery Migrate");

        NgStyleSheet[] css = JSTreePageConfigurator.class.getAnnotationsByType(NgStyleSheet.class);
        assertEquals(2, css.length);
        assertEquals("node_modules/jstree/dist/themes/default/style.min.css", css[0].value());
        assertEquals("node_modules/jstree/dist/themes/default-dark/style.min.css", css[1].value());
        // the old bower_components paths do not exist any more
        for (NgStyleSheet sheet : css) {
            assertFalse(sheet.value().contains("bower_components"));
        }
    }

    @Test
    void isDiscoveredThroughTheServiceLoader() {
        var descriptor = JSTreePageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must run as a named JPMS module");
        boolean provided = descriptor.provides().stream()
                .filter(p -> p.service().equals(IPageConfigurator.class.getName()))
                .anyMatch(p -> p.providers().contains(JSTreePageConfigurator.class.getName()));
        assertTrue(provided, "module-info must provide JSTreePageConfigurator as an IPageConfigurator");
        // and the META-INF/services entry used on the classpath names the same class
        try (var in = JSTreePageConfigurator.class.getResourceAsStream(
                "/META-INF/services/" + IPageConfigurator.class.getName())) {
            assertNotNull(in);
            assertEquals(JSTreePageConfigurator.class.getName(), new String(in.readAllBytes()).trim());
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }

    @Test
    void canBeSwitchedOff() {
        try {
            JSTreePageConfigurator.setEnabled(false);
            assertFalse(new JSTreePageConfigurator().enabled());
        } finally {
            JSTreePageConfigurator.setEnabled(true);
        }
        assertTrue(JSTreePageConfigurator.isEnabled());
    }
}
