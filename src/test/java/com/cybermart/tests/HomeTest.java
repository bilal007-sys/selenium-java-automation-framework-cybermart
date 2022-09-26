package com.cybermart.tests;

import java.time.Duration;
import java.util.ArrayList;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.cybermart.pages.HeaderPage;
import com.cybermart.pages.HomePage;
import com.cybermart.pages.LoginPage;

public class HomeTest extends BaseClass {

	HeaderPage headerPage;
	HomePage homePage;
	LoginPage loginPage;
	SoftAssert softAssert;

	public static final String homePageURL = "https://next.cybermart.com/";
	public static final String homePageTitle = "CyberMart Home";
	public static final String linkPrivacyPolicy = "https://next.cybermart.com/privacy-policy";
	public static final String linkReturnPolicy = "https://next.cybermart.com/return-policy";
	public static final String linkNonReturnPolicy = "https://next.cybermart.com/non-return-policy";
	public static final String linkTermsAndConditions = "https://next.cybermart.com/terms-and-conditions";
	public static final String linkContactUs = "https://next.cybermart.com/contact-us";
	public static final String linkTrackOrder = "https://next.cybermart.com/orders";
	public static final String linkFAQ = "https://next.cybermart.com/faq";
	public static final String linkSearch = "https://next.cybermart.com/search";

	@Test(priority = 1, enabled = true)
	public void verifyHomePageLoaded() throws InterruptedException {

		headerPage = new HeaderPage();
		homePage = new HomePage();
		loginPage = new LoginPage();
		softAssert = new SoftAssert();

		Thread.sleep(3000);

		Assert.assertTrue(jsPageLoadingStatus());

	}

	@Test(priority = 2, enabled = false)
	public void verifyHomePageURL() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(homePageURL));

	}

	@Test(priority = 3, enabled = false)
	public void verifyHomePageTitle() {

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.titleIs(homePageTitle));

	}

	@Test(priority = 4, enabled = false)
	public void verifyBrokenImages() throws InterruptedException {

		Thread.sleep(3000);

		boolean isImageBroken = homePage.checkBrokenImages();
		Assert.assertTrue(isImageBroken, "Broken Images found!");

	}

	@Test(priority = 5, enabled = false)
	public void verifyBrokenLinks() throws InterruptedException {

		Thread.sleep(3000);

		boolean isLinkBroken = homePage.checkBrokenLinks();
		Assert.assertTrue(isLinkBroken, "Broken Links found!");

	}

	@Test(priority = 6, enabled = false)
	public void verifyPrivacyPolicyLink() {

		homePage.clickLinkPrivacyPolicy();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkPrivacyPolicy));

	}

	@Test(priority = 7, enabled = false)
	public void verifyPrivacyPolicyPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 8, enabled = false)
	public void verifyReturnPolicyLink() {

		homePage.clickLinkReturnPolicy();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkReturnPolicy));

	}

	@Test(priority = 9, enabled = false)
	public void verifyReturnPolicyPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 10, enabled = false)
	public void verifyNonReturnPolicyLink() {

		homePage.clickLinkNonReturnPolicy();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkNonReturnPolicy));

	}

	@Test(priority = 11, enabled = false)
	public void verifyNonReturnPolicyPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 12, enabled = false)
	public void verifyTermsAndConditionsLink() {

		homePage.clickLinkTermsAndConditions();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkTermsAndConditions));

	}

	@Test(priority = 13, enabled = false)
	public void verifyTermsAndConditionsPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 14, enabled = false)
	public void verifyContactUsLink() {

		homePage.clickLinkContactUs();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkContactUs));

	}

	@Test(priority = 15, enabled = false)
	public void verifyContactUsPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 16, enabled = false)
	public void verifyTrackOrderLink() {

		boolean result = headerPage.isLoggedIn();
		if (result) {

			homePage.clickLinkTrackOrder();

			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));

			myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkTrackOrder));

		} else {

			Assert.assertFalse(result,
					"User is not logged in, Order Tracking link is only available when user is logged in.");

		}
	}

	@Test(priority = 17, enabled = false)
	public void verifyTrackOrderPageLoaded() {

		String currentURL = driver.getCurrentUrl();
		if (currentURL.equals(linkTrackOrder)) {

			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

			Assert.assertTrue(jsPageLoadingStatus());

			driver.close();
			driver.switchTo().window(tabs.get(0));

		} else {

			System.out.println("User is not logged in, Order Tracking link is only available when user is logged in.");

		}
	}

	@Test(priority = 18, enabled = false)
	public void verifyFAQLink() {

		homePage.clickLinkFAQ();

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));

		myWait(Duration.ofSeconds(5)).until(ExpectedConditions.urlToBe(linkFAQ));

	}

	@Test(priority = 19, enabled = false)
	public void verifyFAQPageLoaded() {

		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());

		Assert.assertTrue(jsPageLoadingStatus());

		driver.close();
		driver.switchTo().window(tabs.get(0));
	}

	@Test(priority = 20, enabled = false)
	public void verifyLanguageChangedToFrench() {

		headerPage.clickChangeLanguage();
		headerPage.selectLanguageFrench();

		String selectedLanguage = headerPage.getSelectedLanguage();
		Assert.assertEquals(selectedLanguage, "French");

	}

	@Test(priority = 21, enabled = false)
	public void verifyShipToFrenchLabel() throws InterruptedException {

		String shipToText = headerPage.getShipToText();
		Assert.assertEquals(shipToText, "Envoyez à");

	}

	@Test(priority = 22, enabled = false)
	public void verifyFrenchLabelSelectCategoryDD() throws InterruptedException {

		String categoryDDLabel = headerPage.getFrenchCategoryDDText();
		Assert.assertEquals(categoryDDLabel, "toutes catégories");

	}

	@Test(priority = 23, enabled = false)
	public void verifyFrenchSearchBarPlaceholder() throws InterruptedException {

		String searchBarPlaceholder = headerPage.getSearchBarPlaceholder();
		Assert.assertEquals(searchBarPlaceholder, "Rechercher un produit...");

	}

	@Test(priority = 24, enabled = false)
	public void verifyFrenchLabelTodayDeals() throws InterruptedException {

		String labelTodayDeals = homePage.getTodayDealsLabel();
		Assert.assertEquals(labelTodayDeals, "Offres d'aujourd'hui");

	}

	@Test(priority = 25, enabled = false)
	public void verifyFrenchLabelTopSellingProducts() throws InterruptedException {

		String labelTopSelling = homePage.getTopSellingProductsLabel();
		Assert.assertEquals(labelTopSelling, "Produits les plus vendus");

	}

	@Test(priority = 26, enabled = false)
	public void verifyFrenchLabelFeaturedOffers() throws InterruptedException {

		String labelFeaturedOffers = homePage.getFeaturedOffersLabel();
		Assert.assertEquals(labelFeaturedOffers, "Offres en vedette");

	}

	@Test(priority = 27, enabled = false)
	public void verifySearchFunctionality() throws InterruptedException {

		headerPage.selectCategorySearchDD();
		headerPage.setSearchKeyword("Shirt");
		headerPage.clickSearch();

		Thread.sleep(2000);

		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, linkSearch);

	}

	@Test(priority = 28, enabled = false)
	public void verifySearchPageLoaded() {

		Assert.assertTrue(jsPageLoadingStatus());

		driver.navigate().back();

	}

	@Test(priority = 29, enabled = true)
	public void verifyTodayDealsAreAvailable() {

		boolean result = homePage.isTodayDealsAreAvailable();
		Assert.assertTrue(result);

	}

	@Test(priority = 30, enabled = true)
	public void verifyTodayDealsCarouselScrolling() throws InterruptedException {

		Thread.sleep(3000);
		boolean result = homePage.checkTodayDealsCarouselScrolling();
		Assert.assertTrue(result, "Scrolling cannot be performed on carousel due to insufficient deal count");

	}

	@Test(priority = 31, enabled = true)
	public void verifyTopSellingProductsAreAvailable() {

		boolean result = homePage.isTodayDealsAreAvailable();
		Assert.assertTrue(result);

	}

	@Test(priority = 32, enabled = true)
	public void verifyTopSellingProductsCarouselScrolling() throws InterruptedException {

		Thread.sleep(3000);
		boolean result = homePage.checkTopSellingProductCarouselScrolling();
		Assert.assertTrue(result, "Scrolling cannot be performed on carousel due to insufficient deal count");

	}

	@Test(priority = 33, enabled = true)
	public void verifyFeaturedOffersAreAvailable() {

		boolean result = homePage.isFeaturedOffersAreAvailable();
		Assert.assertTrue(result);

	}

	@Test(priority = 34, enabled = true)
	public void verifyFeaturedOffersCarouselScrolling() throws InterruptedException {

		Thread.sleep(3000);
		boolean result = homePage.checkFeaturedOffersCarouselScrolling();
		Assert.assertTrue(result, "Scrolling cannot be performed on carousel due to insufficient deal count");

	}

}
