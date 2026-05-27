package org.Sample;

import java.io.IOException;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojo.ForgotPasswordPojo;


public class ForgotPasswordFunctionality extends BaseClass{
		
		public static void main(String[] args) throws IOException  {

			launchBrowser();
			
			loadUrl("https://www.omrbranch.com/");
			
			toMaximize();
			
			toCurrentUrl();
			
			ForgotPasswordPojo l = new ForgotPasswordPojo();
			
		//	WebElement email = driver.findElement(By.id("email"));
			forgetPassword(l.getForgetPassword());
			
		//	WebElement pass = driver.findElement(By.id("pass"));
			fill(l.getEmailAddress(), excelRead("sheet1", 1, 5));
			
		//	WebElement login = driver.findElement(By.xpath("(//button[@type='submit'])[1]"));
			toClick(l.getSubmitBtn());
			
			toQuit();
		}

	}
