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
