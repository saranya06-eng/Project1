package org.junit;

import org.basee.Baseee;
import org.login.Task1;

public class TaskOne extends Baseee {
	
@BeforeClass
public static void beforeClass() {
	chromeBrowser();
	wait(20);
}
@AfterClass
public  static void  afterClass() {
	quit();
}

@Test
public void test() {
	Task1 t=new Task1();
	get("https://www.facebook.com/");
	sendKeys(t.getTxtpass(), "saranya");
	String attribute = getAttribute(t.getTxtpass());
	Assert.assertEquals("saranya", attribute);
	sendKeys(t.getPasswd(), "12345");
	String attribute2 = getAttribute(t.getPasswd());
	Assert.assertEquals("1234", attribute2);

}




 
	
 

		
		
	}


