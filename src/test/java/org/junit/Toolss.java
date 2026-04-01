package org.junit;

import java.sql.Date;

import org.basee.Baseee;
import org.login.AdacinLogin;
import org.login.ToolsLogin;

public class Toolss extends Baseee {
	
	@BeforeClass
	public static void beforeClass()
	{
		chromeBrowser();
		maximize();
		wait(20);
		}
	@AfterClass
	public static void afterclass() {
		quit();
	}
	@Before
	public void before() {
		Date d=new Date(0);
		System.out.println("before class"  + d);
		}
	
	@After
	public void after() 
	{
		Date d=new Date(0);
		System.out.println("after class"  +d);
      }
	@Test
	public void test() {
		get("https://demoqa.com/automation-practice-form/1");
		ToolsLogin a=new ToolsLogin();
		sendKeys(a.getUsername(), "saranya");
	}
	
	

}
