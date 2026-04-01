package org.junit;

import org.basee.Baseee;
import org.login.Task2;

public class TaskSec extends Baseee{
	@BeforeClass
	public static void beforeClass() {
		chromeBrowser();
		wait(20);
		maximize();
	}
		@AfterClass
		public static void afterClass() {
            quit();      
		}
		@Test
		public void test() {
			get("https://www.redbus.in/");
			Task2 t=new Task2();
			sendKeys(t.getFrom(), "chennai");
			String attribute = getAttribute(t.getFrom());
			Assert.assertEquals("chennai", attribute);
			sendKeys(t.getTo(), "trichy");
			String attribute2 = getAttribute(t.getTo());
			Assert.assertEquals("trichy", attribute2);

		}
	}


