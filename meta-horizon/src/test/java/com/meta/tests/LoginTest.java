package com.meta.tests;

import com.meta.base.BaseTest;
import com.meta.pages.LoginPage;
import com.meta.pages.HomePage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

	@Test
	public void loginHappyPath() throws InterruptedException {

	    LoginPage login = new LoginPage(driver);
	    HomePage home = new HomePage(driver);

	    // LOGIN FLOW
	    login.tapUseAnotherProfile();
	    login.tapLoginIntoAnotherAccount();

	    login.enterUsername("arunsharma0603@gmail.com");
	    login.tapNextAfterUsername();

	    login.tapEnterPasswordInstead();
	    login.enterPassword("META_DATA@1");
	    login.tapNextAfterPassword();

	    // Optional Not Now popup
	    login.tapNotNowIfPresent();

	    // DIRECT APP LAUNCH (NO SEARCH)
	    home.tapHorizonCentralApp();

	    // WAIT FOR WORLD TO LOAD (IMPORTANT)
	    Thread.sleep(10000); // <-- Add here

	    // HAMBURGER MENU CLICK
	    home.tapHamburgerMenu();
	}
}