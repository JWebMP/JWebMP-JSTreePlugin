module com.jwebmp.plugins.jstree {
    exports com.jwebmp.plugins.jstree;
    exports com.jwebmp.plugins.jstree.enumerations;
    exports com.jwebmp.plugins.jstree.features;
    exports com.jwebmp.plugins.jstree.interfaces;
    exports com.jwebmp.plugins.jstree.options;
    exports com.jwebmp.plugins.jstree.options.enumerations;
    exports com.jwebmp.plugins.jstree.options.functions;
    exports com.jwebmp.plugins.jstree.options.selected;
    exports com.jwebmp.plugins.jstree.themes;

    requires transitive com.jwebmp.core;
    requires transitive com.jwebmp.plugins.jquery;
    requires com.jwebmp.client;
    requires com.jwebmp.core.base.angular.client;
    requires com.guicedee.client;
    requires com.guicedee.jsonrepresentation;
    requires tools.jackson.databind;
    requires com.fasterxml.jackson.annotation;
    requires jakarta.validation;
    requires java.logging;

    provides com.jwebmp.core.services.IPageConfigurator with
            com.jwebmp.plugins.jstree.JSTreePageConfigurator;
    provides com.guicedee.client.services.config.IGuiceScanModuleExclusions with
            com.jwebmp.plugins.jstree.implementations.JSTreeExclusionsModule;
    provides com.guicedee.client.services.config.IGuiceScanJarExclusions with
            com.jwebmp.plugins.jstree.implementations.JSTreeExclusionsModule;

    opens com.jwebmp.plugins.jstree to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.jstree.features to
            tools.jackson.databind,
            com.jwebmp.core,
            com.google.guice;
    opens com.jwebmp.plugins.jstree.interfaces to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.options to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.options.selected to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.options.enumerations to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.options.functions to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.themes to
            tools.jackson.databind,
            com.jwebmp.core;
    opens com.jwebmp.plugins.jstree.implementations to
            com.google.guice;
}
