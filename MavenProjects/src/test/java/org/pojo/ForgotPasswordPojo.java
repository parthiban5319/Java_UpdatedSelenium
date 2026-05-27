package org.pojo;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPojo  extends BaseClass{
	
	
	// Constructor
			public ForgotPasswordPojo() {

				PageFactory.initElements(driver, this);

			}
	
	
	@FindBy(xpath="(//a[@data-toggle='modal'])[1]")
	private WebElement forgetPassword;
	
	
	@FindBys( {
		
			@FindBy(id="forgot_email"),
			@FindBy(xpath ="(//input[@placeholder='Email Address*'])[2]")
		})
	private WebElement emailAddress;
	
	
	@FindAll({
			@FindBy(xpath="//button[text()='Submit']"),
			@FindBy(xpath = "(//button[@type='submit'])[2]")
	}
)	
	private WebElement submitBtn;


	public WebElement getForgetPassword() {
		return forgetPassword;
	}


	public WebElement getEmailAddress() {
		return emailAddress;
	}


	public WebElement getSubmitBtn() {
		return submitBtn;
	}
		
	
	
	
}
