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
package com.jwebmp.plugins.jstree.themes;

import com.jwebmp.core.htmlbuilder.css.themes.Theme;

/**
 * The default-dark jsTree theme. Its stylesheet is declared by the page configurator, so nothing else is needed.
 *
 * @author GedMarc
 * @version 1.0
 * @since Aug 27, 2016
 */
public class JSTreeDefaultDarkTheme
		extends Theme
		implements JSTreeTheme
{
	public JSTreeDefaultDarkTheme()
	{
		super("default-dark", "jstreetheme");
	}
}
