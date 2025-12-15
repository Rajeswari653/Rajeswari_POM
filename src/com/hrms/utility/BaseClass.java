package com.hrms.utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
public class BaseClass {
//--driver refernce
public static WebDriver driver;
//open application
public static void openApplication() {
driver = new FirefoxDriver();
driver.navigate().to("https://ctcorphyd.com/SureshIT/login.php");
Reporter.log("Application Opened");
}
//close application
public static void closeApplication() {
	driver.quit();
	Reporter.log("Application Closed");
}
}

