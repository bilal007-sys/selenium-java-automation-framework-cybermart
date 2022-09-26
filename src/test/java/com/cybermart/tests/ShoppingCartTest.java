package com.cybermart.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.HomePage;
import com.cybermart.pages.LoginPage;
import com.cybermart.pages.ShoppingCartPage;

public class ShoppingCartTest extends BaseClass {

	HeaderPage headerPage;
	HomePage homePage;
	LoginPage loginPage;
	ShoppingCartPage shoppingCartPage;

	public static final String shoppingCartPageURL = "https://next.cybermart.com/cart";
	public static final String shoppingCartPageTitle = "CyberMart Shopping Cart";

	@Test(priority = 1, enabled = true)
	public void verifyShoppingCartPageLoaded() throws InterruptedException {

		headerPage = new HeaderPage();
		homePage = new HomePage();
		loginPage = new LoginPage();
		shoppingCartPage = new ShoppingCartPage();

		headerPage.clickShoppingCartButton();

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = true)
	public void verifyShoppingCartPageURL() throws InterruptedException {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(shoppingCartPageURL));

	}

	@Test(priority = 3, enabled = true)
	public void verifyShoppingCartPageTitle() throws InterruptedException {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(shoppingCartPageTitle));

	}

	@Test(priority = 4, enabled = true)
	public void verifyAddToShoppingCart() {

		shoppingCartPage.clickContinueShoppingButton();

		homePage.clickAddToShoppingCartButton();

		boolean isCartPopupDisplayed = shoppingCartPage.isCartPopupDisplayed();
		Assert.assertTrue(isCartPopupDisplayed);

		shoppingCartPage.clickBtnCheckoutFromCartPopup();

	}

	@Test(priority = 5, enabled = true)
	public void verifyItemsCountInShoppingCart() {

		headerPage.clickShoppingCartButton();

		int itemsCount = shoppingCartPage.getItemsCountInShoppingCart();
		Assert.assertFalse(itemsCount == 0);

	}

	@Test(priority = 6, enabled = true)
	public void verifyRemoveItemFromShoppingCart() {

		shoppingCartPage.clickRemoveItemFromCartButton();

		String isCartEmpty = shoppingCartPage.isShoppingCartEmpty();
		Assert.assertEquals(isCartEmpty, "No Items Found in Cart");

	}

}
