package com.cybermart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.cybermart.pages.CheckoutPage;
import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.HomePage;
import com.cybermart.pages.LoginPage;
import com.cybermart.pages.ShoppingCartPage;
import com.cybermart.pages.ThankYouPage;

public class CheckoutTest extends BaseClass {

	ShoppingCartPage shoppingCartPage;
	HeaderPage headerPage;
	HomePage homePage;
	CheckoutPage checkoutPage;
	LoginPage loginPage;
	ThankYouPage thankYouPage;

	@Test(priority = 1, enabled = true)
	public void verifyCheckoutFromShoppingCart() {

		shoppingCartPage = new ShoppingCartPage();
		headerPage = new HeaderPage();
		homePage = new HomePage();
		checkoutPage = new CheckoutPage();
		loginPage = new LoginPage();
		thankYouPage = new ThankYouPage();

		homePage.clickAddToShoppingCartButton();
		shoppingCartPage.clickBtnCheckoutFromCartPopup();
		checkoutPage.clickLoginButton();

		loginPage.setEmail("rizwan@convextech.com");
		loginPage.setPassword("Rizwan123");
		loginPage.clickLoginButton();

		headerPage.clickShoppingCartButton();
		shoppingCartPage.clickCheckoutButton();

		checkoutPage.selectCashOnDeliveryPaymentMethod();
		checkoutPage.clickPlaceOrderButton();

		String orderStatus = thankYouPage.checkOrderStatus();
		Assert.assertEquals(orderStatus, "Your order has been confirmed and will be shipped soon");

	}

}
