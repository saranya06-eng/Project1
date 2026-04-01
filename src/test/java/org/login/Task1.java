package org.login;

import org.basee.Baseee;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Task1 extends Baseee {
	public Task1()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(name="email")
	private WebElement txtpass;
	
	@FindBy(name="pass")
	private WebElement passwd;

	public WebElement getTxtpass() {
		return txtpass;
	}

	public WebElement getPasswd() {
		return passwd;
	}
	
	
	

}
