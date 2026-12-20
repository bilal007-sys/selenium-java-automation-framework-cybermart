package com.cybermart.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cybermart.pages.ForgotPasswordPage;
import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.LoginPage;

public class ForgotPasswordTest extends BaseClass {

	LoginPage loginPage;
	HeaderPage headerPage;
	ForgotPasswordPage forgotPasswordPage;
	SoftAssert softAssert;

	public static final String errorEmailRequired = "Email is required";
	public static final String errorMalformedEmail = "Email is invalid";
	public static final String errorAccountNotRegistered = "The entered email address is not connected to an account.";
	public static final String emailPlaceholder = "Enter your email";
	public static final String forgotPasswordPageURL = "https://next.cybermart.com/forgotpassword?";
	public static final String forgotPasswordPageTitle = "CyberMart Password Assistance";

	@Test(priority = 1, enabled = true)
	public void verifyForgotPasswordPageLoaded() {

		loginPage = new LoginPage();
		headerPage = new HeaderPage();
		forgotPasswordPage = new ForgotPasswordPage();
		softAssert = new SoftAssert();

		headerPage.clickLogin();
		loginPage.clickForgotLink();

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = true)
	public void verifyForgotPasswordPageURL() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(forgotPasswordPageURL));

	}

	@Test(priority = 3, enabled = true)
	public void verifyForgotPasswordPageTitle() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(forgotPasswordPageTitle));

	}

	@Test(priority = 4, enabled = true)
	public void verifyEmailPlaceholder() {

		String actualEmailPlaceholder = forgotPasswordPage.getEmailPlaceholder();
		Assert.assertEquals(actualEmailPlaceholder, emailPlaceholder);

	}

	@Test(priority = 5, enabled = true)
	public void verifyEmailRequiredErrorMessage() {

		forgotPasswordPage.clickSubmitButton();

		String actualEmailRequiredError = forgotPasswordPage.getEmailError();
		Assert.assertEquals(actualEmailRequiredError, errorEmailRequired);

	}

	@Test(priority = 6, enabled = true)
	public void verifyMalformedEmailErrorMessage() throws InterruptedException {

		String actualError;

		forgotPasswordPage.setEmail("rizwan123");
		forgotPasswordPage.clickSubmitButton();
		actualError = forgotPasswordPage.getEmailError();
		softAssert.assertEquals(actualError, errorMalformedEmail);

		forgotPasswordPage.setEmail("123@1123.1123");
		forgotPasswordPage.clickSubmitButton();
		actualError = forgotPasswordPage.getEmailError();
		softAssert.assertEquals(actualError, errorMalformedEmail);

		forgotPasswordPage.setEmail("a@a.a");
		forgotPasswordPage.clickSubmitButton();
		actualError = forgotPasswordPage.getEmailError();
		softAssert.assertEquals(actualError, errorMalformedEmail);

		forgotPasswordPage.setEmail("rizwan@convextech,com");
		forgotPasswordPage.clickSubmitButton();
		actualError = forgotPasswordPage.getEmailError();
		softAssert.assertEquals(actualError, errorMalformedEmail);

		softAssert.assertAll();
		Thread.sleep(2000);

	}

	@Test(priority = 7, enabled = true)
	public void verifyUnRegisteredEmailErrorMessage() throws InterruptedException {

		forgotPasswordPage.setEmail("rizwan100@convextech.com");
		forgotPasswordPage.clickSubmitButton();

		String actualError = forgotPasswordPage.getUnregisteredEmailErrorMessage();
		Assert.assertEquals(actualError, errorAccountNotRegistered);
		Thread.sleep(2000);

	}

	@Test(priority = 8, enabled = true)
	public void verifyForgotPassword() throws InterruptedException {

		forgotPasswordPage.setEmail("rizwan@convextech.com");
		forgotPasswordPage.clickSubmitButton();

		Assert.assertTrue(isWebElementDisplayed(loginPage.getInputFieldEmail()));

	}

}
