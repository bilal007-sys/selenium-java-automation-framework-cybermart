package com.cybermart.tests;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.RegistrationPage;

public class RegistrationTest extends BaseClass {

	HeaderPage headerPage;
	RegistrationPage registerPage;
	SoftAssert softAssert;

	public static final String registrationPageURL = "https://next.cybermart.com/register";
	public static final String registrationPageTitle = "CyberMart Registration";
	public static final String firstNamePlaceholder = "First Name";
	public static final String lastNamePlaceholder = "Last Name";
	public static final String emailPlaceholder = "Email";
	public static final String passwordPlaceholder = "Password";
	public static final String confirmPasswordPlaceholder = "Confirm Password";
	public static final String phoneNumber = "Phone Number";
	public static final String errorFirstNameRequired = "Enter your first name";
	public static final String errorLastNameRequired = "Enter your last name";
	public static final String errorEmailRequired = "Enter your active email address";
	public static final String errorPasswordRequired = "Enter your password";
	public static final String errorConfirmPasswordRequired = "Re-enter your password";
	public static final String errorPhoneNumberRequired = "Enter your active phone number";
	public static final String errorInvalidPhoneNumber = "Please enter a valid phone number";
	public static final String errorMalformedEmail = "Enter a valid email address";
	public static final String errorPasswordMismatched = "Password does not match";
	public static final String errorEmailAlreadyRegistered = "This email address is registered already, please login.";
	public static final String errorTermsConditions = "You must accept terms and conditions";
	public static final String errorWeakPassword = "Password must contain at least one number, one uppercase and lowercase letter and at least 8 or more characters with special characters";

	@Test(priority = 1, enabled = true)
	public void verifyRegistrationPageLoaded() {

		headerPage = new HeaderPage();
		registerPage = new RegistrationPage();
		softAssert = new SoftAssert();

		headerPage.clickRegister();

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = false)
	public void verifyElementsLoaded() {

		softAssert.assertTrue(registerPage.isFirstNameFieldVisible());
		softAssert.assertTrue(registerPage.isLastNameFieldVisible());
		softAssert.assertTrue(registerPage.isEmailFieldVisible());
		softAssert.assertTrue(registerPage.isPasswordFieldVisible());
		softAssert.assertTrue(registerPage.isConfirmPasswordFieldVisible());
		softAssert.assertTrue(registerPage.isPhoneNumberFieldVisible());
		softAssert.assertTrue(registerPage.isTermsConditionsCheckboxVisible());
		softAssert.assertTrue(registerPage.isTermsConditionsLinkVisible());
		softAssert.assertTrue(registerPage.isRegisterButtonVisible());
		softAssert.assertTrue(registerPage.isLoginLinkVisible());
		softAssert.assertTrue(registerPage.isGoogleButtonVisible());
		softAssert.assertTrue(registerPage.isFacebookButtonVisible());
		softAssert.assertTrue(registerPage.isTogglePasswordButtonVisible());
		softAssert.assertTrue(registerPage.isToggleConfirmPasswordButtonVisible());
		softAssert.assertAll();
	}

	/*
	 * This test case is disabled, because the currently used library is too slow
	 * and the shared results are not much useful.
	 */
	@Test(priority = 3, enabled = false)
	public void verifyPageLayout() {

		int bugsCount = findPageLayoutBugs();
		Assert.assertEquals(bugsCount, 0);

	}

	@Test(priority = 4, enabled = true)
	public void verifyCursorPosition() {

		WebElement activeElement = driver.switchTo().activeElement();

		Assert.assertTrue(registerPage.getInputFieldFirstName().equals(activeElement));

	}

	@Test(priority = 5, enabled = true)
	public void verifyMinMaxCharLength() {

		int[] charLength;
		int minCharLength, maxCharLength;

		charLength = getMinMaxCharacterLength(registerPage.getInputFieldFirstName());
		minCharLength = charLength[0];
		softAssert.assertEquals(minCharLength, 1);
		maxCharLength = charLength[1];
		softAssert.assertEquals(maxCharLength, 256);

		charLength = getMinMaxCharacterLength(registerPage.getInputFieldLastName());
		minCharLength = charLength[0];
		softAssert.assertEquals(minCharLength, 1);
		maxCharLength = charLength[1];
		softAssert.assertEquals(maxCharLength, 256);

		charLength = getMinMaxCharacterLength(registerPage.getInputFieldEmail());
		minCharLength = charLength[0];
		softAssert.assertEquals(minCharLength, 6);
		maxCharLength = charLength[1];
		softAssert.assertEquals(maxCharLength, 60);

		softAssert.assertAll();

	}

	@Test(priority = 6, enabled = true)
	public void verifyRegisterPageURL() throws InterruptedException {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(registrationPageURL));

	}

	@Test(priority = 7, enabled = true)
	public void verifyRegistrationPageTitle() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(registrationPageTitle));

	}

	@Test(priority = 8, enabled = true)
	public void verifyInputFieldsLabel() {

		String actualLabel;

		actualLabel = registerPage.getFirstNameFieldLabel();
		softAssert.assertEquals(actualLabel, firstNamePlaceholder);

		actualLabel = registerPage.getLastNameFieldLabel();
		softAssert.assertEquals(actualLabel, lastNamePlaceholder);

		actualLabel = registerPage.getEmailFieldLabel();
		softAssert.assertEquals(actualLabel, emailPlaceholder);

		actualLabel = registerPage.getPasswordFieldLabel();
		softAssert.assertEquals(actualLabel, passwordPlaceholder);

		actualLabel = registerPage.getConfirmPasswordFieldLabel();
		softAssert.assertEquals(actualLabel, confirmPasswordPlaceholder);

		actualLabel = registerPage.getPhoneNumberFieldLabel();
		softAssert.assertEquals(actualLabel, phoneNumber);

		softAssert.assertAll();

	}

	@Test(priority = 9, enabled = true)
	public void verifyInputFieldsPlaceholder() {

		String actualPlaceholder;

		actualPlaceholder = registerPage.getFirstNameFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, firstNamePlaceholder);

		actualPlaceholder = registerPage.getLastNameFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, lastNamePlaceholder);

		actualPlaceholder = registerPage.getEmailFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, emailPlaceholder);

		actualPlaceholder = registerPage.getPasswordFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, passwordPlaceholder);

		actualPlaceholder = registerPage.getConfirmPasswordFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, confirmPasswordPlaceholder);

		actualPlaceholder = registerPage.getPhoneNumberFieldPlaceholder();
		softAssert.assertEquals(actualPlaceholder, phoneNumber);

		softAssert.assertAll();

	}

	@Test(priority = 10, enabled = true)
	public void verifyInputRequiredErrorMessages() {

		String actualErrorMessage;

		registerPage.clickRegisterButton();

		actualErrorMessage = registerPage.getFirstNameError();
		softAssert.assertEquals(actualErrorMessage, errorFirstNameRequired);

		actualErrorMessage = registerPage.getLastNameError();
		softAssert.assertEquals(actualErrorMessage, errorLastNameRequired);

		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorEmailRequired);

		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorPasswordRequired);

		actualErrorMessage = registerPage.getConfirmPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorConfirmPasswordRequired);

		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorPhoneNumberRequired);

		actualErrorMessage = registerPage.getTermsConditionsError();
		softAssert.assertEquals(actualErrorMessage, errorTermsConditions);

		softAssert.assertAll();

	}

	@Test(priority = 11, enabled = true)
	public void verifyMalformedEmailErrorMessage() {

		String actualErrorMessage;

		registerPage.setEmail("rizwan123");
		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorMalformedEmail);

		registerPage.setEmail("123@1123.1123");
		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorMalformedEmail);

		registerPage.setEmail("a@a.a");
		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorMalformedEmail);

		registerPage.setEmail("rizwan@convextech,com");
		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorMalformedEmail);

		registerPage.setEmail("rizwan sakhi@convextech.com");
		actualErrorMessage = registerPage.getEmailError();
		softAssert.assertEquals(actualErrorMessage, errorMalformedEmail);

		softAssert.assertAll();

	}

	@Test(priority = 12, enabled = true)
	public void verifyErrorEmailAlreadyRegistered() {

		registerPage.setFirstName("Muhammad");
		registerPage.setLastName("Rizwan");
		registerPage.setEmail("rizwan@convextech.com");
		registerPage.setPassword("Rizwan@123");
		registerPage.setConfirmPassword("Rizwan@123");
		registerPage.setPhoneNumber("3224083733");
		registerPage.clickTermsConditionCheckbox();
		registerPage.clickRegisterButton();

		String actualErrorMessage = registerPage.getRegistrationFailedError();
		Assert.assertEquals(actualErrorMessage, errorEmailAlreadyRegistered);

	}

	@Test(priority = 13, enabled = true)
	public void verifyCopyMaskedPassword() {

		String copiedText;

		registerPage.setPassword("TestPassword");
		copiedText = registerPage.copyFiedData(registerPage.getInputFieldPassword());
		softAssert.assertNotEquals(copiedText, "TestPassword");

		registerPage.setConfirmPassword("TestPassword");
		copiedText = registerPage.copyFiedData(registerPage.getInputFieldConfirmPassword());
		softAssert.assertNotEquals(copiedText, "TestPassword");

		softAssert.assertAll();

	}

	@Test(priority = 13, enabled = true)
	public void verifyCopyUnMaskedPassword() {

		String copiedText;

		registerPage.setPassword("TestPassword");
		registerPage.clickTogglePasswordButton();
		copiedText = registerPage.copyFiedData(registerPage.getInputFieldPassword());
		softAssert.assertEquals(copiedText, "TestPassword");

		registerPage.setConfirmPassword("TestPassword");
		registerPage.clickToggleConfirmPasswordButton();
		copiedText = registerPage.copyFiedData(registerPage.getInputFieldConfirmPassword());
		softAssert.assertEquals(copiedText, "TestPassword");

		driver.navigate().refresh();

		softAssert.assertAll();

	}

	@Test(priority = 14, enabled = true)
	public void verifyPasswordIsVisible() {

		String currentPasswordVisibility;

		registerPage.setPassword("Rizwan123");
		registerPage.clickTogglePasswordButton();
		currentPasswordVisibility = registerPage.getPasswordVisibilityStatus();
		softAssert.assertEquals(currentPasswordVisibility, "text");

		registerPage.setConfirmPassword("Rizwan123");
		registerPage.clickToggleConfirmPasswordButton();
		currentPasswordVisibility = registerPage.getConfirmPasswordVisibilityStatus();
		softAssert.assertEquals(currentPasswordVisibility, "text");

		softAssert.assertAll();

	}

	@Test(priority = 15, enabled = true)
	public void verifyPasswordIsHidden() {

		String currentPasswordVisibility;

		registerPage.setPassword("Rizwan123");
		registerPage.clickTogglePasswordButton();
		currentPasswordVisibility = registerPage.getPasswordVisibilityStatus();
		softAssert.assertEquals(currentPasswordVisibility, "password");

		registerPage.setConfirmPassword("Rizwan123");
		registerPage.clickToggleConfirmPasswordButton();
		currentPasswordVisibility = registerPage.getConfirmPasswordVisibilityStatus();
		softAssert.assertEquals(currentPasswordVisibility, "password");

		softAssert.assertAll();

	}

	@Test(priority = 16, enabled = true)
	public void verifyPasswordMismatchedErrorMessage() {

		registerPage.setPassword("Rizwan@123");
		registerPage.setConfirmPassword("Rizwan@12345");

		String actualErrorMessage = registerPage.getConfirmPasswordError();
		Assert.assertEquals(actualErrorMessage, errorPasswordMismatched);

	}

	@Test(priority = 17, enabled = true)
	public void verifyPasswordStrength() {

		String actualErrorMessage;

		registerPage.setPassword("rizwan");
		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorWeakPassword);

		registerPage.setPassword("rizwan123");
		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorWeakPassword);

		registerPage.setPassword("rizwan@123");
		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorWeakPassword);

		registerPage.setPassword("Rizwan123");
		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorWeakPassword);

		registerPage.setPassword("Riz@123");
		actualErrorMessage = registerPage.getPasswordError();
		softAssert.assertEquals(actualErrorMessage, errorWeakPassword);

		softAssert.assertAll();

	}

	@Test(priority = 18, enabled = true)
	public void verifyInvalidNumberErrorMessage() {

		String actualErrorMessage;

		registerPage.setPhoneNumber("");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		registerPage.setPhoneNumber("1234");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		registerPage.setPhoneNumber("1234567890");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		registerPage.setPhoneNumber("+923224083733");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		registerPage.setPhoneNumber("03224083733");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		registerPage.setPhoneNumber("0322 4083733");
		actualErrorMessage = registerPage.getPhoneNumberError();
		softAssert.assertEquals(actualErrorMessage, errorInvalidPhoneNumber);

		softAssert.assertAll();

	}

	@Test(priority = 19, enabled = true)
	public void verifyRegisterButtonDisabled() {

		boolean buttonState = registerPage.isRegisterButtonEnabled();
		Assert.assertFalse(buttonState);

	}

	@Test(priority = 21, enabled = true)
	public void verifyTermsErrorMessage() {

		registerPage.setFirstName("Rizwan");
		registerPage.setLastName("Kayani");
		registerPage.setEmail("rizwan@convextech.com");
		registerPage.setPassword("Rizwan@123");
		registerPage.setConfirmPassword("Rizwan@123");
		registerPage.setPhoneNumber("3224083733");
		registerPage.clickRegisterButton();

		String actualErrorMessage = registerPage.getTermsConditionsError();
		Assert.assertEquals(actualErrorMessage, errorEmailAlreadyRegistered);

	}

	@Test(priority = 22, enabled = true)
	public void verifyRegistrationWithRegisteredEmail() {

		registerPage.setFirstName("Rizwan");
		registerPage.setLastName("Kayani");
		registerPage.setEmail("rizwan@convextech.com");
		registerPage.setPassword("Rizwan@123");
		registerPage.setConfirmPassword("Rizwan@123");
		registerPage.setPhoneNumber("3224083733");
		registerPage.clickTermsConditionCheckbox();
		registerPage.clickRegisterButton();

		String actualErrorMessage = registerPage.getRegistrationFailedError();
		Assert.assertEquals(actualErrorMessage, errorEmailAlreadyRegistered);

	}

	@Test(priority = 23, enabled = true)
	public void verifyIsRegistrationSuccessfull() {

		registerPage.setFirstName("Rizwan");
		registerPage.setLastName("Kayani");
		registerPage.setEmail("rizwan002@convextech.com");
		registerPage.setPassword("Rizwan@123");
		registerPage.setConfirmPassword("Rizwan@123");
		registerPage.setPhoneNumber("3224083733");
		registerPage.clickTermsConditionCheckbox();
		registerPage.clickRegisterButton();

		boolean registrationSuccess = headerPage.isLoggedIn();
		Assert.assertTrue(registrationSuccess, "Failed to login!");

	}

}