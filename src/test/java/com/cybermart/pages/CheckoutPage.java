package com.cybermart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.cybermart.tests.BaseClass;

public class CheckoutPage extends BaseClass {

	public CheckoutPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//*[@id=\"checkout-main\"]/div/div/form/div/div[1]/div[3]/div/div[2]/button")
	WebElement btnLogin;

	@FindBy(xpath = "//*[@id=\"checkout-main\"]/div/div/form/div/div[2]/div[2]/div[1]/div/label/input")
	WebElement radioCashOnDelivery;

	@FindBy(xpath = "//*[@id=\"checkout-main\"]/div/div/form/div/div[2]/div[2]/div[2]/div/label/input")
	WebElement radioEasyPaisa;

	@FindBy(xpath = "//*[@id=\"checkout-main\"]/div/div/form/div/div[2]/div[2]/div[4]/button")
	WebElement btnPlaceOrder;

	public void clickLoginButton() {

		btnLogin.click();

	}

	public void selectCashOnDeliveryPaymentMethod() {

		radioCashOnDelivery.click();

	}

	public void selectEasyPaisaPaymentMethod() {

		radioEasyPaisa.click();

	}

	public void clickPlaceOrderButton() {

		btnPlaceOrder.click();

	}

}
