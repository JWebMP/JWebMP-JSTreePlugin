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

import jakarta.validation.constraints.NotNull;

/**
 * Enforces that no nodes with the same name can coexist as siblings. This plugin has no options, it just prevents renaming and moving nodes to a parent, which already contains a
 * node with the same
 * name.
 *
 * @author GedMarc
 * @version 1.0
 * @since 23 Dec 2016
 */
@ComponentInformation(name = "JS Tree Unique Plugin",
		description = "Enforces that no nodes with the same name can coexist as siblings. This plugin has no options, it just prevents renaming and moving nodes to a parent, which already contains a node with the same name.",
		url = "https://www.jstree.com/plugins/")
public class JSTreeUniqueOptions<J extends JSTreeUniqueOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * Indicates if the comparison should be case sensitive. Default is false.
	 */
	private Boolean caseSensitive;

	public JSTreeUniqueOptions()
	{
		//Nothing Needed
	}

	/**
	 * Indicates if the comparison should be case sensitive. Default is false.
	 *
	 * @return
	 */
	public Boolean getCaseSensitive()
	{
		return caseSensitive;
	}

	/**
	 * Indicates if the comparison should be case sensitive. Default is false.
	 *
	 * @param caseSensitive
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setCaseSensitive(Boolean caseSensitive)
	{
		this.caseSensitive = caseSensitive;
		return (J) this;
	}

}
