package com.jwebmp.plugins.jstree.implementations;

import com.guicedee.client.services.config.IGuiceScanJarExclusions;
import com.guicedee.client.services.config.IGuiceScanModuleExclusions;

import java.util.LinkedHashSet;
import java.util.Set;

/** SPI services and direct resource access do not require scanning this library. */
public class JSTreeExclusionsModule
        implements IGuiceScanModuleExclusions<JSTreeExclusionsModule>,
                IGuiceScanJarExclusions<JSTreeExclusionsModule> {
    @Override
    public Set<String> excludeModules() {
        return Set.of("com.jwebmp.plugins.jstree");
    }

    @Override
    public Set<String> excludeJars() {
        Set<String> jars = new LinkedHashSet<>();
        jars.add("jstree.jar");
        for (int digit = 0; digit <= 9; digit++) jars.add("jstree-" + digit + "*.jar");
        return jars;
    }
}
