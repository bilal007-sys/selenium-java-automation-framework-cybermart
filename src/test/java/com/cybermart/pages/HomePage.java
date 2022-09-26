package com.cybermart.pages;

import java.util.List;

import org.apache.hc.client5.http.classic.HttpClient;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.core5.http.HttpResponse;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import com.cybermart.tests.BaseClass;

public class HomePage extends BaseClass {

	public HomePage() {

		elementsInitializer();

	}

	@FindBys(@FindBy(tagName = "img"))
	List<WebElement> imagesList;

	@FindBys(@FindBy(tagName = "a"))
	List<WebElement> linksList;

	@FindBy(linkText = "Privacy Policy")
	WebElement linkPrivacyPolicy;

	@FindBy(linkText = "Return Policy")
	WebElement linkReturnPolicy;

	@FindBy(linkText = "Non Return Policy")
	WebElement linkNonReturnPolicy;

	@FindBy(linkText = "Terms and Conditions")
	WebElement linkTermsAndConditions;

	@FindBy(linkText = "Contact us")
	WebElement linkContactUs;

	@FindBy(linkText = "Track order")
	WebElement linkTrackOrder;

	@FindBy(linkText = "FAQ")
	WebElement linkFAQ;

	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div/div[2]/div/div/div[1]/div/div[1]/div[1]/h3")
	WebElement lblTodayDeals;

	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div/div[3]/div[1]/div[1]/div/h2")
	WebElement lblTopSellingProducts;

	@FindBy(xpath = "/html/body/div/div[1]/div[2]/div/div[3]/div[2]/div/div/div[1]/div/h3")
	WebElement lblFeaturedOffers;

	@FindBys(@FindBy(xpath = "//*[@id=\"deals_items\"]/div/div/div/div"))
	List<WebElement> carouselTodayDeals;

	@FindBy(xpath = "//*[@id=\"deals_items\"]/div/button[2]")
	WebElement btnNextTodayDeals;

	@FindBy(xpath = "//*[@id=\"deals_items\"]/div/button[1]")
	WebElement btnPreviousTodayDeals;

	@FindBys(@FindBy(xpath = "//*[@id=\"top_selling\"]/div/div/div/div"))
	List<WebElement> carouselTopSellingProducts;

	@FindBy(xpath = "//*[@id=\"top_selling\"]/div/button[2]")
	WebElement btnNextTopSellingProducts;

	@FindBy(xpath = "//*[@id=\"top_selling\"]/div/button[1]")
	WebElement btnPreviousTopSellingProducts;

	@FindBys(@FindBy(xpath = "//*[@id=\"feature-offers\"]/div/div/div[2]/div/div/div/div/div/div/div"))
	List<WebElement> carouselFeaturedOffers;

	@FindBy(xpath = "//*[@id=\"feature-offers\"]/div/div/div[2]/div/div/div/div/button[2]")
	WebElement btnNextFeaturedOffers;

	@FindBy(xpath = "//*[@id=\"feature-offers\"]/div/div/div[2]/div/div/div/div/button[1]")
	WebElement btnPreviousFeaturedOffers;

	@FindBy(xpath = "//*[@id=\"deals_items\"]/div/div/div/div[1]/div/div/div/div[6]/div/div[1]/div/button")
	WebElement btnAddToWishlist;

	@FindBy(xpath = "//*[@id=\"deals_items\"]/div/div/div/div[1]/div/div/div/div[6]/div/div[1]/div/div/span/img")
	WebElement btnHeart;

	@FindBy(xpath = "//*[@id=\"deals_items\"]/div/div/div/div[1]/div/div/div/div[6]/div/div[2]")
	WebElement btnAddToShoppingCart;

	public void clickLinkPrivacyPolicy() {

		jsElementClicker(linkPrivacyPolicy);

	}

	public void clickLinkReturnPolicy() {

		jsElementClicker(linkReturnPolicy);

	}

	public void clickLinkNonReturnPolicy() {

		jsElementClicker(linkNonReturnPolicy);

	}

	public void clickLinkTermsAndConditions() {

		jsElementClicker(linkTermsAndConditions);

	}

	public void clickLinkContactUs() {

		jsElementClicker(linkContactUs);

	}

	public void clickLinkTrackOrder() {

		jsElementClicker(linkTrackOrder);

	}

	public void clickLinkFAQ() {

		jsElementClicker(linkFAQ);

	}

	public void clickNextButtonOfTodayDeals() {

		jsElementClicker(btnNextTodayDeals);

	}

	public void clickPreviousButtonOfTodayDeals() {

		jsElementClicker(btnPreviousTodayDeals);

	}

	public void clickNextButtonOfTopSellingProducts() {

		jsElementClicker(btnNextTopSellingProducts);

	}

	public void clickPreviousButtonOfTopSellingProducts() {

		jsElementClicker(btnPreviousTopSellingProducts);

	}

	public void clickNextButtonOfFeaturedOffers() {

		jsElementClicker(btnNextFeaturedOffers);

	}

	public void clickPreviousButtonOfFeaturedOffers() {

		jsElementClicker(btnPreviousFeaturedOffers);

	}

	public void clickAddToWishlist() {

		jsPageScroller(lblTodayDeals);
		jsElementClicker(btnAddToWishlist);

	}

	public void clickAddToShoppingCartButton() {

		jsPageScroller(lblTodayDeals);
		jsElementClicker(btnAddToShoppingCart);

	}

	public String getAddToWishlistLinkText() {

		String linkText = btnAddToWishlist.getAttribute("innerHTML");
		return linkText;

	}

	public String getHeartState() {

		jsPageScroller(lblTodayDeals);

		String srcText = btnHeart.getAttribute("src");
		return srcText;

	}

	public String getPrivacyPolicyLinkText() {

		String linkText = linkPrivacyPolicy.getAttribute("innerHTML");
		return linkText;

	}

	public String getTodayDealsLabel() {

		String labelText = lblTodayDeals.getText();
		return labelText;

	}

	public String getTopSellingProductsLabel() {

		String labelText = lblTopSellingProducts.getText();
		return labelText;

	}

	public String getFeaturedOffersLabel() {

		String labelText = lblFeaturedOffers.getText();
		return labelText;

	}

	public boolean isTodayDealsAreAvailable() {

		if (carouselTodayDeals.isEmpty()) {

			return true;

		} else {

			return carouselTodayDeals.get(0).isDisplayed();

		}
	}

	public boolean checkTodayDealsCarouselScrolling() {

		int dealIndex = 0;
		String deal1;
		String deal2;

		jsPageScroller(lblTodayDeals);

		int clicks = carouselTodayDeals.size() / 5;

		if (carouselTodayDeals.size() > 0) {
			deal1 = carouselTodayDeals.get(dealIndex).getText();
			for (int i = 0; i < clicks; i++) {
				clickNextButtonOfTodayDeals();
				dealIndex += 5;
				deal2 = carouselTodayDeals.get(dealIndex).getText();
				if (deal1 == deal2) {
					return false;
				} else {
					deal1 = deal2;
				}
			}
		}

		if (btnNextTodayDeals.getAttribute("class").contains("slick-disabled")) {
			return true;
		} else {
			return false;
		}
	}

	public boolean isTopSellingProductsAreAvailable() {

		if (carouselTopSellingProducts.isEmpty()) {

			return true;

		} else {

			return carouselTopSellingProducts.get(0).isDisplayed();

		}
	}

	public boolean checkTopSellingProductCarouselScrolling() {

		int dealIndex = 0;
		String deal1;
		String deal2;

		jsPageScroller(lblTopSellingProducts);

		int clicks = carouselTopSellingProducts.size() / 5;

		if (carouselTopSellingProducts.size() > 0) {
			deal1 = carouselTopSellingProducts.get(dealIndex).getText();
			for (int i = 0; i < clicks; i++) {
				clickNextButtonOfTopSellingProducts();
				dealIndex += 5;
				deal2 = carouselTopSellingProducts.get(dealIndex).getText();
				if (deal1 == deal2) {
					return false;
				}
			}
		}
		if (btnNextTopSellingProducts.getAttribute("class").contains("slick-disabled")) {
			return true;
		} else {
			return false;
		}
	}

	public boolean isFeaturedOffersAreAvailable() {

		if (carouselFeaturedOffers.isEmpty()) {

			return true;

		} else {

			return carouselFeaturedOffers.get(0).isDisplayed();

		}
	}

	public boolean checkFeaturedOffersCarouselScrolling() {

		int dealIndex = 0;
		String deal1;
		String deal2;

		jsPageScroller(lblFeaturedOffers);

		int clicks = carouselFeaturedOffers.size() / 5;

		if (carouselFeaturedOffers.size() > 0) {
			deal1 = carouselFeaturedOffers.get(dealIndex).getText();
			for (int i = 0; i < clicks; i++) {
				clickNextButtonOfFeaturedOffers();
				dealIndex += 5;
				deal2 = carouselFeaturedOffers.get(dealIndex).getText();
				if (deal1 == deal2) {
					return false;
				}
			}
		}
		if (btnNextFeaturedOffers.getAttribute("class").contains("slick-disabled")) {
			return true;
		} else {
			return false;
		}
	}

	public boolean checkBrokenImages() {

		int brokenImagesCount = 0;

		try {

			System.out.println("The page under test has: " + imagesList.size() + " images");

			for (WebElement image : imagesList) {

				if (image != null) {

					String url = image.getAttribute("src");

					if (!url.startsWith("http")) {

						System.out.println("URL does not start with http, skipping it.");
						continue;

					}

					HttpClient client = HttpClientBuilder.create().build();
					HttpGet request = new HttpGet(url);
					HttpResponse response = client.execute(request);

					// System.out.println(response);
					if (response.getCode() != 200) {

						System.out.println(url + "is broken.");
						brokenImagesCount++;

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			e.getCause();
			System.out.println(e.getMessage());
		}
		if (brokenImagesCount == 0) {

			return true;

		} else {

			System.out.println("The count of the broken images is: " + brokenImagesCount);
			return false;

		}

	}

	public boolean checkBrokenLinks() {

		int brokenLinksCount = 0;

		try {

			System.out.println("The page under test has: " + linksList.size() + " links");

			for (WebElement link : linksList) {

				if (link != null) {

					String url = link.getAttribute("href");

					if (!url.startsWith("http")) {
						System.out.println("URL does not start with http, skipping it.");
						continue;
					}

					HttpClient client = HttpClientBuilder.create().build();
					HttpGet request = new HttpGet(url);
					HttpResponse response = client.execute(request);

					if (response.getCode() != 200) {

						System.out.println(url + " is broken.");
						brokenLinksCount++;

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			e.getCause();
			System.out.println(e.getMessage());
		}
		if (brokenLinksCount == 0) {

			return true;

		} else {

			System.out.println("The count of the broken links is: " + brokenLinksCount);
			return false;

		}
	}
}
