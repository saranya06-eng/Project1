package org.junit;

import java.sql.Date;

import org.basee.Baseee;
import org.login.AdacinLogin;

public class Adacinn extends Baseee{
	
	@BeforeClass
	public static void beforeClass() 
	{
		chromeBrowser();
		maximize();
		wait(20);
	}
	
	@AfterClass
	public static void afterClass() 
	{
	  quit();	
	}
	
	@Before
	public  void before() {
		Date d= new Date(0);
		System.out.println("before"+ d);
	}
	@After
	public void after() {
		Date d= new Date(0);
		System.out.println("after"+ d);
	}	

	@Test
	public  void test() {
		get("https://adactinhotelapp.com/");
		String currentUrl = currentUrl();
		boolean contains = currentUrl.contains("adactin");
		Assert.assertTrue("verify url",contains);
		
		AdacinLogin a=new AdacinLogin();
		sendKeys(a.getTxtUsername(), "saranya");
		String attribute = getAttribute(a.getTxtUsername());
		boolean contains2 = attribute.contains("saranya");
		Assert.assertTrue("verifyname",contains);
		
		sendKeys(a.getPassUsername(), "12345");
		String attribute2 = getAttribute(a.getPassUsername());
		boolean contains3 = attribute2.contains("12345");
		Assert.assertTrue("verfity pass",contains);
		
		click(a.getLoginbutton());
		

	}
 
	

}
