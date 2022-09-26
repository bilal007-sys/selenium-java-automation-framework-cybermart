package com.cybermart.pages;

import java.time.Duration;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cybermart.tests.BaseClass;

public class RegistrationPage extends BaseClass {

	public RegistrationPage() {

		elementsInitializer();

	}

	@FindBy(id = "registerForm-firstName-label")
	WebElement labelInputFieldFirstName;

	@FindBy(id = "registerForm-lastName-label")
	WebElement labelInputFieldLastName;

	@FindBy(id = "registerForm-userEmail-label")
	WebElement labelInputFieldEmail;

	@FindBy(id = "registerForm-Password-label")
	WebElement labelInputFieldPassword;

	@FindBy(id = "registerForm-ConfirmPassword-label")
	WebElement labelInputFieldConfirmPassword;

	@FindBy(id = "registerForm-phoneNumber-label")
	WebElement labelInputFieldPhoneNumber;

	@FindBy(id = "registerForm-firstName")
	WebElement inputFieldFirstName;

	@FindBy(id = "registerForm-lastName")
	WebElement inputFieldLastName;

	@FindBy(id = "registerForm-userEmail")
	WebElement inputFieldEmail;

	@FindBy(id = "registerForm-Password")
	WebElement inputFieldPassword;

	@FindBy(id = "registerForm-ConfirmPassword")
	WebElement inputFieldConfirmPassword;

	@FindBy(id = "registerForm-userAddressPhoneNo")
	WebElement inputFieldPhoneNumber;

	@FindBy(name = "checkbox")
	WebElement checkboxTermsConditions;

	@FindBy(id = "showTermsAndConditions")
	WebElement linkTermsConditions;

	@FindBy(id = "registerForm-submitBtn")
	WebElement buttonRegister;

	@FindBy(id = "registerForm-loginLink")
	WebElement linkLogin;

	@FindBy(id = "registerForm-firstName-helper-text")
	WebElement errorFirstName;

	@FindBy(id = "registerForm-lastName-helper-text")
	WebElement errorLastName;

	@FindBy(id = "registerForm-userEmail-helper-text")
	WebElement errorEmail;

	@FindBy(id = "registerForm-Password-helper-text")
	WebElement errorPassword;

	@FindBy(id = "registerForm-ConfirmPassword-helper-text")
	WebElement errorConfirmPassword;

	@FindBy(id = "phoneNumberError")
	WebElement errorPhoneNumber;

	@FindBy(id = "registerForm-TermsAndConditionsCheckboxError")
	WebElement errorTermsConditions;

	@FindBy(id = "registerForm-ServerError")
	WebElement errorRegistration;

	@FindBy(id = "togglePassword")
	WebElement buttonTogglePassword;

	@FindBy(id = "toggleConfirmPassword")
	WebElement buttonToggleConfirmPassword;

	@FindBy(id = "registerForm-googleBtn")
	WebElement buttonLoginWithGoogle;

	@FindBy(id = "registerForm-facebook-btn")
	WebElement buttonLoginWithFacebook;

	@FindBy(id = "identifierId")
	WebElement inputFieldGoogleEmail;

	@FindBy(id = "identifierNext")
	WebElement buttonNextGoogleEmail;

	@FindBy(name = "password")
	WebElement inputFieldGooglePassword;

	@FindBy(id = "passwordNext")
	WebElement buttonNextGooglePassword;

	@FindBy(id = "email")
	WebElement inputFieldFacebookEmail;

	@FindBy(id = "pass")
	WebElement inputFieldFacebookPassword;

	@FindBy(id = "loginbutton")
	WebElement buttonFacebookLogin;

	@FindBy(xpath = "//*[@id=\"togglePassword\"]/svg")
	WebElement iconTogglePassword;

	@FindBy(xpath = "//*[@id=\"toggleConfirmPassword\"]/svg")
	WebElement iconToggleConfirmPassword;

	public void clickFirstNameField() {

		inputFieldFirstName.click();

	}

	public void clickLastNameField() {

		inputFieldLastName.click();

	}

	public void clickEmailField() {

		inputFieldEmail.click();

	}

	public void clickPasswordField() {

		inputFieldPassword.click();

	}

	public void clickConfirmPasswordField() {

		inputFieldConfirmPassword.click();

	}

	public void clickPhoneNumberField() {

		inputFieldPhoneNumber.click();

	}

	public void clickTermsConditionsLink() {

		linkTermsConditions.click();

	}

	public void clickTermsConditionCheckbox() {

		checkboxTermsConditions.click();

	}

	public void clicLoginLink() {

		linkLogin.click();

	}

	public void clickRegisterButton() {

		buttonRegister.click();

	}

	public void clickTogglePasswordButton() {

		buttonTogglePassword.click();

	}

	public void clickToggleConfirmPasswordButton() {

		buttonToggleConfirmPassword.click();

	}

	public WebElement getInputFieldFirstName() {

		return inputFieldFirstName;

	}

	public WebElement getInputFieldLastName() {

		return inputFieldLastName;

	}

	public WebElement getInputFieldEmail() {

		return inputFieldEmail;

	}

	public WebElement getInputFieldPassword() {

		return inputFieldPassword;

	}

	public WebElement getInputFieldConfirmPassword() {

		return inputFieldConfirmPassword;

	}

	public String getFirstNameFieldLabel() {

		return labelInputFieldFirstName.getText();

	}

	public String getLastNameFieldLabel() {

		return labelInputFieldLastName.getText();

	}

	public String getEmailFieldLabel() {

		return labelInputFieldEmail.getText();

	}

	public String getPasswordFieldLabel() {

		return labelInputFieldPassword.getText();

	}

	public String getConfirmPasswordFieldLabel() {

		return labelInputFieldConfirmPassword.getText();

	}

	public String getPhoneNumberFieldLabel() {

		return labelInputFieldPhoneNumber.getText();

	}

	public String getFirstNameFieldPlaceholder() {

		return inputFieldFirstName.getAttribute("placeholder");

	}

	public String getLastNameFieldPlaceholder() {

		return inputFieldLastName.getAttribute("placeholder");

	}

	public String getEmailFieldPlaceholder() {

		return inputFieldEmail.getAttribute("placeholder");

	}

	public String getPasswordFieldPlaceholder() {

		return inputFieldPassword.getAttribute("placeholder");

	}

	public String getConfirmPasswordFieldPlaceholder() {

		return inputFieldConfirmPassword.getAttribute("placeholder");

	}

	public String getPhoneNumberFieldPlaceholder() {

		return inputFieldPhoneNumber.getAttribute("placeholder");

	}

	public String getFirstNameError() {

		return errorFirstName.getText();

	}

	public String getLastNameError() {

		return errorLastName.getText();

	}

	public String getEmailError() {

		try {

			return errorEmail.getText();

		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return "Bug: Error message did not displayed!";

		}

	}

	public String getPasswordError() {

		return errorPassword.getText();

	}

	public String getConfirmPasswordError() {

		return errorConfirmPassword.getText();

	}

	public String getPhoneNumberError() {

		return errorPhoneNumber.getText();

	}

	public String getTermsConditionsError() {

		return errorTermsConditions.getText();

	}

	public String getRegistrationFailedError() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(errorRegistration));
		return errorRegistration.getText();

	}

	public void setFirstName(String firstName) {

		clearFieldData(inputFieldFirstName);
		inputFieldFirstName.sendKeys(firstName);

	}

	public void setLastName(String lastName) {

		clearFieldData(inputFieldLastName);
		inputFieldLastName.sendKeys(lastName);

	}

	public void setEmail(String email) {

		clearFieldData(inputFieldEmail);
		inputFieldEmail.sendKeys(email);

	}

	public void setPassword(String password) {

		clearFieldData(inputFieldPassword);
		inputFieldPassword.sendKeys(password);

	}

	public void setConfirmPassword(String confirmPassword) {

		clearFieldData(inputFieldConfirmPassword);
		inputFieldConfirmPassword.sendKeys(confirmPassword);

	}

	public void setPhoneNumber(String phone) {

		clearPhoneFieldData(inputFieldPhoneNumber);
		inputFieldPhoneNumber.sendKeys(phone);

	}

	public String getPasswordVisibilityStatus() {

		return inputFieldPassword.getAttribute("type");

	}

	public String getConfirmPasswordVisibilityStatus() {

		return inputFieldConfirmPassword.getAttribute("type");

	}

	public boolean isFirstNameFieldVisible() {

		try {
			inputFieldFirstName.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isLastNameFieldVisible() {

		try {
			inputFieldLastName.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isEmailFieldVisible() {

		try {
			inputFieldEmail.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isPasswordFieldVisible() {

		try {
			inputFieldPassword.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isConfirmPasswordFieldVisible() {

		try {
			inputFieldConfirmPassword.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isPhoneNumberFieldVisible() {

		try {
			inputFieldPhoneNumber.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isRegisterButtonVisible() {

		try {
			buttonRegister.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isLoginLinkVisible() {

		try {
			linkLogin.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isTogglePasswordButtonVisible() {

		try {
			buttonTogglePassword.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isToggleConfirmPasswordButtonVisible() {

		try {
			buttonToggleConfirmPassword.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isTermsConditionsCheckboxVisible() {

		try {
			checkboxTermsConditions.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isTermsConditionsLinkVisible() {

		try {
			linkTermsConditions.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isGoogleButtonVisible() {

		try {
			buttonLoginWithGoogle.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public boolean isFacebookButtonVisible() {

		try {
			buttonLoginWithFacebook.isDisplayed();
			return true;
		} catch (NoSuchElementException e) {
			e.printStackTrace();
			return false;
		}

	}

	public void setGoogleEmail(String email) {

		inputFieldGoogleEmail.sendKeys(email);

	}

	public void clickNextGoogleEmail() {

		buttonNextGoogleEmail.click();

	}

	public void setGooglePassword(String password) {

		inputFieldGooglePassword.sendKeys(password);

	}

	public void clickNextGooglePassword() {

		buttonNextGooglePassword.click();

	}

	public void setFacebookEmail(String email) {

		inputFieldFacebookEmail.sendKeys(email);

	}

	public void setFacebookPassword(String password) {

		inputFieldFacebookPassword.sendKeys(password);

	}

	public void clickLoginFacebook() {

		buttonFacebookLogin.click();

	}

	public String getIconTogglePasswordState() {

		return iconTogglePassword.getAttribute("data-testid");

	}

	public String getIconToggleConfirmPasswordState() {

		return iconToggleConfirmPassword.getAttribute("data-testid");

	}

	public String getPhoneNumber() {

		return inputFieldPhoneNumber.getAttribute("value");

	}

	public boolean isRegisterButtonEnabled() {

		return buttonRegister.isEnabled();

	}

}