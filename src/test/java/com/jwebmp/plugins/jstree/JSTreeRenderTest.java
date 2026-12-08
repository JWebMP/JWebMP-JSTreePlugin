package com.jwebmp.plugins.jstree;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.jstree.enumerations.JSTreeClientEvent;
import com.jwebmp.plugins.jstree.options.JSTreeNodeJS;
import com.jwebmp.plugins.jstree.options.JSTreeNodeOptions;
import com.jwebmp.plugins.jstree.options.JSTreeTypesOptions;
import com.jwebmp.plugins.jstree.themes.JSTreeDefaultDarkTheme;
import com.jwebmp.plugins.jstree.themes.JSTreeDefaultTheme;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Renders the component through the real page entry point and asserts on the observable output: the markup the page
 * serves and the script the page serves for its components.
 */
class JSTreeRenderTest {

    /** A tree subclass, proves that the fluent setters return the concrete self type */
    static class MyTree extends JSTree<MyTree> {
    }

    private static Page<?> pageWith(JSTree<?> tree) {
        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(tree));
        return page;
    }

    private static String html(JSTree<?> tree) {
        return pageWith(tree).toString(true);
    }

    private static String script(JSTree<?> tree) {
        return pageWith(tree).renderJavascript().toString();
    }

    private static JSTree<?> sampleTree(String id) {
        JSTree<?> tree = new JSTree<>();
        tree.setID(id);
        JSTreeListItem<?> root = new JSTreeListItem<>("Root");
        tree.addRoot(root);
        root.asParent().addItem("Child 1", null);
        root.getChildItems().addItem("Child 2", new JSTreeNodeOptions<>().setOpened(true).setSelected(true).setIcon("fa fa-folder"));
        return tree;
    }

    @Test
    void rendersTheTreeMarkupAsNestedLists() {
        String html = html(sampleTree("tree1"));

        assertTrue(html.contains("id=\"tree1\""), html);
        assertTrue(html.contains("<ul>"), html);
        assertTrue(html.contains("<li>Root"), html);
        assertTrue(html.contains("<li>Child 1</li>"), html);
        assertTrue(html.contains("Child 2"), html);
        // the node options travel in the data-jstree attribute that the library reads from the markup
        assertTrue(html.contains("data-jstree="), html);
        assertTrue(html.contains("opened"), html);
        assertTrue(html.contains("fa fa-folder"), html);
        // the children are nested in the root item, not siblings of it
        assertTrue(html.indexOf("<li>Root") < html.indexOf("<li>Child 1</li>"), html);
        assertTrue(html.indexOf("<li>Child 1</li>") < html.indexOf("</li>", html.indexOf("Child 2")) + 1, html);
    }

    @Test
    void rendersTheJsTreeInitialisationWithItsPlugins() {
        JSTree<?> tree = sampleTree("tree2");
        tree.enableCheckBoxes().enableChangedEvents().enableClientSideSorting().enableWholeRowSelection().enableForcedUniqueness();
        tree.enableStateKeeping("tree2-state");

        String js = script(tree);

        assertTrue(js.contains("$(\"#tree2\").jstree("), js);
        assertTrue(js.contains("\"plugins\" : [ \"checkbox\", \"changed\", \"sort\", \"wholerow\", \"unique\", \"state\" ]"), js);
        assertTrue(js.contains("\"state\""), js);
        assertTrue(js.contains("\"key\" : \"tree2-state\""), js);
        assertTrue(js.contains("\"keep_selected_style\" : false"), js);
    }

    @Test
    void pluginsAreEnabledOnlyOnce() {
        JSTree<?> tree = sampleTree("tree3");
        tree.enableCheckBoxes();
        tree.enableCheckBoxes();
        tree.getOptions().getCheckbox().setThreeState(true);
        tree.getOptions().addPlugin(com.jwebmp.plugins.jstree.enumerations.JSTreePlugins.Checkbox);

        String js = script(tree);

        assertEquals(1, js.split("\"checkbox\"", -1).length - 1 - (js.contains("\"checkbox\" : {") ? 1 : 0), js);
        assertTrue(js.contains("\"plugins\" : [ \"checkbox\" ]"), js);
        assertTrue(js.contains("\"three_state\" : true"), js);
    }

    @Test
    void clientHandlersAreBoundBeforeTheTreeIsCreated() {
        JSTree<?> tree = sampleTree("tree4");
        tree.onClientEvent(JSTreeClientEvent.SelectNode, "window.selected = data.node.id;");
        tree.onClientEvent(JSTreeClientEvent.OpenNode, "window.opened = data.node.id;");
        tree.onClientEvent("close_node", "window.closed = data.node.id;");

        String js = script(tree);

        int select = js.indexOf("$(\"#tree4\").on(\"select_node.jstree\"");
        int open = js.indexOf("$(\"#tree4\").on(\"open_node.jstree\"");
        int close = js.indexOf("$(\"#tree4\").on(\"close_node.jstree\"");
        int create = js.indexOf("$(\"#tree4\").jstree(");
        assertTrue(select >= 0 && open > select && close > open && create > close, js);
        assertTrue(js.contains("window.selected = data.node.id;"), js);
        assertTrue(js.contains("function (event, data) {"), js);
    }

    @Test
    void scriptIsRebuiltFromTheCurrentOptionsOnEveryRender() {
        JSTree<?> tree = sampleTree("tree5");
        Page<?> page = pageWith(tree);
        String first = page.renderJavascript().toString();
        assertFalse(first.contains("\"multiple\""), first);

        tree.getOptions().getCore().setMultiple(false).setAnimation(0);
        String second = page.renderJavascript().toString();

        assertTrue(second.contains("\"multiple\" : false"), second);
        assertTrue(second.contains("\"animation\" : 0"), second);
        assertEquals(1, second.split("\\$\\(\"#tree5\"\\)\\.jstree\\(", -1).length - 1, "the tree must be created once: " + second);
    }

    @Test
    void themesSelectThemeNameOption() {
        JSTree<?> dark = sampleTree("dark");
        dark.setTheme(new JSTreeDefaultDarkTheme());
        assertTrue(script(dark).contains("\"name\" : \"default-dark\""), script(dark));

        JSTree<?> normal = sampleTree("normal");
        normal.setTheme(new JSTreeDefaultTheme());
        assertFalse(script(normal).contains("\"themes\""), script(normal));
    }

    @Test
    void typesAreRegisteredWithTheirPlugin() {
        JSTree<?> tree = sampleTree("typed");
        JSTreeTypesOptions<?> folder = tree.registerType("folder", new JSTreeTypesOptions<>("fa fa-folder"));
        folder.setMaxDepth(3).setValidChildren(java.util.List.of("file"));

        String js = script(tree);

        assertTrue(js.contains("\"plugins\" : [ \"types\" ]"), js);
        assertTrue(js.contains("\"types\""), js);
        assertTrue(js.contains("\"folder\""), js);
        assertTrue(js.contains("\"icon\" : \"fa fa-folder\""), js);
        assertTrue(js.contains("\"max_depth\" : 3"), js);
        assertTrue(js.contains("\"valid_children\" : [ \"file\" ]"), js);
    }

    @Test
    void asyncTreeLoadsItsDataFromTheDataServlet() {
        JSTree<?> tree = new JSTree<>();
        tree.setID("lazy");
        tree.enableAjaxDataChildrenLazyLoading(SampleData.class).setMove(true);

        String js = script(tree);
        String html = html(tree);

        String url = "jwdata?component=" + SampleData.class.getCanonicalName().replace('.', '_');
        assertTrue(js.contains("\"url\" : \"" + url + "\""), js);
        assertTrue(js.contains("\"type\" : \"POST\""), js);
        assertTrue(js.contains("\"massload\""), js);
        assertTrue(js.contains("\"plugins\" : [ \"massload\", \"state\" ]"), js);
        // the data comes from the servlet, so there is no static list
        assertFalse(html.contains("<ul>"), html);
    }

    @Test
    void nodeDataSerialisesToJsTreeJson() {
        SampleData data = new SampleData();
        data.getNodes().add(new JSTreeNodeJS<>().setId("n1").setText("Node 1").setTypeName("folder"));
        JSTreeNodeJS<?> lazy = new JSTreeNodeJS<>().setId("n2").setText("Node 2");
        lazy.getChildNodes().getNodes().add(new JSTreeNodeJS<>().setId("n3").setText("Node 3"));
        data.getNodes().add(lazy);

        String json = data.toString();

        assertTrue(json.startsWith("["), json);
        assertTrue(json.contains("\"id\" : \"n1\"") && json.contains("\"text\" : \"Node 1\""), json);
        assertTrue(json.contains("\"type\" : \"folder\""), json);
        // a node that has children is lazily loadable
        assertTrue(json.contains("\"children\" : true"), json);
        assertEquals("n3", data.findNode("n2").getChildNodes().findNode("n3").getId());
    }

    @Test
    @DisplayName("Fluent setters return the concrete self type")
    void fluentSettersReturnSelf() {
        MyTree tree = new MyTree();
        MyTree same = tree.enableCheckBoxes().enableChangedEvents().enableForcedUniqueness().setRenderAsync(SampleData.class);
        assertSame(tree, same);
        assertSame(tree, tree.onClientEvent(JSTreeClientEvent.Ready, "x();"));
        assertSame(tree, tree.setTheme(new JSTreeDefaultDarkTheme()));

        JSTreeNodeJS<?> node = new JSTreeNodeJS<>();
        assertSame(node, node.setId("a").setText("b").setTypeName("c"));
        JSTreeListItem<?> item = new JSTreeListItem<>("x");
        assertSame(item, item.setAsLink(true).setAsParent(true));
    }

    // ---------------------------------------------------------------------------------------------------------------
    // negative and boundary cases
    // ---------------------------------------------------------------------------------------------------------------

    @Test
    void emptyTreeRendersAnEmptyListAndAValidInitialisation() {
        JSTree<?> tree = new JSTree<>();
        tree.setID("empty");

        String html = html(tree);
        String js = script(tree);

        assertTrue(html.contains("<ul></ul>"), html);
        assertFalse(html.contains("<li"), html);
        assertTrue(html.contains("id=\"empty\""), html);
        assertTrue(js.contains("$(\"#empty\").jstree();"), js);
        assertFalse(js.contains("\"plugins\""), js);
    }

    @Test
    void asyncRenderingWithoutADataProviderIsRejected() {
        JSTree<?> tree = new JSTree<>();
        assertThrows(NullPointerException.class, () -> tree.setRenderAsync(null));
        assertThrows(NullPointerException.class, () -> tree.enableAjaxDataChildrenLazyLoading(null));
        // the failed calls must not leave the tree half configured
        assertFalse(tree.getOptions().getPlugins().contains(com.jwebmp.plugins.jstree.enumerations.JSTreePlugins.Massload));
    }

    @Test
    void searchWithoutADataProviderIsDoneInTheBrowser() {
        JSTree<?> tree = sampleTree("search");
        tree.enableSearch().setCaseSensitive(false);

        String js = script(tree);

        assertTrue(js.contains("\"plugins\" : [ \"search\" ]"), js);
        assertTrue(js.contains("\"search\""), js);
        assertTrue(js.contains("\"case_sensitive\" : false"), js);
        assertFalse(js.contains("jwdata"), js);
    }

    @Test
    void searchWithADataProviderUsesTheDataServlet() {
        JSTree<?> tree = sampleTree("searchAsync");
        tree.setRenderAsync(SampleData.class);
        tree.enableSearch();

        String js = script(tree);

        assertTrue(js.contains("jwdata?component=" + SampleData.class.getCanonicalName().replace('.', '_')), js);
    }

    @Test
    void invalidClientHandlersAreRejected() {
        JSTree<?> tree = new JSTree<>();
        assertThrows(IllegalArgumentException.class, () -> tree.onClientEvent("  ", "x();"));
        assertThrows(IllegalArgumentException.class, () -> tree.onClientEvent("select_node", null));
        assertThrows(NullPointerException.class, () -> tree.onClientEvent((JSTreeClientEvent) null, "x();"));
        assertTrue(tree.getFeature().getClientHandlers().isEmpty());
    }

    @Test
    void unknownNodeIsNotFound() {
        SampleData data = new SampleData();
        assertTrue(data.getNodes().isEmpty());
        assertNull(data.findNode("missing"));
        data.getNodes().add(new JSTreeNodeJS<>().setId("only").setText("Only"));
        assertNull(data.findNode("missing"));
        assertNotNull(data.findNode("only"));
    }

    /** A data provider as an application would write it */
    public static class SampleData extends JSTreeData<SampleData> {
        @Override
        public StringBuilder renderData() {
            return new StringBuilder(toString());
        }

        @Override
        public StringBuilder renderMassLoad() {
            return new StringBuilder("{}");
        }
    }
}
