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

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JSTreeCheckboxOptionsTest
{

	public JSTreeCheckboxOptionsTest()
	{
	}

	@Test
	public void testGetVisible()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setVisible(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"visible\" : true\n"
		                        + "}"
		                        + "", options.toString());
	}

	@Test
	public void testGetThreeState()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setThreeState(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"three_state\" : true\n"
		                        + "}", options.toString());
	}

	@Test
	public void testGetWholeNode()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setWholeNode(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"whole_node\" : true\n"
		                        + "}", options.toString());
	}

	@Test
	public void testGetKeepSelectedStyle()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setKeepSelectedStyle(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"keep_selected_style\" : true\n"
		                        + "}", options.toString());
	}

	@Test
	public void testGetCascade()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setCascade(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"cascade\" : true\n"
		                        + "}", options.toString());
	}

	@Test
	public void testGetTieSelection()
	{
		JSTreeCheckboxOptions options = new JSTreeCheckboxOptions();
		options.setTieSelection(true);
		System.out.println(options);
		Assertions.assertEquals("{\n"
		                        + "  \"tie_selection\" : true\n"
		                        + "}", options.toString());
	}

}
