package com.cybermart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.cybermart.tests.BaseClass;

public class WishlistPage extends BaseClass {

	public WishlistPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//*[@id=\"topbar_main\"]/div/div[1]/div[2]/div[2]/span/img")
	WebElement cyberMartLogo;

	@FindBy(xpath = "//*[@id=\"content\"]/div[2]/div/div[2]/div/div/div/div[1]/div")
	WebElement removeProductFromWishlist;

	public void clickCyberMartLogo() {
		cyberMartLogo.click();
	}

	public void clickRemoveProductFromWishlist() {
		removeProductFromWishlist.click();
	}

}
