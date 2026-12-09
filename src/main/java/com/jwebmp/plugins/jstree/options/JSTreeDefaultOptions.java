/*
 * Copyright (C) 2017 GedMarc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.jwebmp.plugins.jstree.options;

import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.plugins.ComponentInformation;

import java.util.ArrayList;
import java.util.List;

/**
 * @author GedMarc
 * @version 1.0
 * @since 22 Dec 2016
 */
@ComponentInformation(name = "JS Tree Sort Plugin",
		description = "This plugin automatically arranges all sibling nodes according to a comparison config option function, which defaults to alphabetical order.",
		url = "https://www.jstree.com/plugins/")
public class JSTreeDefaultOptions<J extends JSTreeDefaultOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * configure which plugins will be active on an instance. Should be an array of strings, where each element is a plugin name. The default is
	 */
	private List<String> plugins;

	public JSTreeDefaultOptions()
	{
		//Nothing Needed
	}

	/**
	 * configure which plugins will be active on an instance. Should be an array of strings, where each element is a plugin name. The default is
	 *
	 * @return
	 */
	public List<String> getPlugins()
	{
		if (plugins == null)
		{
			plugins = new ArrayList<>();
		}
		return plugins;
	}

	/**
	 * configure which plugins will be active on an instance. Should be an array of strings, where each element is a plugin name. The default is
	 *
	 * @param plugins
	 */
	@SuppressWarnings("unchecked")
	public J setPlugins(List<String> plugins)
	{
		this.plugins = plugins;
		return (J) this;
	}
}
