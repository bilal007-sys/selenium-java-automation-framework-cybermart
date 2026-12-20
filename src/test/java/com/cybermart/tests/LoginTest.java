package com.cybermart.tests;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.LoginPage;

public class LoginTest extends BaseClass {

	LoginPage loginPage;
	HeaderPage headerPage;
	SoftAssert softAssert;

	public static final String errorEmailRequired = "Email is required";
	public static final String errorPasswordRequired = "Password is required";
	public static final String errorMalformedEmail = "Email is invalid";
	public static final String errorInvalidEmailOrPassword = "Invalid email or password";
	public static final String errorAccountNotRegistered = "The entered email address is not connected to an account.";
	public static final String errorAccountLocked = "Your account has been locked due to invalid login attempts. Please try again after 30 minutes.";
	public static final String errorAccountLockedTime = "Your account has been locked due to invalid login attempts. Please try again after 29 minutes.";
	public static final String emailPlaceholder = "Enter your email";
	public static final String passwordPlaceholder = "Enter your password";
	public static final String loginPageTitle = "CyberMart Login";
	public static final String loginPageURL = "https://next.cybermart.com/login";
	public static final String registrationPageURL = "https://next.cybermart.com/register";

	@Test(priority = 1, enabled = true)
	public void verifyLoginPageLoaded() {

		headerPage = new HeaderPage();
		loginPage = new LoginPage();
		softAssert = new SoftAssert();

		headerPage.clickLogin();

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = true)
	public void verifyElementsLoaded() {

		softAssert.assertTrue(isWebElementDisplayed(loginPage.getLabelLogin()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getInputFieldEmail()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getInputFieldPassword()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getLinkRegister()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getButtonLogin()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getButtonLoginWithGoogle()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getButtonLoginWithFacebook()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getButtonTogglePassword()));
		softAssert.assertTrue(isWebElementDisplayed(loginPage.getLinkForgotPassword()));
		softAssert.assertAll();

	}

	/*
	 * This test case is disabled for now as used library is slow and sometimes does
	 * not return good results.
	 */
	@Test(priority = 3, enabled = false)
	public void verifyPageLayout() {

		int bugsCount = findPageLayoutBugs();
		Assert.assertEquals(bugsCount, 0);

	}

	@Test(priority = 4, enabled = true)
	public void verifyCursorPosition() {

		WebElement activeElement = driver.switchTo().activeElement();

		Assert.assertTrue(loginPage.getInputFieldEmail().equals(activeElement));

	}
/*
	@Test(priority = 5, enabled = true)
	public void verifyMinMaxCharLength() {

		int[] charLength;
		int minCharLength, maxCharLength;

		charLength = getMinMaxCharacterLength(loginPage.getInputFieldEmail());
		minCharLength = charLength[0];
		softAssert.assertEquals(minCharLength, 6);
		maxCharLength = charLength[1];
		softAssert.assertEquals(maxCharLength, 60);
		softAssert.assertAll();

	}

	@Test(priority = 6, enabled = true)
	public void verifyLoginPageURL() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(loginPageURL));

	}

	@Test(priority = 7, enabled = true)
	public void verifyLoginPageTitle() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(loginPageTitle));

	}

	@Test(priority = 8, enabled = true)
	public void verifyInputFieldsLabel() {

		String actualLabel;

		actualLabel = loginPage.getEmailFieldLabel();
		softAssert.assertEquals(actualLabel, emailPlaceholder);

		actualLabel = loginPage.getPasswordFieldLabel();
		softAssert.assertEquals(actualLabel, passwordPlaceholder);

		softAssert.assertAll();

	}

	@Test(priority = 9, enabled = true)
	public void verifyInputFieldsPlaceholder() {

		String actualPlaceholder;

		actualPlaceholder = loginPage.getEmailFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, emailPlaceholder);

		actualPlaceholder = loginPage.getPasswordFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, passwordPlaceholder);

		softAssert.assertAll();

	}

	@Test(priority = 10, enabled = true)
	public void verifyEmailRequiredErrorMessage() {

		loginPage.setPassword("Rizwan@123");
		loginPage.clickLoginButton();

		String currentError = loginPage.getEmailError();
		clearFieldData(loginPage.getInputFieldPassword());

		Assert.assertEquals(currentError, errorEmailRequired);

	}

	@Test(priority = 11, enabled = true)
	public void verifyPasswordRequiredErrorMessage() {

		loginPage.setEmail("rizwan@convextech.com");
		loginPage.clickLoginButton();

		String currentError = loginPage.getPasswordError();

		Assert.assertEquals(currentError, errorPasswordRequired);

	}

	@Test(priority = 12, enabled = true)
	public void verifyMalformedEmailErrorMessage() {

		String currentError;

		loginPage.setEmail("rizwan123");
		loginPage.setPassword("Rizwan123");
		loginPage.clickLoginButton();
		currentError = loginPage.getEmailError();
		softAssert.assertEquals(currentError, errorMalformedEmail);

		loginPage.setEmail("123@1123.1123");
		loginPage.clickLoginButton();
		currentError = loginPage.getEmailError();
		softAssert.assertEquals(currentError, errorMalformedEmail);

		loginPage.setEmail("a@a.a");
		loginPage.clickLoginButton();
		currentError = loginPage.getEmailError();
		softAssert.assertEquals(currentError, errorMalformedEmail);

		loginPage.setEmail("rizwan@convextech,com");
		loginPage.clickLoginButton();
		currentError = loginPage.getEmailError();
		softAssert.assertEquals(currentError, errorMalformedEmail);

		loginPage.setEmail("rizwan sakhi@convextech.com");
		loginPage.clickLoginButton();
		currentError = loginPage.getEmailError();
		softAssert.assertEquals(currentError, errorMalformedEmail);

		loginPage.clearFieldData(loginPage.getInputFieldEmail());
		loginPage.clearFieldData(loginPage.getInputFieldPassword());

		softAssert.assertAll();

	}

	@Test(priority = 13, enabled = true)
	public void verifyCopyMaskedPassword() {

		loginPage.setPassword("TestPassword");
		String copiedText = copyFiedData(loginPage.getInputFieldPassword());

		Assert.assertNotEquals(copiedText, "TestPassword");

	}

	@Test(priority = 14, enabled = true)
	public void verifyCopyRevealedPassword() {

		loginPage.setPassword("TestPassword");

		// Changed the password field status to visible
		loginPage.clickTogglePasswordButton();
		String copiedText = copyFiedData(loginPage.getInputFieldPassword());

		// Reset the password field state by refreshing the page
		driver.navigate().refresh();

		Assert.assertEquals(copiedText, "TestPassword");

	}

	@Test(priority = 15, enabled = true)
	public void verifyPasswordIsVisible() {

		loginPage.setPassword("Rizwan123");
		loginPage.clickTogglePasswordButton();

		String currentToggleState = loginPage.getPasswordVisibilityStatus();

		Assert.assertEquals(currentToggleState, "text");

	}

	@Test(priority = 16, enabled = true)
	public void verifyPasswordIsHidden() {

		loginPage.setPassword("Rizwan123");
		loginPage.clickTogglePasswordButton();

		String currentToggleState = loginPage.getPasswordVisibilityStatus();

		Assert.assertEquals(currentToggleState, "password");

	}

	@Test(priority = 17, enabled = true)
	public void verifyUnRegisteredEmailErrorMessage() {

		loginPage.setEmail("rizwan100@convextech.com");
		loginPage.setPassword("Rizwan123");
		loginPage.clickLoginButton();

		String currentErrorMessage = loginPage.getInvalidEmailOrPasswordError();
		Assert.assertEquals(currentErrorMessage, errorAccountNotRegistered);

	}

	@Test(priority = 18, enabled = true)
	public void verifyInvalidPasswordErrorMessage() {

		loginPage.setEmail("rizwan@convextech.com");
		loginPage.setPassword("Rizwan12345");
		loginPage.clickLoginButton();

		String currentErrorMessage = loginPage.getInvalidEmailOrPasswordError();
		Assert.assertEquals(currentErrorMessage, errorInvalidEmailOrPassword);

	}

	@Test(priority = 19, enabled = true)
	public void verifyAccountLocked() {

		loginPage.setEmail("rizwan@convextech.com");
		for (int i = 1; i < 5; i++) {
			loginPage.setPassword("Rizwan12345");
			loginPage.clickLoginButton();
		}

		String currentErrorMessage = loginPage.getInvalidEmailOrPasswordError();
		Assert.assertEquals(currentErrorMessage, errorAccountLocked);

	}

	/*
	 * This test case is disabled, due to unknown time set for locked Account. Once
	 * we know the actual time set until which the account will remain locked we
	 * will set the actual time and enable the test case.
	 */
	
/*
	@Test(priority = 32, enabled = true)
	public void verifyIsLoginRegisterLinksDisplaying() {

		SoftAssert softAssert = new SoftAssert();

		boolean isLoginLinkVisible = isWebElementDisplayed(headerPage.getLinkLogin());
		softAssert.assertFalse(isLoginLinkVisible);

		boolean isRegisterLinkVisible = isWebElementDisplayed(headerPage.getLinkRegister());
		softAssert.assertFalse(isRegisterLinkVisible);

		softAssert.assertAll();

	}
	
	*/

}