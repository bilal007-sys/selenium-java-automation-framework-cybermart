package com.cybermart.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cybermart.pages.AccountSettingsPage;
import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.LoginPage;

public class AccountSettingsTest extends BaseClass {

	public static final String AccountSettingsPageURL = "https://next.cybermart.com/account";
	public static final String AccountSettingsPageTitle = "CyberMart Account Settings";
	public static final String errorFirstNameRequired = "Enter your first name";
	public static final String errorLastNameRequired = "Enter your last name";
	public static final String errorEmailRequired = "Enter your active email address";
	public static final String errorNumberRequired = "Enter your phone number";
	public static final String errorCurrentPasswordRequired = "Enter your current password";
	public static final String errorNewPasswordRequired = "Enter your new password";
	public static final String errorConfirmPasswordRequired = "Re-enter your new password";
	public static final String errorInvalidEmail = "Enter a valid email address";
	public static final String errorInvalidNumber = "Enter a valid phone number";
	public static final String errorMalformedEmail = "Enter a valid email address";
	public static final String errorInvalidNewPassword = "Password must contain at least one number and one uppercase and lowercase letter, and at least 8 or more characters With Special Characters";
	public static final String errorPasswordMismatched = "Password does not match";
	public static final String errorInvalidCurrentPassword = "Entered current password is wrong, please enter your valid current password.";
	public static final String errorSameNewAndCurrentPassword = "New and old password cannot be same, please enter a different new password.";
	public static final String passwordChangedSuccessfully = "Your password has been changed successfully.";
	public static final String errorAddressNameRequired = "Address Name is required";
	public static final String errorStateRequired = "State is required";
	public static final String errorCityRequired = "City is required";
	public static final String errorAddressRequired = "Address is required";
	public static final String errorZipCodeRequired = "Zip Code is required";
	public static final String errorAddressTypeRequired = "Address Type is required";

	AccountSettingsPage accountSettingsPage;
	LoginPage loginPage;
	HeaderPage headerPage;
	SoftAssert softAssert;

	@Test(priority = 1, enabled = true)
	public void verifyAccountSettingsPageLoaded() throws InterruptedException {

		accountSettingsPage = new AccountSettingsPage();
		loginPage = new LoginPage();
		headerPage = new HeaderPage();
		softAssert = new SoftAssert();

		headerPage.clickLogin();

		loginPage.setEmail("rizwan3@convextech.com");
		loginPage.setPassword("Rizwan@123");
		loginPage.clickLoginButton();

		headerPage.clickProfile();
		headerPage.clickProfileMenuOption("Account");

		Thread.sleep(3000);

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = false)
	public void verifyAccountSettingsPageURL() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(AccountSettingsPageURL));

	}

	@Test(priority = 3, enabled = false)
	public void verifyAccountPageTitle() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(AccountSettingsPageTitle));

	}

	@Test(priority = 4, enabled = false)
	public void verifySaveEmptyFirstNameChanges() {

		accountSettingsPage.clickEditFirstNameButton();
		accountSettingsPage.clickSaveFirstNameChangesButton();

		String errorMessage = accountSettingsPage.getFirstNameFieldError();
		accountSettingsPage.clickDiscardFirstNameChangesButton();

		Assert.assertEquals(errorMessage, errorFirstNameRequired);

	}

	@Test(priority = 5, enabled = false)
	public void verifyFirstNameCharacterLengthCheck() {

		accountSettingsPage.clickEditFirstNameButton();
		accountSettingsPage.setFirstName("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

		String newName = accountSettingsPage.getFirstNameFieldText();
		accountSettingsPage.clickDiscardFirstNameChangesButton();
		long charCount = newName.chars().count();

		Assert.assertEquals(charCount, 32);

	}

	@Test(priority = 6, enabled = false)
	public void verifyDiscardFirstNameChanges() throws InterruptedException {

		String oldName = accountSettingsPage.getFirstName();
		String randomName = randomStringGenerator();

		accountSettingsPage.clickEditFirstNameButton();
		accountSettingsPage.setFirstName(randomName);
		accountSettingsPage.clickDiscardFirstNameChangesButton();

		String newName = accountSettingsPage.getFirstName();

		Assert.assertEquals(oldName, newName);

	}

	@Test(priority = 7, enabled = false)
	public void verifySaveFirstNameChanges() {

		String oldName = accountSettingsPage.getFirstName();
		String randomName = randomStringGenerator();

		accountSettingsPage.clickEditFirstNameButton();
		accountSettingsPage.setFirstName(randomName);
		accountSettingsPage.clickSaveFirstNameChangesButton();

		String newName = accountSettingsPage.getFirstName();

		Assert.assertNotEquals(oldName, newName);

	}

	@Test(priority = 8, enabled = false)
	public void verifySaveEmptyLastNameChanges() {

		accountSettingsPage.clickEditLastNameButton();
		accountSettingsPage.clickSaveLastNameChangesButton();

		String errorMessage = accountSettingsPage.getLastNameFieldError();
		accountSettingsPage.clickDiscardLastNameChangesButton();

		Assert.assertEquals(errorMessage, errorLastNameRequired);

	}

	@Test(priority = 9, enabled = false)
	public void verifyLastNameCharacterLengthCheck() {

		accountSettingsPage.clickEditLastNameButton();
		accountSettingsPage.setLastName("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

		String newName = accountSettingsPage.getLastNameFieldText();
		accountSettingsPage.clickDiscardLastNameChangesButton();
		long charCount = newName.chars().count();

		Assert.assertEquals(charCount, 32);

	}

	@Test(priority = 10, enabled = false)
	public void verifyDiscardLastNameChanges() throws InterruptedException {

		String oldName = accountSettingsPage.getLastName();
		String randomName = randomStringGenerator();

		accountSettingsPage.clickEditLastNameButton();
		accountSettingsPage.setLastName(randomName);
		accountSettingsPage.clickDiscardLastNameChangesButton();

		String newName = accountSettingsPage.getLastName();

		Assert.assertEquals(oldName, newName);

	}

	@Test(priority = 11, enabled = false)
	public void verifySaveLastNameChanges() {

		String oldName = accountSettingsPage.getLastName();
		String randomName = randomStringGenerator();

		accountSettingsPage.clickEditLastNameButton();
		accountSettingsPage.setLastName(randomName);
		accountSettingsPage.clickSaveLastNameChangesButton();

		String newName = accountSettingsPage.getLastName();

		Assert.assertNotEquals(oldName, newName);

	}

	@Test(priority = 12, enabled = false)
	public void verifySaveEmptyEmailChanges() {

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.clickSaveEmailChangesButton();

		String errorMessage = accountSettingsPage.getEmailFieldError();
		accountSettingsPage.clickDiscardEmailChangesButton();

		Assert.assertEquals(errorMessage, errorEmailRequired);

	}

	@Test(priority = 13, enabled = false)
	public void verifyEmailCharacterLengthCheck() {

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.setEmail("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");

		String newName = accountSettingsPage.getEmailFieldText();
		accountSettingsPage.clickDiscardEmailChangesButton();
		long charCount = newName.chars().count();

		Assert.assertEquals(charCount, 32);

	}

	@Test(priority = 14, enabled = false)
	public void verifyDiscardEmailChanges() throws InterruptedException {

		String oldEmail = accountSettingsPage.getEmail();

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.setEmail("anyemail@convextech.com");
		accountSettingsPage.clickDiscardEmailChangesButton();

		String newEmail = accountSettingsPage.getEmail();

		Assert.assertEquals(oldEmail, newEmail);

	}

	@Test(priority = 15, enabled = false)
	public void verifyMalformedEmailErrorMessage() {

		String currenterrorInvalidEmail;

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.setEmail("rizwan123");
		accountSettingsPage.clickSaveEmailChangesButton();
		currenterrorInvalidEmail = accountSettingsPage.getEmailFieldError();
		softAssert.assertEquals(currenterrorInvalidEmail, errorMalformedEmail);

		accountSettingsPage.setEmail("123@1123.1123");
		accountSettingsPage.clickSaveEmailChangesButton();
		currenterrorInvalidEmail = accountSettingsPage.getEmailFieldError();
		softAssert.assertEquals(currenterrorInvalidEmail, errorMalformedEmail);

		accountSettingsPage.setEmail("a@a.a");
		accountSettingsPage.clickSaveEmailChangesButton();
		currenterrorInvalidEmail = accountSettingsPage.getEmailFieldError();
		softAssert.assertEquals(currenterrorInvalidEmail, errorMalformedEmail);

		accountSettingsPage.setEmail("rizwan@convextech,com");
		accountSettingsPage.clickSaveEmailChangesButton();
		currenterrorInvalidEmail = accountSettingsPage.getEmailFieldError();
		softAssert.assertEquals(currenterrorInvalidEmail, errorMalformedEmail);

		softAssert.assertAll();

	}

	@Test(priority = 16, enabled = false)
	public void verifySaveEmailChanges() {

		String oldEmail = accountSettingsPage.getEmail();

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.setEmail("anyemail@convextech.com");
		accountSettingsPage.clickSaveEmailChangesButton();

		String newEmail = accountSettingsPage.getEmail();

		Assert.assertNotEquals(oldEmail, newEmail);

		accountSettingsPage.clickEditEmailButton();
		accountSettingsPage.setEmail("rizwan3@convextech.com");
		accountSettingsPage.clickSaveEmailChangesButton();

	}

	@Test(priority = 17, enabled = false)
	public void verifySaveEmptyNumberChanges() {

		accountSettingsPage.clickEditNumberButton();
		accountSettingsPage.clearNumber();
		accountSettingsPage.clickSaveNumberChangesButton();

		String errorMessage = accountSettingsPage.getNumberFieldError();
		accountSettingsPage.clickDiscardNumberChangesButton();

		Assert.assertEquals(errorMessage, errorNumberRequired);

	}

	@Test(priority = 18, enabled = false)
	public void verifyNumberCharacterLengthCheck() {

		accountSettingsPage.clickEditNumberButton();
		accountSettingsPage.clearNumber();
		accountSettingsPage.setNumber("123456789012345");

		String newName = accountSettingsPage.getNumberFieldText();
		accountSettingsPage.clickDiscardNumberChangesButton();
		long charCount = newName.chars().count();

		Assert.assertEquals(charCount, 15);

	}

	@Test(priority = 19, enabled = false)
	public void verifyDiscardNumberChanges() throws InterruptedException {

		String oldNumber = accountSettingsPage.getNumber();
		String randomNumber = randomNumberGenerator();

		accountSettingsPage.clickEditNumberButton();
		accountSettingsPage.clearNumber();
		accountSettingsPage.setNumber(randomNumber);
		accountSettingsPage.clickDiscardNumberChangesButton();

		String newNumber = accountSettingsPage.getNumber();

		Assert.assertEquals(oldNumber, newNumber);

	}

	@Test(priority = 20, enabled = false)
	public void verifyInvalidNumberErrorMessage() {

		String randomNumber = randomNumberGenerator();

		accountSettingsPage.clickEditNumberButton();
		accountSettingsPage.clearNumber();
		accountSettingsPage.setNumber(randomNumber);
		accountSettingsPage.clickSaveNumberChangesButton();

		String errorMessage = accountSettingsPage.getNumberFieldError();
		accountSettingsPage.clickDiscardNumberChangesButton();

		Assert.assertEquals(errorMessage, errorInvalidNumber);

	}

	@Test(priority = 21, enabled = false)
	public void verifySaveNumberChanges() {

		String oldNumber = accountSettingsPage.getNumber();
		String randomNumber = randomNumberGenerator();

		accountSettingsPage.clickEditNumberButton();
		accountSettingsPage.clearNumber();
		accountSettingsPage.setNumber(322 + randomNumber);
		accountSettingsPage.clickSaveNumberChangesButton();

		String newNumber = accountSettingsPage.getNumber();

		Assert.assertNotEquals(oldNumber, newNumber);

	}

	@Test(priority = 22, enabled = false)
	public void verifyCurrentPasswordRequiredErrorMessage() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.clickUpdatePasswordButton();

		String errorMessage = accountSettingsPage.getCurrentPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorCurrentPasswordRequired);

	}

	@Test(priority = 23, enabled = false)
	public void verifyNewPasswordRequiredErrorMessage() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.clickUpdatePasswordButton();

		String errorMessage = accountSettingsPage.getNewPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorCurrentPasswordRequired);

	}

	@Test(priority = 24, enabled = false)
	public void verifyConfirmPasswordRequiredErrorMessage() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.clickUpdatePasswordButton();

		String errorMessage = accountSettingsPage.getConfirmPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorCurrentPasswordRequired);

	}

	@Test(priority = 25, enabled = false)
	public void verifyIsCurrentPasswordVisible() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("@nyNewPassword");
		accountSettingsPage.clickToggleCurrentPasswordButton();

		String passwordState = accountSettingsPage.getCurrentPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "text");

	}

	@Test(priority = 26, enabled = false)
	public void verifyIsCurrentPasswordHidden() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("@nyNewPassword");
		accountSettingsPage.clickToggleCurrentPasswordButton();
		accountSettingsPage.clickToggleCurrentPasswordButton();

		String passwordState = accountSettingsPage.getCurrentPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "password");

	}

	@Test(priority = 27, enabled = false)
	public void verifyIsNewPasswordVisible() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setNewPassword("@nyNewPassword");
		accountSettingsPage.clickToggleNewPasswordButton();

		String passwordState = accountSettingsPage.getNewPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "text");

	}

	@Test(priority = 28, enabled = false)
	public void verifyIsNewPasswordHidden() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setNewPassword("@nyNewPassword");
		accountSettingsPage.clickToggleNewPasswordButton();
		accountSettingsPage.clickToggleNewPasswordButton();

		String passwordState = accountSettingsPage.getNewPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "password");

	}

	@Test(priority = 29, enabled = false)
	public void verifyIsConfirmPasswordVisible() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setConfirmPassword("@nyNewPassword");
		accountSettingsPage.clickToggleConfirmPasswordButton();

		String passwordState = accountSettingsPage.getConfirmPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "text");

	}

	@Test(priority = 30, enabled = false)
	public void verifyIsConfirmPasswordHidden() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setConfirmPassword("@nyNewPassword");
		accountSettingsPage.clickToggleConfirmPasswordButton();
		accountSettingsPage.clickToggleConfirmPasswordButton();

		String passwordState = accountSettingsPage.getConfirmPasswordToggleState();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(passwordState, "password");

	}

	@Test(priority = 31, enabled = false)
	public void verifyInvalidPasswordErrorMessage() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan@123");
		accountSettingsPage.setNewPassword("test");

		String errorMessage = accountSettingsPage.getNewPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorInvalidNewPassword);

	}

	@Test(priority = 32, enabled = false)
	public void verifyMismatchedPasswordErrorMessage() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan@123");
		accountSettingsPage.setNewPassword("Test@1234");
		accountSettingsPage.setConfirmPassword("Test12345");

		String errorMessage = accountSettingsPage.getConfirmPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorPasswordMismatched);

	}

	@Test(priority = 33, enabled = false)
	public void verifyInvalidCurrentPasswordErrorMessage() throws InterruptedException {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan123");
		accountSettingsPage.setNewPassword("Test@12345");
		accountSettingsPage.setConfirmPassword("Test@12345");
		accountSettingsPage.clickUpdatePasswordButton();
		Thread.sleep(2000);
		String errorMessage = accountSettingsPage.getInvalidPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorInvalidCurrentPassword);

	}

	@Test(priority = 34, enabled = false)
	public void verifyNewAndCurrentPasswordSameErrorMessage() throws InterruptedException {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan@123");
		accountSettingsPage.setNewPassword("Rizwan@123");
		accountSettingsPage.setConfirmPassword("Rizwan@123");
		accountSettingsPage.clickUpdatePasswordButton();
		Thread.sleep(2000);
		String errorMessage = accountSettingsPage.getInvalidPasswordErrorMessage();
		accountSettingsPage.clickDiscardPasswordChangesButton();

		Assert.assertEquals(errorMessage, errorSameNewAndCurrentPassword);

	}

	@Test(priority = 35, enabled = false)
	public void verifyChangePasswordSuccessfully() {

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan@123");
		accountSettingsPage.setNewPassword("Rizwan@1234");
		accountSettingsPage.setConfirmPassword("Rizwan@1234");
		accountSettingsPage.clickUpdatePasswordButton();

		Assert.assertTrue(accountSettingsPage.isPasswordEditable());

		accountSettingsPage.clickEditPasswordButton();
		accountSettingsPage.setCurrentPassword("Rizwan@1234");
		accountSettingsPage.setNewPassword("Rizwan@123");
		accountSettingsPage.setConfirmPassword("Rizwan@123");
		accountSettingsPage.clickUpdatePasswordButton();

	}

	@Test(priority = 36, enabled = false)
	public void verifyAddAddressWithEmptyName() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getAddressNameError();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorAddressNameRequired);

	}

	@Test(priority = 37, enabled = false)
	public void verifyAddressNameCharacterlength() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("Test name for the Address name field");
		String addressName = accountSettingsPage.getAddressNameFieldText();
		long charCount = addressName.chars().count();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(charCount, 32);

	}

	@Test(priority = 38, enabled = false)
	public void verifyAddAddressWithoutSelectingState() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getSelectStateError();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorStateRequired);

	}

	@Test(priority = 39, enabled = false)
	public void verifyAddAddressWithoutSelectingCity() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getSelectStateError();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorStateRequired);

	}

	@Test(priority = 40, enabled = false)
	public void verifyAddAddressWithEmptyAddress1() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getAddress1Error();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorAddressRequired);

	}

	@Test(priority = 41, enabled = false)
	public void verifyAddress1Characterlength() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddress1(
				"This is to thest the character length check applied on the address 1 field. The address to be set in the address 1 field is Test address.");
		String address1 = accountSettingsPage.getAddress1FieldText();
		long charCount = address1.chars().count();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(charCount, 128);

	}

	@Test(priority = 42, enabled = false)
	public void verifyAddAddressWithEmptyAddress2() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getAddress2Error();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorAddressRequired);

	}

	@Test(priority = 43, enabled = false)
	public void verifyAddress2Characterlength() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddress2(
				"This is to thest the character length check applied on the address 1 field. The address to be set in the address 1 field is Test address.");
		String address2 = accountSettingsPage.getAddress2FieldText();
		long charCount = address2.chars().count();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(charCount, 128);

	}

	@Test(priority = 44, enabled = false)
	public void verifyAddAddressWithEmptyZipCode() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getAddress2Error();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorAddressRequired);

	}

	@Test(priority = 45, enabled = false)
	public void verifyZipCodeCharacterlength() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setZipCode("543245234");
		String zipcode = accountSettingsPage.getZipCodeFieldText();
		long charCount = zipcode.chars().count();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(charCount, 5);

	}

	@Test(priority = 46, enabled = false)
	public void verifyAddAddressWithoutSelectingAddressType() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("test");
		accountSettingsPage.setAddress1("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setAddress2("Office # 803D, 8th floor, City Tower main boulevard Gulberg.");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.clickAddAddressButton();

		String errorMessage = accountSettingsPage.getAddressTpeError();

		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertEquals(errorMessage, errorAddressTypeRequired);

	}

	@Test(priority = 47, enabled = false)
	public void verifyCitiesForBalouchistan() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Baluchistan");
		boolean result = accountSettingsPage.selectCity("Barkhan");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 48, enabled = false)
	public void verifyCitiesForFDA() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Federal Capital Area");
		boolean result = accountSettingsPage.selectCity("Barkhan");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 49, enabled = false)
	public void verifyCitiesForFAT() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Federally administered Tribal");
		boolean result = accountSettingsPage.selectCity("Barkhan");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 50, enabled = false)
	public void verifyCitiesForNWF() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("North-West Frontier");
		boolean result = accountSettingsPage.selectCity("Barkhan");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 51, enabled = false)
	public void verifyCitiesForNA() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Northern Areas");
		boolean result = accountSettingsPage.selectCity("Barkhan");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 52, enabled = false)
	public void verifyCitiesForPunjab() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Punjab");
		boolean result = accountSettingsPage.selectCity("Abohar");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 53, enabled = false)
	public void verifyCitiesForSindh() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.selectState("Sindh");
		boolean result = accountSettingsPage.selectCity("Adilpur");
		accountSettingsPage.clickCancelToAddAddressButton();

		Assert.assertTrue(result);

	}

	@Test(priority = 54, enabled = false)
	public void verifyAddNewAddressSuccess() {

		accountSettingsPage.clickAddNewAddressButton();

		accountSettingsPage.setAddressName("My Address");
		accountSettingsPage.selectState("Punjab");
		accountSettingsPage.selectCity("Lahore");
		accountSettingsPage.setAddress1("Office 803D 8th floor City Tower main boulevard Gulberg");
		accountSettingsPage.setAddress2("Office 803D 8th floor City Tower main boulevard Gulberg");
		accountSettingsPage.setZipCode("54000");
		accountSettingsPage.selectAddressType("Work");
		accountSettingsPage.clickAddAddressButton();

		boolean result = accountSettingsPage.getListOfAddresses();

		Assert.assertTrue(result);

	}

	@Test(priority = 55, enabled = false)
	public void verifyUpdateAddressSuccess() {

		accountSettingsPage.clickEditAddress();

		accountSettingsPage.setEditAddressName("Editted: My Address");
		accountSettingsPage.changeSelectedState("Baluchistan");
		accountSettingsPage.changeSelectedCity("Bhag");
		accountSettingsPage.editAdderss1("Editted: Office 803D 8th floor City Tower main boulevard Gulberg");
		accountSettingsPage.editAdderss2("Editted: Office 803D 8th floor City Tower main boulevard Gulberg");
		accountSettingsPage.editZipCode("54123");
		accountSettingsPage.changeSelectedAddressType("Work");
		accountSettingsPage.clickUpdateAddressButton();

		boolean result = accountSettingsPage.getListOfAddresses();

		Assert.assertTrue(result);

	}

	@Test(priority = 56, enabled = true)
	public void verifyDeleteAddressSuccess() {

		accountSettingsPage.clickDeleteAddress();

		boolean result = accountSettingsPage.isAddressesDeleted();

		Assert.assertTrue(result);

	}

}