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

import com.jwebmp.core.Page;
import com.jwebmp.plugins.jstree.options.JSTreeNodeJS;
import com.jwebmp.plugins.jstree.themes.JSTreeDefaultDarkTheme;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import jakarta.validation.constraints.NotNull;

/**
 * @author GedMarc
 */
public class JSTreeTest
{

	public JSTreeTest()
	{
	}

	@Test
	public void testPreConfigure()
	{
		Page<?> p = new Page();
		JSTree tree = new JSTree();
		tree.setID("id");
		p.getBody()
		 .add(tree);
		System.out.println(p.toString(true));
	}

	@Test
	public void testJS()
	{
		Page<?> p = new Page();
		JSTree tree = new JSTree();
		tree.setID("id");
		p.getBody()
		 .add(tree);
		System.out.println("\n" + p.renderJavascript());
	}

	@Test
	public void testList()
	{
		Page<?> p = new Page();
		JSTree tree = new JSTree();
		tree.setID("id");
		p.getBody()
		 .add(tree);
		JSTreeListItem<?> root = new JSTreeListItem<>("Root");
		root.getOptions()
		    .setSelected(true)
		    .setDisabled(false)
		    .setIcon("fa fa-check")
		    .setOpened(true);

		tree.addRoot(root);
/*		root.addItem("Item 1", null)
		    .setID("node_id_1");
		root.addItem("Item 2", null);
		root.addItem("Item 3", null);*/

		System.out.println(p.toString(true));
	}

	@Test
	public void testGetData()
	{

		Page<?> p = new Page();
		JSTree tree = new JSTree();
		tree.setID("id");
		JSTreeData data = new JSTreeData()
		{
			@NotNull
			@Override
			public StringBuilder renderData()
			{
				return null;
			}

			@Override
			public StringBuilder renderMassLoad()
			{
				return null;
			}
		};
		JSTreeNodeJS node = new JSTreeNodeJS("id", "text");
		data.getNodes()
		    .add(node);

		// the order of the properties is decided by the JSON mapper, so assert on the content
		String json = data.toString();
		Assertions.assertTrue(json.startsWith("[{") && json.endsWith("}]"), json);
		Assertions.assertTrue(json.contains("\"id\" : \"id\""), json);
		Assertions.assertTrue(json.contains("\"text\" : \"text\""), json);
		Assertions.assertTrue(json.contains("\"children\" : false"), json);
		System.out.println(data);
		System.out.println(tree.renderJavascript());
	}

	@Test
	public void testSetTheme()
	{
		Page<?> p = new Page();
		JSTree tree = new JSTree();
		tree.setID("id");
		tree.setTheme(new JSTreeDefaultDarkTheme());
		p.getBody()
		 .add(tree);
		System.out.println(p.toString(true));
	}

}
