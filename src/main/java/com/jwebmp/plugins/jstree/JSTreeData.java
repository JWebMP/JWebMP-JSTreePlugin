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
package com.jwebmp.plugins.jstree;

import com.fasterxml.jackson.annotation.JsonRawValue;
import com.fasterxml.jackson.annotation.JsonValue;
import com.jwebmp.core.base.servlets.interfaces.IDataComponent;
import com.jwebmp.core.htmlbuilder.javascript.JavaScriptPart;
import com.jwebmp.plugins.jstree.options.JSTreeNodeJS;

import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;

/**
 * @author GedMarc
 * @version 1.0
 * @since 22 Dec 2016
 */
public abstract class JSTreeData<J extends JSTreeData<J>>
		extends JavaScriptPart<J>
		implements IDataComponent
{


	/**
	 * The list of nodes
	 */

	private List<JSTreeNodeJS<?>> nodes;

	/**
	 * Constructs a new instance of tree data
	 *
	 * @throws RuntimeException
	 * 		If tree is null
	 */
	public JSTreeData()
	{
		//Nothing Needed
	}

	/**
	 * Used for when mass loading lazy children and state is enabled
	 *
	 * @return
	 */
	public abstract StringBuilder renderMassLoad();

	/**
	 * Returns all the nodes currently associated with this tree
	 *
	 * @return
	 */
	@JsonRawValue
	@JsonValue
	public List<JSTreeNodeJS<?>> getNodes()
	{
		if (nodes == null)
		{
			setNodes(new ArrayList<>());
		}
		return nodes;
	}

	/**
	 * Sets the nodes currently associated with this tree
	 *
	 * @param nodes
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setNodes(List<JSTreeNodeJS<?>> nodes)
	{
		this.nodes = nodes;
		return (J) this;
	}

	public JSTreeNodeJS<?> findNode(String id)
	{
		JSTreeNodeJS<?> found;
		found = findNode(getNodes(), id);
		return found;
	}

	/**
	 * Goes through the list and retrieves the node with the given id
	 *
	 * @param nodes
	 * @param id
	 *
	 * @return
	 */
	protected JSTreeNodeJS<?> findNode(List<JSTreeNodeJS<?>> nodes, String id)
	{
		JSTreeNodeJS<?> found;
		for (JSTreeNodeJS<?> next : nodes)
		{
			if (next.getId()
			        .equals(id))
			{
				return next;
			}
			if ((found = next.getChildNodes()
			                 .findNode(id)) != null)
			{
				return found;
			}
		}
		return null;
	}
}
