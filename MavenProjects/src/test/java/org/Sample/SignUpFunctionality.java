package org.Sample;

import java.io.IOException;

import org.base.BaseClass;
import org.pojo.SignUpPojo;

public class SignUpFunctionality extends BaseClass{

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		launchBrowser();
		
		loadUrl("https://www.omrbranch.com/");
		
		toMaximize();
		
		SignUpPojo sp = new SignUpPojo();
		
		toClick(sp.getSignUp());
		
		fluentWait("//input[contains(@placeholder,'First Name')]");

		// first name
		fill(sp.getFirstName(), excelRead("sheet2", 1,0));
		
		//last name
		fill(sp.getLastName(), excelRead("sheet2", 1, 1));
		
		
		//date
		String dob = excelRead("sheet2", 1, 2);
		String[] split = dob.split("-");
		String day = split[0];
		String month = split[1];
		String year = split[2];
		
		selectByVisibleText(sp.getDate(), day);
		selectByVisibleText(sp.getMonth(), "September");
		selectByVisibleText(sp.getYear(), year);
		
		
		//gender
		toClick(sp.getMale());
		
		
		//select hobbies
		toClick(sp.getDance());
		toClick(sp.getWriting());
		toClick(sp.getCooking());
		
		//contact no
		fill(sp.getContactNumber(), excelRead("sheet2", 1, 6));
		
		
		//password
		fill(sp.getPassword(), excelRead("sheet2", 1, 7));
		
		//confirm password
		fill(sp.getConfirmPassword(), excelRead("sheet2", 1, 8));
		
		//click referral code
		toClick(sp.getReferralCode());
		
		toClick(sp.getSignUpBtn());
		
		
		//quit 
		toQuit();
		
	
		
	}

}
