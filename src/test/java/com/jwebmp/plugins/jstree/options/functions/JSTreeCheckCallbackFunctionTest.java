/*
 * Copyright (C) 2016 GedMarc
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
package com.jwebmp.plugins.jstree.options.functions;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author GedMarc
 */
public class JSTreeCheckCallbackFunctionTest
{

	public JSTreeCheckCallbackFunctionTest()
	{
	}

	@Test
	public void testFunctionRender()
	{
		JSTreeCheckCallbackFunction f = new JSTreeCheckCallbackFunction();
		f.setCopy(true);
		System.out.println(f);
		Assertions.assertEquals("function (operation, node, node_parent, node_position, more) {if(operation === 'copy_node') return true;return false;}",
		                        f.toString());
	}

}
