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
import com.jwebmp.core.htmlbuilder.javascript.JavascriptLiteralFunction;

import jakarta.validation.constraints.NotNull;

/**
 * This plugin saves all opened and selected nodes in the user's browser, so when returning to the same tree the previous state will be restored.
 *
 * @author GedMarc
 * @version 1.0
 * @since 23 Dec 2016
 */
public class JSTreeStateOptions<J extends JSTreeStateOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * A string for the key to use when saving the current tree (change if using multiple trees in your project). Defaults to jstree.
	 */
	private String key;
	/**
	 * A space separated list of events that trigger a state save. Defaults to changed.jstree open_node.jstree close_node.jstree.
	 */
	private String events;
	/**
	 * Time in milliseconds after which the state will expire. Defaults to 'false' meaning - no expire.
	 */
	private Integer ttl;
	/**
	 * A function that will be executed prior to restoring state with one argument - the state object. Can be used to clear unwanted parts of the state.
	 */
	private JavascriptLiteralFunction filter;

	public JSTreeStateOptions()
	{
		//Nothing Needed
	}

	/**
	 * A string for the key to use when saving the current tree (change if using multiple trees in your project). Defaults to jstree.
	 *
	 * @return
	 */
	public String getKey()
	{
		return key;
	}

	/**
	 * A string for the key to use when saving the current tree (change if using multiple trees in your project). Defaults to jstree.
	 *
	 * @param key
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setKey(String key)
	{
		this.key = key;
		return (J) this;
	}

	/**
	 * A space separated list of events that trigger a state save. Defaults to changed.jstree open_node.jstree close_node.jstree.
	 *
	 * @return
	 */
	public String getEvents()
	{
		return events;
	}

	/**
	 * A space separated list of events that trigger a state save. Defaults to changed.jstree open_node.jstree close_node.jstree.
	 *
	 * @param events
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setEvents(String events)
	{
		this.events = events;
		return (J) this;
	}

	/**
	 * Time in milliseconds after which the state will expire. Defaults to 'false' meaning - no expire.
	 *
	 * @return
	 */
	public Integer getTtl()
	{
		return ttl;
	}

	/**
	 * Time in milliseconds after which the state will expire. Defaults to 'false' meaning - no expire.
	 *
	 * @param ttl
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setTtl(Integer ttl)
	{
		this.ttl = ttl;
		return (J) this;
	}

	/**
	 * A function that will be executed prior to restoring state with one argument - the state object. Can be used to clear unwanted parts of the state.
	 *
	 * @return
	 */
	public JavascriptLiteralFunction<?> getFilter()
	{
		return filter;
	}

	/**
	 * A function that will be executed prior to restoring state with one argument - the state object. Can be used to clear unwanted parts of the state.
	 *
	 * @param filter
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setFilter(JavascriptLiteralFunction<?> filter)
	{
		this.filter = filter;
		return (J) this;
	}

}
