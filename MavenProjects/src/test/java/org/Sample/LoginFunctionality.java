package org.Sample;

import java.io.IOException;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.pojo.LoginPojo;

public class LoginFunctionality extends BaseClass {
	
	public static void main(String[] args) throws IOException {

		launchBrowser();
		
		loadUrl("https://www.omrbranch.com/");
		
		toMaximize();
		
		toCurrentUrl();
		
		
		LoginPojo l = new LoginPojo();
	//	WebElement email = driver.findElement(By.id("email"));
		fill(l.getEmail(), excelRead("sheet1", 1, 5));
		
	//	WebElement pass = driver.findElement(By.id("pass"));
		fill(l.getPassword(), excelRead("sheet1", 1, 6));
		
	//	WebElement login = driver.findElement(By.xpath("(//button[@type='submit'])[1]"));
		toClick(l.getBtnLogin());
		
		toQuit();
		
	}

}
