package org.login;

import org.basee.Baseee;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ToolsLogin extends Baseee {
	
	public ToolsLogin()
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(id="firstName")
	private WebElement username;
	@FindBy(id="lastName")
	private WebElement lastname;
	@FindBy(id="userEmail")
	private WebElement emailname;
	@FindBy(id="gender")
	private WebElement gendername;
	@FindBy(id="userNumber")
	private WebElement number;
	@FindBy(id="dateOfBirthInput")
	private WebElement dateofbirth;
	@FindBy(id="subjectsContainer")
	private WebElement subject;
	@FindBy(id="hobbies-checkbox-1")
	private WebElement checkBox;
	@FindBy(id="uploadPicture")
	private WebElement picture;
	@FindBy(id="currentAddress-wrapper")
	private WebElement address;
	@FindBy(id="state")
	private WebElement statee;
	@FindBy(id="submit")
	private WebElement button;
	public WebElement getUsername() {
		return username;
	}
	public WebElement getLastname() {
		return lastname;
	}
	public WebElement getEmailname() {
		return emailname;
	}
	public WebElement getGendername() {
		return gendername;
	}
	public WebElement getNumber() {
		return number;
	}
	public WebElement getDateofbirth() {
		return dateofbirth;
	}
	public WebElement getSubject() {
		return subject;
	}
	public WebElement getCheckBox() {
		return checkBox;
	}
	public WebElement getPicture() {
		return picture;
	}
	public WebElement getAddress() {
		return address;
	}
	public WebElement getStatee() {
		return statee;
	}
	public WebElement getButton() {
		return button;
	}
	
	
	
	
	
	

}
