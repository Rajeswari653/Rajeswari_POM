
	//--objects/elements----(22/11/2025 POM(page object methods)///
	
	//methods--//
	
	package com.hrms.pages;
	import org.openqa.selenium.By;
	import org.testng.Reporter;

	import com.hrms.utility.BaseClass;

	public class LoginPage extends BaseClass{
	//--objects/elements--
	static By txt_username = By.name("txtUserName");
	static By txt_password = By.name("txtPassword");
	static By btn_login    = By.name("Submit");

	//--methods--
	public static void login(String username, String password) {
	driver.findElement(txt_username).sendKeys(username);	
	driver.findElement(txt_password).sendKeys(password);
	driver.findElement(btn_login).click();
	Reporter.log("Login Completed");
	}
	}

