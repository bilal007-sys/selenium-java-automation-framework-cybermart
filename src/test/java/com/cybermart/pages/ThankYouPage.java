package com.cybermart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.cybermart.tests.BaseClass;

public class ThankYouPage extends BaseClass {

	public ThankYouPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//*[@id=\"content\"]/div[2]/div/div/div/div/div/li[1]/h6")
	WebElement lblOrderConfirmed;

	public String checkOrderStatus() {

		return lblOrderConfirmed.getText();
	}

}
