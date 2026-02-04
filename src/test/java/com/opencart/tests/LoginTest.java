package com.opencart.tests;

import com.opencart.base.BaseTest;
import com.opencart.factory.DriverFactory;
import com.opencart.pages.LoginPage;
import com.opencart.utils.ConfigReader;
import org.apache.logging.log4j.Logger;
import com.opencart.utils.Log;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class LoginTest extends BaseTest {
	private Logger log = Log.getLogger(LoginTest.class);

	@Test(dataProvider = "loginData", dataProviderClass = com.opencart.utils.DataProviders.class)
	public void loginTest(String username, String password, String expected) {
		LoginPage loginPage = new LoginPage();
		loginPage.enterEmail(username);
		log.info("Starting login test with user: {}", username);

		loginPage.enterPassword(password);
		loginPage.clickLogin();
	
		loginPage.viewBtn();
		log.info("View Button is Clickable");
		
		loginPage.btn_logout();
		log.info("Login test completed successfully");

	}
}
