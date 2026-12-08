package com.jwebmp.plugins.jstree;

import com.jwebmp.core.Page;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.plugins.jstree.enumerations.JSTreeClientEvent;
import com.jwebmp.testing.BaseIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Serves a rendered page over HTTP using the shared testlib fixture and asserts on the fetched response body.
 */
class JSTreeIntegrationTest extends BaseIntegrationTest {

    @Override
    protected String htmlSupplier() {
        JSTree<?> tree = new JSTree<>();
        tree.setID("served");
        JSTreeListItem<?> root = new JSTreeListItem<>("Served root");
        tree.addRoot(root);
        root.asParent().addItem("Served child", null);
        tree.enableCheckBoxes().enableChangedEvents();
        tree.onClientEvent(JSTreeClientEvent.SelectNode, "console.log(data.node.id);");

        Page<?> page = new Page<>();
        page.getOptions().setDynamicRender(false);
        page.getBody().add(new DivSimple<>().add(tree));
        // the dynamic script servlet is not part of this module, so inline the script the page serves for its components
        return page.toString(true).replace("</body>", "<script>" + page.renderJavascript() + "</script></body>");
    }

    @Test
    @DisplayName("Served page contains the tree and its serialised options")
    void servedPageCarriesTheTree() throws Exception {
        runHttpServerSmoke("Served child");
    }

    @Override
    protected void validateComponentConsistency(String html) {
        super.validateComponentConsistency(html);
        assertTrue(html.contains("<li>Served root"), html);
        assertTrue(html.contains("$(\"#served\").jstree("), html);
        assertTrue(html.contains("\"plugins\" : [ \"checkbox\", \"changed\" ]"), html);
        assertTrue(html.contains("$(\"#served\").on(\"select_node.jstree\""), html);
    }
}
