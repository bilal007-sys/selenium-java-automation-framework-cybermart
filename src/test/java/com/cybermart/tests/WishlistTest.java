package com.cybermart.tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.HomePage;
import com.cybermart.pages.LoginPage;
import com.cybermart.pages.WishlistPage;

public class WishlistTest extends BaseClass {

	HeaderPage headerPage;
	HomePage homePage;
	LoginPage loginPage;
	WishlistPage wishlistPage;

	public static final String wishlistPageURL = "https://next.cybermart.com/wishlist";
	public static final String wishlistPageTitle = "CyberMart Wishlist";

	@Test(priority = 1, enabled = true)
	public void verifyWishlistPageLoaded() throws InterruptedException {

		headerPage = new HeaderPage();
		homePage = new HomePage();
		loginPage = new LoginPage();
		wishlistPage = new WishlistPage();

		headerPage.clickWishlistButton();

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = true)
	public void verifyWishlistPageURL() throws InterruptedException {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(wishlistPageURL));

	}

	@Test(priority = 3, enabled = true)
	public void verifyWishlistPageTitle() throws InterruptedException {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(wishlistPageTitle));

	}

	@Test(priority = 4, enabled = true)
	public void verifyAddToWishlist() {

		wishlistPage.clickCyberMartLogo();
		homePage.clickAddToWishlist();
		loginPage.setEmail("rizwan1@convextech.com");
		loginPage.setPassword("Rizwan@123");
		loginPage.clickLoginButton();
		homePage.clickAddToWishlist();
		String linkText = homePage.getAddToWishlistLinkText();
		Assert.assertEquals(linkText, "Remove");

	}

	@Test(priority = 5, enabled = true)
	public void verifyHeartState() {

		String heartState = homePage.getHeartState();
		Assert.assertTrue(heartState.contains("heart-filled"));

	}

	@Test(priority = 6, enabled = true)
	public void verifyWishlistCount() {

		int wishlistCount = headerPage.getWishlistCount();
		Assert.assertFalse(wishlistCount == 0);

	}

	@Test(priority = 7, enabled = true)
	public void verifyRemoveFromWishlist() {

		homePage.clickAddToWishlist();
		String linkText = homePage.getAddToWishlistLinkText();
		Assert.assertEquals(linkText, "Add to Wishlist");

	}

}
