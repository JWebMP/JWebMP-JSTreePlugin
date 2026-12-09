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

import jakarta.validation.constraints.NotNull;

/**
 * You can set the state on a node using the state property.
 * <p>
 * Use any combination of the following: opened, selected, disabled.
 *
 * @author GedMarc
 * @version 1.0
 * @since 02 Jan 2017
 */
public class JSTreeNodeStateOptions<J extends JSTreeNodeStateOptions<J>>
		extends JavaScriptPart<J>
{


	/**
	 * is the node open
	 */
	private Boolean opened;
	/**
	 * is the node disabled
	 */
	private Boolean disabled;
	/**
	 * is the node selected
	 */
	private Boolean selected;

	public JSTreeNodeStateOptions()
	{
		//Nothing Needed
	}

	/**
	 * is the node open
	 *
	 * @return
	 */
	public Boolean isOpened()
	{
		return opened;
	}

	/**
	 * is the node open
	 *
	 * @param opened
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setOpened(Boolean opened)
	{
		this.opened = opened;
		return (J) this;
	}

	/**
	 * is the node disabled
	 *
	 * @return
	 */
	public Boolean isDisabled()
	{
		return disabled;
	}

	/**
	 * is the node disabled
	 *
	 * @param disabled
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setDisabled(Boolean disabled)
	{
		this.disabled = disabled;
		return (J) this;
	}

	/**
	 * is the node selected
	 *
	 * @return
	 */
	public Boolean isSelected()
	{
		return selected;
	}

	/**
	 * is the node selected
	 *
	 * @param selected
	 *
	 * @return
	 */
	@SuppressWarnings("unchecked")
	@NotNull
	public J setSelected(Boolean selected)
	{
		this.selected = selected;
		return (J) this;
	}

}
