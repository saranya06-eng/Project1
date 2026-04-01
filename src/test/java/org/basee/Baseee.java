package org.basee;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.time.Duration;
import java.util.LinkedList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseee {
public static WebDriver driver;
	
	public static void chromeBrowser() 
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}
	
	public static void get(String url) 
	{
		driver.get(url);
	}	
	
	public static String getTitle()
	{
		return driver.getTitle();
	}
	
	public static String currentUrl()
	{
		return driver.getCurrentUrl();
	}
	
	public static void quit() 
	{
		driver.quit();
	}
	
	public static void maximize()
	{
		driver.manage().window().maximize();
	}
	
	public static void sendKeys(WebElement element, String vaule)
	{
		element.sendKeys(vaule);
	}
	
	public static void click(WebElement element) 
	{	
		element.click();	
	}
	
	public static  String getAttribute(WebElement e) 
	{
	String attribute = e.getAttribute("value");
    return attribute;
	}
	
	public static String getText(WebElement e) 
	{
	String text = e.getText();	
    return text;
	}
	
	public static void wait(int a) 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(a));

	}
	
	public static void staticWait(int a) throws InterruptedException
	{
		Thread.sleep(a);

	}
	 
	public static void moveToElement(WebElement e) 
	{
		Actions a=new Actions(driver);
		a.moveToElement(e).perform();
	}
	
	public static void dragandDrop(WebElement s, WebElement d) 
	{
		Actions a=new Actions(driver);
		a.dragAndDrop(s,d).perform();
	}
	
	public static void contextClick(WebElement e) 
	{
	Actions a=new Actions(driver);
	a.contextClick(e).perform();
	}
	
	public  static void doubleClick(WebElement e) 
	{
		Actions a=new Actions(driver);
		a.doubleClick(e).perform();

	}
	public static void enter(int a) throws AWTException 
	{
		Robot r=new Robot();
		r.keyPress(a);
		r.keyRelease(a);
	}
	
	 public static void SelectByvalue(WebElement e, String a) 
	{
		Select s=new Select(e);
		s.selectByValue(a);
	}
	public static void SelectByIndex(WebElement e,int a) {
		Select s=new Select(e);
		s.selectByIndex(a);
	}
	public static void SelectByVisiableText(WebElement e,String a)
	{
		Select s=new Select(e);
		s.selectByVisibleText(a);
	}
	
	public static List<String> getOptions(WebElement e) 
	{
		Select s=new Select(e);
		List<WebElement> options = s.getOptions();
		List<String> li=new LinkedList<>();
		for(WebElement x : options)
		{
			li.add(x.getText());
		}
		return li;
		
	}
	public static boolean isMultiple(WebElement e) 
	{
		Select s=new Select(e);
		boolean multiple = s.isMultiple();
		return multiple;
     }
	
		public static void back()
	{
		driver.navigate().back();
		
	}
		
	public static void forward() 
	{
		driver.navigate().forward();
	}
	
	public static void refresh() 
	{
		driver.navigate().refresh();
	}
	public static File takeScreenShot(WebElement e) 
	{
		TakesScreenshot tk=(TakesScreenshot)driver;
		File screenshotAs = tk.getScreenshotAs((OutputType.FILE));
		return screenshotAs;
	}
	public static void accept()
	{
     Alert alert = driver.switchTo().alert();
     alert.accept();
	}
	public static void conform() 
	{
	     Alert alert = driver.switchTo().alert();
	     alert.dismiss();
	 }
	public static void prompt(WebElement e) 
	{
	     Alert alert = driver.switchTo().alert();
	     alert.accept();

	}
	
	}
		

	
	
	
	
	
	





