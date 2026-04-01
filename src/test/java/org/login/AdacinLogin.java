package org.login;

import org.basee.Baseee;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdacinLogin extends Baseee {
	public AdacinLogin()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="username")
	private WebElement txtUsername;
	
	@FindBy(id="password")
	private WebElement passUsername;
	
	@FindBy(id="login")
	private WebElement loginbutton;

	public WebElement getTxtUsername() {
		return txtUsername;
	}

	public WebElement getPassUsername() {
		return passUsername;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}
	
	

}
