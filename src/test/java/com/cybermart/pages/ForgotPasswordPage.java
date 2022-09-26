package com.cybermart.pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cybermart.tests.BaseClass;

public class ForgotPasswordPage extends BaseClass {

	public ForgotPasswordPage() {

		elementsInitializer();

	}

	@FindBy(name = "Email")
	WebElement txtEmail;

	@FindBy(xpath = "//*[@id=\"Forgot_ForgotPage__H9Z3Q\"]/form/div[2]/button")
	WebElement btnSendEmail;

	@FindBy(xpath = "//*[@id=\"Forgot_forgot_box__drm1e\"]/form/div[2]/a")
	WebElement linkLogin;

	@FindBy(xpath = "//*[@id=\"Forgot_ForgotPage__H9Z3Q\"]/form/div[1]/p")
	WebElement errorEmail;

	@FindBy(xpath = "//*[@id=\"Forgot_forgot_box__drm1e\"]/form/p")
	WebElement errorEmailNotRegistered;

	public void clickEmail() {

		txtEmail.click();

	}

	public void clickSendEmail() {

		btnSendEmail.click();

	}

	public void clickLoginLink() {

		linkLogin.click();

	}

	public void setEmail(String email) {

		clearFieldData(txtEmail);
		txtEmail.sendKeys(email);

	}

	public String getEmailPlaceholder() {

		return txtEmail.getAttribute("placeholder");

	}

	public String getEmailError() {

		return errorEmail.getAttribute("innerHTML");

	}

	public String getUnregisteredEmailErrorMessage() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOf(errorEmailNotRegistered));
		return errorEmailNotRegistered.getAttribute("innerHTML");

	}

	public void clearFieldData(WebElement element) {

		element.sendKeys(Keys.SHIFT, Keys.ARROW_UP);
		element.sendKeys(Keys.DELETE);

	}

}