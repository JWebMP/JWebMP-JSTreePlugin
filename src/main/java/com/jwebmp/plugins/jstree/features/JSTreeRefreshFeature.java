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
package com.jwebmp.plugins.jstree.features;

import com.jwebmp.core.Feature;
import com.jwebmp.core.base.html.interfaces.GlobalFeatures;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jstree.JSTree;

/**
 * Refreshes the data in the tree
 *
 * @author GedMarc
 * @version 1.0
 * @since 29 Dec 2016
 */
public class JSTreeRefreshFeature
		extends Feature<GlobalFeatures, JavaScriptPart<?>, JSTreeRefreshFeature>
{
	
	
	public JSTreeRefreshFeature(JSTree<?> tree)
	{
		super("JSTreeRefreshFeature", tree);
	}
	
	@Override
	protected void assignFunctionsToComponent()
	{
		addQuery(new StringBuilder(getComponent()
				                           .asBase()
				                           .getJQueryID() + "jstree('refresh');"));
	}
}
