
	package com.hrms.pages;
	import org.testng.Reporter;

	import com.hrms.utility.BaseClass;
	public class Verifypage extends BaseClass{
	//VerifyTitle
	public static void verifyTitle(String expectedTitle) {
	if(driver.getTitle().equals(expectedTitle)) {
		Reporter.log("Title Matched::");
	} else {
		Reporter.log("Title Not Matched::"+driver.getTitle());
	}
	}
	}

	// Verify Title----//
	
