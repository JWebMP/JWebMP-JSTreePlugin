/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.plugins.jstree;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgScript;
import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import jakarta.validation.constraints.NotNull;

/**
 * Declares jsTree (npm {@code jstree}) for the Angular build. jsTree is a jQuery plugin and is loaded as a global script
 * after the jQuery plugin (sort order 1 and 2 are jQuery and jQuery Migrate). It has been verified in a browser against the
 * jQuery 4 builds supplied by the jQuery plugin, with and without jQuery Migrate 4.0.2.
 * <p>
 * Note that the package declares {@code jquery ^3.5.0} as a regular dependency, so npm places a private jQuery 3 copy in
 * {@code node_modules/jstree/node_modules}. It is never loaded, the global jQuery of the jQuery plugin is the one used.
 * <p>
 * The default and the default-dark themes are both declared, the theme in use is selected with the {@code themes.name}
 * option (see {@link JSTree#setTheme}).
 */
@PluginInformation(pluginName = "JS Tree",
		pluginUniqueName = "js-tree",
		pluginDescription = "jsTree functions properly in either box-model (content-box or border-box), can be loaded as an AMD module, and has a built in mobile theme for responsive design, that can easily be customized. It uses jQuery's event system, so binding callbacks on various events in the tree is familiar and easy.",
		pluginVersion = "3.3.17",
		pluginDependancyUniqueIDs = "jwebmp-jquery",
		pluginCategories = "jquery, ui, tree, jstree, framework, web",
		pluginSubtitle = "jsTree is jquery plugin, that provides interactive trees. ",
		pluginGitUrl = "https://github.com/JWebMP/JWebMP-JSTreePlugin",
		pluginSourceUrl = "https://github.com/vakata/jstree/",
		pluginWikiUrl = "https://github.com/JWebMP/JWebMP-JSTreePlugin/wiki",
		pluginOriginalHomepage = "https://www.jstree.com/",
		pluginDownloadUrl = "https://mvnrepository.com/artifact/com.jwebmp.plugins/jstree",
		pluginIconUrl = "",
		pluginIconImageUrl = "",
		pluginLastUpdatedDate = "2026/12/09",
		pluginGroupId = "com.jwebmp.plugins",
		pluginArtifactId = "jstree",
		pluginModuleName = "com.jwebmp.plugins.jstree",
		pluginStatus = PluginStatus.Released
)
@TsDependency(value = "jstree", version = "^3.3.17")
@NgScript(value = "node_modules/jstree/dist/jstree.min.js", sortOrder = 20)
@NgStyleSheet("node_modules/jstree/dist/themes/default/style.min.css")
@NgStyleSheet("node_modules/jstree/dist/themes/default-dark/style.min.css")
public class JSTreePageConfigurator
		implements IPageConfigurator<JSTreePageConfigurator>
{
	/**
	 * If this configurator is enabled
	 */
	private static boolean enabled = true;

	/**
	 * Constructs a new JSTreePageConfigurator
	 */
	public JSTreePageConfigurator()
	{
		//Nothing needed
	}

	/**
	 * Method isEnabled returns the enabled of this JSTreePageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @return the enabled (type boolean) of this JSTreePageConfigurator object.
	 */
	public static boolean isEnabled()
	{
		return JSTreePageConfigurator.enabled;
	}

	/**
	 * Method setEnabled sets the enabled of this JSTreePageConfigurator object.
	 * <p>
	 * If this configurator is enabled
	 *
	 * @param mustEnable
	 * 		the enabled of this JSTreePageConfigurator object.
	 */
	public static void setEnabled(boolean mustEnable)
	{
		JSTreePageConfigurator.enabled = mustEnable;
	}

	@NotNull
	@Override
	public IPage<?> configure(IPage<?> page)
	{
		return page;
	}

	@Override
	public boolean enabled()
	{
		return JSTreePageConfigurator.enabled;
	}

}
