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

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.core.plugins.ComponentInformation;

import jakarta.validation.constraints.NotNull;

/**
 * This plugin makes it possible to right click nodes and shows a list of configurable actions in a menu.
 * <p>
 * You can find all the contextmenu plugin config options in the API.
 *
 * @author GedMarc
 * @version 1.0
 * @since 23 Dec 2016
 */
@ComponentInformation(name = "JS Tree Context Menu Plugin",
		description = "This plugin makes it possible to right click nodes and shows a list of configurable actions in a menu.",
		url = "https://www.jstree.com/plugins/")
public class JSTreeContextMenuOptions<J extends JSTreeContextMenuOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * a boolean indicating if the node should be selected when the context menu is invoked on it. Defaults to true.
	 */
	@JsonProperty("select_node")
	private Boolean selectNode;
	/**
	 * a boolean indicating if the menu should be shown aligned with the node. Defaults to true, otherwise the mouse coordinates are used.
	 */
	@JsonProperty("show_at_node")
	private Boolean showAtNode;
	/**
	 * an object of actions, or a function that accepts a node and a callback function and calls the callback function with an object of actions available for that node (you can
	 * also return the items
	 * too).
	 */
	private JSTreeContextMenuItemsOptions<?> items;

	public JSTreeContextMenuOptions()
	{
		//Nothing Needed
	}

	/**
	 * a boolean indicating if the node should be selected when the context menu is invoked on it. Defaults to true.
	 *
	 * @return
	 */
	public Boolean getSelectNode()
	{
		return selectNode;
	}

	/**
	 * a boolean indicating if the node should be selected when the context menu is invoked on it. Defaults to true.
	 *
	 * @param selectNode
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setSelectNode(Boolean selectNode)
	{
		this.selectNode = selectNode;
		return (J) this;
	}

	/**
	 * a boolean indicating if the menu should be shown aligned with the node. Defaults to true, otherwise the mouse coordinates are used.
	 *
	 * @return
	 */
	public Boolean getShowAtNode()
	{
		return showAtNode;
	}

	/**
	 * a boolean indicating if the menu should be shown aligned with the node. Defaults to true, otherwise the mouse coordinates are used.
	 *
	 * @param showAtNode
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setShowAtNode(Boolean showAtNode)
	{
		this.showAtNode = showAtNode;
		return (J) this;
	}

	/**
	 * an object of actions, or a function that accepts a node and a callback function and calls the callback function with an object of actions available for that node (you can
	 * also return the items
	 * too).
	 *
	 * @return never null
	 */
	public JSTreeContextMenuItemsOptions<?> getItems()
	{
		if (items == null)
		{
			items = new JSTreeContextMenuItemsOptions<>();
		}
		return items;
	}

	/**
	 * an object of actions, or a function that accepts a node and a callback function and calls the callback function with an object of actions available for that node (you can
	 * also return the items
	 * too).
	 *
	 * @param items
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setItems(JSTreeContextMenuItemsOptions<?> items)
	{
		this.items = items;
		return (J) this;
	}

}
