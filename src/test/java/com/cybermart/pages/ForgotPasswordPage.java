package com.cybermart.pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cybermart.tests.BaseClass;

public class ForgotPasswordPage extends BaseClass {

	public ForgotPasswordPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//input[@id='forgotForm-Email']")
	WebElement inputFieldEmail;

	@FindBy(xpath = "//button[@id='forgotForm-BtnSubmit']")
	WebElement buttonSubmit;

	@FindBy(xpath = "//a[@id='forgotForm-LoginLink']")
	WebElement linkLogin;

	@FindBy(xpath = "//p[@id='forgotForm-Email-helper-text']")
	WebElement errorEmail;

	@FindBy(xpath = "//div[@id='forgotForm-ServerError']")
	WebElement errorEmailNotRegistered;

	public void clickEmail() {

		inputFieldEmail.click();

	}

	public void clickSubmitButton() {

		buttonSubmit.click();

	}

	public void clickLoginLink() {

		linkLogin.click();

	}

	public void setEmail(String email) {

		clearFieldData(inputFieldEmail);
		inputFieldEmail.sendKeys(email);

	}

	public String getEmailPlaceholder() {

		return inputFieldEmail.getAttribute("placeholder");

	}

	public String getEmailError() {

		return errorEmail.getAttribute("innerHTML");

	}

	public String getUnregisteredEmailErrorMessage() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(errorEmailNotRegistered));
		return errorEmailNotRegistered.getAttribute("innerHTML");

	}

}