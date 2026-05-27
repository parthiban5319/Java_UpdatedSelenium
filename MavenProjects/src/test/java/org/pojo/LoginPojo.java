package org.pojo;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginPojo extends BaseClass {
	
	// Constructor
		public LoginPojo() {

			PageFactory.initElements(driver, this);

		}
	
	
	/* @FindBy return one web element*/
	
	@FindBy(id="email")
	private WebElement email;
	
	/* @FindBys return multiple web element, it will perform like && operator, it means all the conditions would be true*/
	
	@FindBys( {
		@FindBy(xpath="//input[@type='password']"),
		@FindBy(xpath="//input[@name='pass']")
	}
	)
	private WebElement password;
	
	
	/* @FindAll return multiple web element, it will perform like || operator, it means any one conditions would be true means its enough*/

	@FindAll({
		@FindBy(xpath="(//button[@type='submit'])[1]"),
		@FindBy(xpath="//button[text()='Login']")
		
	}
	)
	private WebElement btnLogin;


	public WebElement getEmail() {
		return email;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getBtnLogin() {
		return btnLogin;
	}
	
	
	

}
