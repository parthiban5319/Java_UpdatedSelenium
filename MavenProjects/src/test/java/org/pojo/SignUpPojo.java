package org.pojo;
import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignUpPojo extends BaseClass{
	
		public SignUpPojo() {
			PageFactory.initElements(driver, this);
		}
	
		@FindBy(xpath="//a[@data-target='#opensignup']")
		private WebElement signUp;
		
		@FindBy(xpath="//input[contains(@placeholder,'First Name')]")
		private WebElement firstName;
		
		@FindBy(xpath="//input[@name='last_name']")
		private WebElement lastName;
		
		@FindBy(xpath="//select[@name='day']")
		private WebElement date;
		
		@FindBy(xpath="//select[@name='month']")
		private WebElement month;
		
		@FindBy(xpath="//select[@name='year']")
		private WebElement year;
		
		@FindBy(xpath="//label[text()='Male']")
		private WebElement male;
		
		@FindBy(xpath="//label[text()='Female']")
		private WebElement female;
		
		@FindBy(xpath="//label[text()='Other']")
		private WebElement other;
		
		@FindBy(xpath="//label[text()='Dance']")
		private WebElement dance;
		
		@FindBy(xpath="//label[text()='Writing']")
		private WebElement writing;
		
		@FindBy(xpath="//label[text()='Cooking']")
		private WebElement cooking;
		
		@FindBy(xpath="//label[text()='Learning']")
		private WebElement learning;
		
		@FindBy(xpath="//label[text()='Painting']")
		private WebElement painting;
		
		@FindBy(xpath="//label[text()='Photography']")
		private WebElement photography;
		
		@FindBy(xpath="//input[@id='signupEmail']")
		private WebElement emailAddress;
		
		@FindBy(xpath="//input[@id='signupMobile']")
		private WebElement contactNumber;
		
		@FindBy(xpath="//input[@name='signup_password']")
		private WebElement password;
		
		@FindBy(xpath="//input[@name='confirm_password']")
		private WebElement confirmPassword;
		
		@FindBy(xpath="//label[text()='Referral Code']")
		private WebElement referralCode;
		
		
		@FindBy(xpath="//button[@id='sub_button']")
		private WebElement signUpBtn;


		public WebElement getSignUp() {
			return signUp;
		}

		public WebElement getFirstName() {
			return firstName;
		}


		public WebElement getLastName() {
			return lastName;
		}


		public WebElement getDate() {
			return date;
		}


		public WebElement getMonth() {
			return month;
		}


		public WebElement getYear() {
			return year;
		}


		public WebElement getMale() {
			return male;
		}


		public WebElement getFemale() {
			return female;
		}


		public WebElement getOther() {
			return other;
		}


		public WebElement getDance() {
			return dance;
		}


		public WebElement getWriting() {
			return writing;
		}


		public WebElement getCooking() {
			return cooking;
		}


		public WebElement getLearning() {
			return learning;
		}


		public WebElement getPainting() {
			return painting;
		}


		public WebElement getPhotography() {
			return photography;
		}


		public WebElement getEmailAddress() {
			return emailAddress;
		}


		public WebElement getContactNumber() {
			return contactNumber;
		}


		public WebElement getPassword() {
			return password;
		}


		public WebElement getConfirmPassword() {
			return confirmPassword;
		}


		public WebElement getReferralCode() {
			return referralCode;
		}


		public WebElement getSignUpBtn() {
			return signUpBtn;
		}
		
		
		
		

}
