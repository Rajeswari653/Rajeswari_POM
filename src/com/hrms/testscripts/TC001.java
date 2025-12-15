package com.hrms.testscripts;
import org.testng.annotations.Test;
import com.hrms.pages.LoginPage;
import com.hrms.pages.LogoutPage;
import com.hrms.pages.Verifypage;
import com.hrms.utility.BaseClass;

public class TC001 {
	@Test
public static void tc001() {
		BaseClass.openApplication();
		Verifypage.verifyTitle("HRMS");
		LoginPage.login("sureshit", "sureshit");
		Verifypage.verifyTitle("SureshIT");
		LogoutPage.logout();
		BaseClass.closeApplication();
		}
	
}

