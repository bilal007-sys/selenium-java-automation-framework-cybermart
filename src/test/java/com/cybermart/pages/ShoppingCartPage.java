package com.cybermart.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.cybermart.tests.BaseClass;

public class ShoppingCartPage extends BaseClass {

	public ShoppingCartPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div/div/button")
	WebElement btnContinueShopping;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[1]/div/div[1]/div[1]/div")
	WebElement cartPopupFreeDelivery;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[1]/div/div[1]/div[2]/div")
	WebElement cartPopupStandartShipping;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[1]/div/div[1]/div[3]/div")
	WebElement cartPopupExpressShipping;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[2]/div/div[5]/div/button")
	WebElement cartPopupBtnCheckout;

	@FindBy(xpath = "//*[@id=\"example-custom-modal-styling-title\"]/h4")
	WebElement cartPopupTitle;

	@FindBy(xpath = "//*[@id=\"topbar_main\"]/div/div[3]/div/div/button/span")
	WebElement shoppingCartCount;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[1]/div/div[2]/div/div[1]/div")
	WebElement btnRemoveFromShoppingCart;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div/div/h4")
	WebElement lblEmptyCart;

	@FindBy(xpath = "//*[@id=\"Cart_cart_list_main__12RBE\"]/div/div/div[2]/div/div[5]/div/button")
	WebElement btnCheckout;

	public void clickContinueShoppingButton() {

		btnContinueShopping.click();

	}

	public void clickRemoveItemFromCartButton() {

		btnRemoveFromShoppingCart.click();

	}

	public void clickCheckoutButton() {

		btnCheckout.click();

	}

	public void selectFreeDeliveryFromCartPopup() {

		cartPopupFreeDelivery.click();

	}

	public void selectStandardShippingFromCartPopup() {

		cartPopupStandartShipping.click();

	}

	public void selectExpressShippingFromCartPopup() {

		cartPopupExpressShipping.click();

	}

	public void clickBtnCheckoutFromCartPopup() {

		cartPopupBtnCheckout.click();

	}

	public boolean isCartPopupDisplayed() {

		return cartPopupTitle.isDisplayed();

	}

	public int getItemsCountInShoppingCart() {

		String itemsCount = shoppingCartCount.getAttribute("innerHTML");
		int count = Integer.parseInt(itemsCount);
		return count;

	}

	public String isShoppingCartEmpty() {
		return lblEmptyCart.getText();
	}

}
