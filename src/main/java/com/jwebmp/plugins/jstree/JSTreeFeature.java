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

import com.jwebmp.core.Feature;
import com.jwebmp.plugins.jstree.enumerations.JSTreeClientEvent;

import java.util.ArrayList;
import java.util.List;

import static com.guicedee.modules.services.jsonrepresentation.json.StaticStrings.STRING_CLOSING_BRACKET_SEMICOLON;

/**
 * Creates the jsTree on the component and binds the client side event handlers that were registered for it.
 *
 * @author MMagon
 * @version 1.0
 * @since 2013/01/16
 */
public class JSTreeFeature<J extends JSTreeFeature<J>>
		extends Feature<J, JSTreeOptions<?>, J>
{
	/**
	 * The client side handlers, in the order they were registered
	 */
	private final List<String[]> clientHandlers = new ArrayList<>();

	/**
	 * Constructs a new jsTree feature for the given tree
	 *
	 * @param forComponent
	 * 		The tree this feature creates
	 */
	public JSTreeFeature(JSTree<?> forComponent)
	{
		super("JSTreeFeature", forComponent);
	}

	/**
	 * Adding a feature to a component renders it once, before the caller has had the chance to set any options. The script is
	 * therefore rebuilt from the current options and handlers every time it is rendered.
	 */
	@Override
	public StringBuilder renderJavascript()
	{
		getQueries().clear();
		setRenderAfterLoad(false);
		return super.renderJavascript();
	}

	/**
	 * Registers a client side handler for a jsTree event. The handlers are bound before the tree is created, so that the
	 * {@code ready.jstree} event is not missed.
	 *
	 * @param eventName
	 * 		The jsTree event name, with or without the {@code .jstree} namespace
	 * @param functionBody
	 * 		The body of the handler, which receives {@code event} and {@code data}
	 *
	 * @return this
	 */
	@SuppressWarnings("unchecked")
	public J addClientHandler(String eventName, String functionBody)
	{
		if (eventName == null || eventName.isBlank())
		{
			throw new IllegalArgumentException("A jsTree event name is required");
		}
		if (functionBody == null)
		{
			throw new IllegalArgumentException("A handler body is required for the jsTree event " + eventName);
		}
		String name = eventName.trim();
		if (!name.endsWith(".jstree"))
		{
			name = name + ".jstree";
		}
		clientHandlers.add(new String[]{name, functionBody});
		return (J) this;
	}

	/**
	 * Returns the client side handlers that were registered, as event name and function body pairs
	 *
	 * @return An unmodifiable view of the handlers
	 */
	public List<String[]> getClientHandlers()
	{
		return java.util.Collections.unmodifiableList(clientHandlers);
	}

	/**
	 * Returns all the Tree options
	 * <p>
	 *
	 * @return
	 */
	@Override
	public JSTreeOptions<?> getOptions()
	{
		if (super.getOptions() == null)
		{
			setOptions(new JSTreeOptions<>());
		}
		return super.getOptions();
	}

	@Override
	public void assignFunctionsToComponent()
	{
		String jQueryId = getComponent().asBase()
		                                .getJQueryID();
		for (String[] handler : clientHandlers)
		{
			addQuery(jQueryId + "on(" + quote(handler[0]) + ", function (event, data) {" + getNewLine() + handler[1] + getNewLine() + "});" + getNewLine());
		}
		addQuery(jQueryId + "jstree(" + getOptions() + STRING_CLOSING_BRACKET_SEMICOLON + getNewLine());
	}

	private static String quote(String value)
	{
		return "\"" + value.replace("\\", "\\\\")
		                   .replace("\"", "\\\"") + "\"";
	}

	@Override
	public int hashCode()
	{
		return super.hashCode();
	}

	@Override
	public boolean equals(Object o)
	{
		return super.equals(o);
	}
}
