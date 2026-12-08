// Runs in the browser once jsTree reports ready. Interacts with the rendered tree and posts a report to the test server.
(function () {
    window.EV = [];
    var report = {
        jquery: $.fn.jquery,
        migrate: $.migrateVersion || 'none',
        jstree: $.jstree && $.jstree.version,
        steps: [],
        errors: [],
        migrateWarnings: [],
        events: window.EV
    };
    window.addEventListener('error', function (e) { report.errors.push(String(e.message)); });
    window.addEventListener('unhandledrejection', function (e) { report.errors.push(String(e.reason)); });
    var finished = false;

    function step(name, fn) {
        try {
            report.steps.push({name: name, ok: true, detail: (fn(), '')});
        } catch (e) {
            report.steps.push({name: name, ok: false, detail: String(e)});
        }
    }
    function expect(cond, message) { if (!cond) { throw new Error(message); } }
    // a native click dispatches a real DOM click event, which jsTree's jQuery handlers receive
    function click(selector) {
        var el = document.querySelector(selector);
        expect(el, 'no element ' + selector);
        el.click();
    }
    function tree() { return $('#tree').jstree(true); }

    function finish() {
        if (finished) { return; }
        finished = true;
        report.migrateWarnings = ($.migrateWarnings || []).slice();
        fetch('/result', {method: 'POST', body: JSON.stringify(report)});
    }

    function run() {
        step('renders the tree markup', function () {
            expect($('#tree').hasClass('jstree'), 'container has no jstree class');
            expect($('#tree .jstree-anchor').length === 2, 'expected 2 visible nodes, got ' + $('#tree .jstree-anchor').length);
            expect($('#root').hasClass('jstree-closed'), 'root should be closed');
            expect($('#tree .jstree-checkbox').length === 2, 'checkbox plugin did not render');
            expect($('#root > a').text().trim() === 'Root', 'root text');
        });
        step('open_node on the node arrow click', function () {
            click('#root > i.jstree-ocl');
            expect($('#root').hasClass('jstree-open'), 'root not open');
            expect($('#c1').length === 1 && $('#c2').length === 1, 'children not rendered');
            expect(window.EV.indexOf('open_node:root') >= 0, 'open_node event missing: ' + window.EV);
        });
        step('close_node on the node arrow click', function () {
            click('#root > i.jstree-ocl');
            expect($('#root').hasClass('jstree-closed'), 'root not closed');
            expect(window.EV.indexOf('close_node:root') >= 0, 'close_node event missing: ' + window.EV);
            click('#root > i.jstree-ocl');
        });
        step('select_node and changed on an anchor click', function () {
            click('#r2 > a');
            expect($('#r2 > a').hasClass('jstree-clicked'), 'anchor not marked selected');
            expect(tree().get_selected().indexOf('r2') >= 0, 'r2 not selected: ' + tree().get_selected());
            expect(window.EV.indexOf('select_node:r2') >= 0, 'select_node event missing: ' + window.EV);
            expect(window.EV.indexOf('changed:r2') >= 0, 'changed event missing: ' + window.EV);
        });
        step('checkbox click selects and checks the node', function () {
            click('#c1 > a > i.jstree-checkbox');
            expect(tree().is_checked('c1'), 'c1 not checked');
            expect(window.EV.indexOf('select_node:c1') >= 0, 'select_node event missing: ' + window.EV);
        });
        step('three state checkbox cascades to the parents', function () {
            tree().open_all();
            tree().check_node('g1');
            expect(tree().is_checked('c2'), 'parent c2 not checked from its only child');
            expect(tree().is_checked('root'), 'root not checked with all children checked');
            tree().uncheck_node('c1');
            expect(!tree().is_checked('root'), 'root must no longer be checked');
            expect(tree().get_undetermined().indexOf('root') >= 0, 'root should be undetermined: ' + tree().get_undetermined());
        });
        step('deselect and select all through the api', function () {
            tree().deselect_all();
            expect(tree().get_selected().length === 0, 'deselect_all');
            tree().select_node('c1');
            expect(tree().get_selected().join() === 'c1', 'select_node by api');
        });
        step('node json from the markup', function () {
            var json = tree().get_json('#', {flat: true});
            expect(json.length === 5, 'expected 5 nodes, got ' + json.length);
            expect(json.some(function (n) { return n.id === 'g1' && n.text === 'Grand'; }), 'grand child missing');
        });
        step('create, rename and delete a node', function () {
            tree().settings.core.check_callback = true;
            var id = tree().create_node('r2', {text: 'New'});
            expect(id, 'create_node failed');
            expect(tree().rename_node(id, 'Renamed') !== false, 'rename failed');
            expect(tree().get_node(id).text === 'Renamed', 'rename not applied');
            expect(tree().delete_node(id) !== false, 'delete failed');
        });
        step('refresh keeps the tree', function () {
            tree().refresh();
        });
        step('empty tree is created without errors', function () {
            var empty = $('#empty').jstree(true);
            expect(empty, 'empty tree has no instance');
            expect($('#empty .jstree-anchor').length === 0, 'empty tree must have no nodes');
            expect($('#empty').hasClass('jstree'), 'empty tree not initialised');
            expect(empty.get_json('#').length === 0, 'empty tree json');
        });
        step('unknown node is handled', function () {
            expect(tree().get_node('does-not-exist') === false, 'unknown node must be false');
            expect(tree().select_node('does-not-exist') === false, 'selecting an unknown node must be false');
        });
        step('destroy', function () {
            tree().destroy();
            expect($('#tree').jstree(true) === false, 'instance still present');
        });
        finish();
    }

    $('#tree').on('ready.jstree', function () { setTimeout(run, 50); });
    // never leave the test waiting: report whatever happened if the tree does not become ready
    setTimeout(function () {
        if (!finished && window.EV.indexOf('ready:') < 0) {
            report.steps.push({name: 'tree became ready', ok: false, detail: 'ready.jstree was not raised'});
            finish();
        }
    }, 20000);
})();
