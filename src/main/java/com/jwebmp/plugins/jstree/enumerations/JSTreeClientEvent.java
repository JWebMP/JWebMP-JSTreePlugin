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
package com.jwebmp.plugins.jstree.enumerations;

/**
 * The client side events that jsTree raises with jQuery, see <a href="https://www.jstree.com/api/#/?q=.jstree%20Event">the
 * jsTree event reference</a>. The handlers run in the browser.
 */
public enum JSTreeClientEvent
{
	Init("init.jstree"),
	Loading("loading.jstree"),
	Loaded("loaded.jstree"),
	Ready("ready.jstree"),
	Refresh("refresh.jstree"),
	SelectNode("select_node.jstree"),
	DeselectNode("deselect_node.jstree"),
	SelectAll("select_all.jstree"),
	DeselectAll("deselect_all.jstree"),
	OpenNode("open_node.jstree"),
	CloseNode("close_node.jstree"),
	OpenAll("open_all.jstree"),
	CloseAll("close_all.jstree"),
	HoverNode("hover_node.jstree"),
	DehoverNode("dehover_node.jstree"),
	Changed("changed.jstree"),
	CreateNode("create_node.jstree"),
	RenameNode("rename_node.jstree"),
	DeleteNode("delete_node.jstree"),
	MoveNode("move_node.jstree"),
	CopyNode("copy_node.jstree"),
	CheckNode("check_node.jstree"),
	UncheckNode("uncheck_node.jstree"),
	Search("search.jstree"),
	ClearSearch("clear_search.jstree");

	private final String eventName;

	JSTreeClientEvent(String eventName)
	{
		this.eventName = eventName;
	}

	/**
	 * The jQuery event name, including the jstree namespace
	 *
	 * @return the event name
	 */
	public String getEventName()
	{
		return eventName;
	}

	@Override
	public String toString()
	{
		return eventName;
	}
}
