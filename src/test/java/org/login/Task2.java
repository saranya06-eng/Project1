package org.login;

import org.basee.Baseee;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Task2  extends Baseee{
	public Task2()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="srcinput")
	private WebElement from;
	@FindBy(id="destinput")
	private WebElement to;
	public WebElement getFrom() {
		return from;
	}
	public WebElement getTo() {
		return to;
	}
	

}
