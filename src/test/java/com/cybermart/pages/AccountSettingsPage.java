package com.cybermart.pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;

import com.cybermart.tests.BaseClass;

public class AccountSettingsPage extends BaseClass {

	public AccountSettingsPage() {

		elementsInitializer();

	}

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[1]/div[3]/div/button")
	WebElement btnEditFirstName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[1]/div[2]/div/button[2]")
	WebElement btnSaveFirstNameChanges;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[1]/div[2]/div/button[1]")
	WebElement btnDiscardFirstNameChanges;

	@FindBy(name = "firstName")
	WebElement txtFirstNameEditMode;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[1]/div[2]/div/p")
	WebElement txtFirstName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[1]/div[1]/div/div/div/p")
	WebElement errorFirstName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[2]/div[3]/div/button")
	WebElement btnEditLastName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[2]/div[2]/div/button[2]")
	WebElement btnSaveLastNameChanges;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[2]/div[2]/div/button[1]")
	WebElement btnDiscardLastNameChanges;

	@FindBy(name = "lastName")
	WebElement txtLastNameEditMode;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[2]/div[2]/div/p")
	WebElement txtLastName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[2]/div[1]/div/div/div/p")
	WebElement errorLastName;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[3]/div[3]/div/button")
	WebElement btnEditEmail;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[3]/div[2]/div/button[2]")
	WebElement btnSaveEmailChanges;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[3]/div[2]/div/button[1]")
	WebElement btnDiscardEmailChanges;

	@FindBy(name = "emailId")
	WebElement txtEmailEditMode;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[3]/div[2]/div/p")
	WebElement txtEmail;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[3]/div[1]/div/div/div/p")
	WebElement errorEmail;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[4]/div[3]/div/button")
	WebElement btnEditNumber;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[4]/div[2]/div/button[2]")
	WebElement btnSaveNumberChanges;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[4]/div[2]/div/button[1]")
	WebElement btnDiscardNumberChanges;

	@FindBy(name = "Phone Number")
	WebElement txtNumberEditMode;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[4]/div[2]/div/p")
	WebElement txtNumber;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[4]/div[1]/p")
	WebElement errorNumber;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[3]/div/button")
	WebElement btnEditPassword;

	@FindBy(id = "Accounts_UpdatePassword__VuQGC")
	WebElement btnUpdatePassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[2]/div/button")
	WebElement btnDiscardPasswordChanges;

	@FindBy(name = "oldPassword")
	WebElement txtCurrentPassword;

	@FindBy(name = "newPassword")
	WebElement txtNewPassword;

	@FindBy(name = "confirmPassword")
	WebElement txtConfirmPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[1]/div/div/div/button")
	WebElement toggleCurrentPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[2]/div/div/div/button")
	WebElement toggleNewPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[3]/div/div/div/button")
	WebElement toggleConfirmPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[1]/div/p")
	WebElement errorCurrentPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[2]/div/p")
	WebElement errorNewPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[3]/div/p")
	WebElement errorConfirmPassword;

	@FindBy(xpath = "//*[@id=\"Accounts_LsForm__dF5n5\"]/div[5]/div[1]/form/div[4]/p")
	WebElement errorInvalidPassword;

	@FindBy(xpath = "//*[@id=\"jz6jnnt1o\"]/div[1]/div[2]")
	WebElement passwordChangedSuccessfully;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div/div[2]/div/div/a")
	WebElement btnAddNewAddress;

	@FindBy(name = "FullName")
	WebElement txtAddressName;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[2]/div/div/div")
	WebElement drpSelectState;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-\"]/div[3]/ul/li"))
	List<WebElement> listOfStates;

	@FindBy(xpath = "//*[@id=\"mui-component-select-City\"]")
	WebElement drpSelectCity;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-City\"]/div[3]/ul/li"))
	List<WebElement> listOfCities;

	@FindBy(name = "Address1")
	WebElement txtAddress1;

	@FindBy(name = "Address2")
	WebElement txtAddress2;

	@FindBy(name = "ZipCode")
	WebElement txtZipCode;

	@FindBy(xpath = "//*[@id=\"mui-component-select-addresstype\"]")
	WebElement drpAddressType;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-addresstype\"]/div[3]/ul/li"))
	List<WebElement> listOfAddressTypes;

	@FindBy(xpath = "//*[@id=\"AddNewAddress_Buttons__q_Wde\"]/button[1]")
	WebElement btnAddAddress;

	@FindBy(xpath = "//*[@id=\"AddNewAddress_Buttons__q_Wde\"]/button[2]")
	WebElement btnCancelToAddAddress;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[1]/div/div/p")
	WebElement errorAddressName;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[2]/div/p")
	WebElement errorSelectState;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[3]/div/p")
	WebElement errorSelectCity;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[4]/div/div[1]/p")
	WebElement errorAddress1;

	@FindBy(xpath = "//*[@id=\"custom-css-outlined-input-helper-text\"]")
	WebElement errorAddress2;

	@FindBy(xpath = "//*[@id=\"custom-css-outlined-input-helper-text\"]")
	WebElement errorZipCode;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[7]/div/p")
	WebElement errorAddressType;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div/div[2]/div/div[2]/div")
	WebElement newAddress;

	@FindBys(@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div/div[2]/div/div"))
	List<WebElement> listOfAddress;

	// Edit elements

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div/div[2]/div/div[2]/div/div/button[1]")
	WebElement btnEditAddress;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div/div[2]/div/div[2]/div/div/button[2]")
	WebElement btnDeleteAddress;

	@FindBy(name = "FullName")
	WebElement txtEditAddressName;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div[2]/form/div/div[2]/div/div/div")
	WebElement drpChangeSelectedState;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-\"]/div[3]/ul/li"))
	List<WebElement> listOfStatesChange;

	@FindBy(xpath = "//*[@id=\"mui-component-select-City\"]")
	WebElement drpChangeSelectedCity;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-City\"]/div[3]/ul/li"))
	List<WebElement> listOfCitiesChange;

	@FindBy(name = "Address1")
	WebElement txtEditAddress1;

	@FindBy(name = "Address2")
	WebElement txtEditAddress2;

	@FindBy(name = "ZipCode")
	WebElement txtEditZipCode;

	@FindBy(xpath = "//*[@id=\"mui-component-select-addresstype\"]")
	WebElement drpChangeAddressType;

	@FindBys(@FindBy(xpath = "//*[@id=\"menu-addresstype\"]/div[3]/ul/li"))
	List<WebElement> listOfAddressTypesChange;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div[2]/form/div/div[8]/button[1]")
	WebElement btnUpdateAddress;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div[2]/form/div/div[8]/button[2]")
	WebElement btnCancelToUpdateAddress;

	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/div[2]/form/div/div[1]/div/div/p")
	WebElement errorEditAddressName;

//	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[2]/div/p")
//	WebElement errorChangeSelectedState;

//	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[3]/div/p")
//	WebElement errorChangeSelectedCity;

	@FindBy(xpath = "//*[@id=\"custom-css-outlined-input-helper-text\"]")
	WebElement errorEditAddress1;

	@FindBy(xpath = "//*[@id=\"custom-css-outlined-input-helper-text\"]")
	WebElement errorEditAddress2;

	@FindBy(xpath = "//*[@id=\"custom-css-outlined-input-helper-text\"]")
	WebElement errorEditZipCode;

//	@FindBy(xpath = "//*[@id=\"AccountLayout_accounts_children_responsive_on_mobile__FRrYU\"]/div/div[2]/form/div/div[7]/div/p")
//	WebElement errorAddressType;

	public void clickUpdateAddressButton() {

		btnUpdateAddress.click();

	}

	public void editAdderss1(String address) {

		clearFieldData(txtEditAddress1);
		txtEditAddress1.sendKeys(address);

	}

	public void editAdderss2(String address) {

		clearFieldData(txtEditAddress2);
		txtEditAddress2.sendKeys(address);

	}

	public void editZipCode(String zipcode) {

		clearFieldData(txtEditZipCode);
		txtEditZipCode.sendKeys(zipcode);

	}

	public boolean changeSelectedState(String myState) {

		drpChangeSelectedState.click();

		if (!listOfStates.isEmpty()) {

			for (WebElement state : listOfStates) {

				String currentState = state.getText();

				if (currentState.equals(myState)) {

					state.click();
					return true;

				}

			}
		}

		return false;

	}

	public boolean changeSelectedCity(String myCity) {

		drpChangeSelectedCity.click();

		if (!listOfCities.isEmpty()) {

			for (WebElement city : listOfCities) {

				String currentCity = city.getText();

				if (currentCity.equals(myCity)) {

					city.click();
					return true;
				}
			}
		}

		drpSelectCity.sendKeys(Keys.ESCAPE);
		return false;

	}

	public boolean changeSelectedAddressType(String myAddressType) {

		drpChangeAddressType.click();

		if (!listOfAddressTypes.isEmpty()) {

			for (WebElement addressType : listOfAddressTypes) {

				String currentAddressType = addressType.getText();

				if (currentAddressType.equals(myAddressType)) {

					addressType.click();
					break;
				}
			}
		}

		return false;

	}

	public void setEditAddressName(String name) {

		clearFieldData(txtEditAddressName);
		txtEditAddressName.sendKeys(name);

	}

	public void clickEditAddress() {

		btnEditAddress.click();

	}

	public void clickDeleteAddress() {

		btnDeleteAddress.click();

	}

	public boolean getListOfAddresses() {

		if (!listOfAddress.isEmpty()) {

			listOfAddress.get(1).isDisplayed();
			listOfAddress.get(1).getText();
			return true;

		}

		return false;

	}

	public boolean isAddressesDeleted() {

		if (listOfAddress.size() == 1) {

			return true;

		} else {

			return false;

		}

	}

	public void clickAddNewAddressButton() {

		btnAddNewAddress.click();

	}

	public void setAddressName(String addressName) {

		clearFieldData(txtAddressName);
		txtAddressName.sendKeys(addressName);

	}

	@Override
	public void clearFieldData(WebElement element) {

		element.sendKeys(Keys.SHIFT, Keys.ARROW_UP);
		element.sendKeys(Keys.DELETE);

	}

	public String getAddressNameError() {

		return errorAddressName.getAttribute("innerHTML");

	}

	public String getSelectStateError() {

		return errorSelectState.getAttribute("innerHTML");

	}

	public String getSelectCityError() {

		return errorSelectCity.getAttribute("innerHTML");

	}

	public String getAddress1Error() {

		return errorAddress1.getAttribute("innerHTML");

	}

	public String getAddress2Error() {

		return errorAddress2.getAttribute("innerHTML");

	}

	public String getZipCodeError() {

		return errorZipCode.getAttribute("innerHTML");

	}

	public String getAddressTpeError() {

		return errorAddressType.getAttribute("innerHTML");

	}

	public void clickAddAddressButton() {

		// jsScroller(btnAddAddress);
		btnAddAddress.click();

	}

	public String getAddressNameFieldText() {

		return txtAddressName.getAttribute("value");

	}

	public String getAddress1FieldText() {

		return txtAddress1.getAttribute("value");

	}

	public String getAddress2FieldText() {

		return txtAddress2.getAttribute("value");

	}

	public String getZipCodeFieldText() {

		return txtZipCode.getAttribute("value");

	}

	public void clickCancelToAddAddressButton() {

		// jsScroller(btnCancelToAddAddress);
		btnCancelToAddAddress.click();

	}

	public boolean selectState(String myState) {

		drpSelectState.click();

		if (!listOfStates.isEmpty()) {

			for (WebElement state : listOfStates) {

				String currentState = state.getText();

				if (currentState.equals(myState)) {

					state.click();
					return true;

				}

			}
		}

		return false;

	}

	public boolean selectCity(String myCity) {

		drpSelectCity.click();

		if (!listOfCities.isEmpty()) {

			for (WebElement city : listOfCities) {

				String currentCity = city.getText();

				if (currentCity.equals(myCity)) {

					city.click();
					return true;
				}
			}
		}

		drpSelectCity.sendKeys(Keys.ESCAPE);
		return false;

	}

	public boolean selectAddressType(String myAddressType) {

		drpAddressType.click();

		if (!listOfAddressTypes.isEmpty()) {

			for (WebElement addressType : listOfAddressTypes) {

				String currentAddressType = addressType.getText();

				if (currentAddressType.equals(myAddressType)) {

					addressType.click();
					break;
				}
			}
		}

		return false;

	}

	public void setAddress1(String address) {

		clearFieldData(txtAddress1);
		txtAddress1.sendKeys(address);

	}

	public void setAddress2(String address) {

		clearFieldData(txtAddress2);
		txtAddress2.sendKeys(address);

	}

	public void setZipCode(String zipcode) {

		clearFieldData(txtZipCode);
		txtZipCode.sendKeys(zipcode);

	}

	public void clickEditFirstNameButton() {

		btnEditFirstName.click();

	}

	public void clickDiscardFirstNameChangesButton() {

		btnDiscardFirstNameChanges.click();

	}

	public void clickSaveFirstNameChangesButton() {

		btnSaveFirstNameChanges.click();

	}

	public String getFirstNameFieldError() {

		return errorFirstName.getAttribute("innerHTML");

	}

	public String getFirstNameFieldText() {

		return txtFirstNameEditMode.getAttribute("value");

	}

	public String getFirstName() {

		return txtFirstName.getAttribute("innerHTML");

	}

	public void setFirstName(String firstName) {

		clearFieldData(txtFirstNameEditMode);
		txtFirstNameEditMode.sendKeys(firstName);

	}

	public void clickEditLastNameButton() {

		btnEditLastName.click();

	}

	public void clickDiscardLastNameChangesButton() {

		btnDiscardLastNameChanges.click();

	}

	public void clickSaveLastNameChangesButton() {

		btnSaveLastNameChanges.click();

	}

	public String getLastNameFieldError() {

		return errorLastName.getAttribute("innerHTML");

	}

	public String getLastNameFieldText() {

		return txtLastNameEditMode.getAttribute("value");

	}

	public String getLastName() {

		return txtLastName.getAttribute("innerHTML");

	}

	public void setLastName(String lastName) {

		clearFieldData(txtLastNameEditMode);
		txtLastNameEditMode.sendKeys(lastName);

	}

	public void clickEditEmailButton() {

		btnEditEmail.click();

	}

	public void clickDiscardEmailChangesButton() {

		btnDiscardEmailChanges.click();

	}

	public void clickSaveEmailChangesButton() {

		btnSaveEmailChanges.click();

	}

	public String getEmailFieldError() {

		return errorEmail.getAttribute("innerHTML");

	}

	public String getEmailFieldText() {

		return txtEmailEditMode.getAttribute("value");

	}

	public String getEmail() {

		return txtEmail.getAttribute("innerHTML");

	}

	public void setEmail(String email) {

		clearFieldData(txtEmailEditMode);
		txtEmailEditMode.sendKeys(email);

	}

	public void clickEditNumberButton() {

		btnEditNumber.click();

	}

	public void clickDiscardNumberChangesButton() {

		btnDiscardNumberChanges.click();

	}

	public void clickSaveNumberChangesButton() {

		btnSaveNumberChanges.click();

	}

	public String getNumberFieldError() {

		return errorNumber.getAttribute("innerHTML");

	}

	public void clearNumber() {

		txtNumberEditMode.sendKeys(Keys.SHIFT, Keys.ARROW_UP);
		txtNumberEditMode.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		txtNumberEditMode.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		txtNumberEditMode.sendKeys(Keys.SHIFT, Keys.ARROW_RIGHT);
		txtNumberEditMode.sendKeys(Keys.DELETE);

	}

	public String getNumberFieldText() {

		return txtNumberEditMode.getAttribute("value");

	}

	public String getNumber() {

		return txtNumber.getAttribute("innerHTML");

	}

	public void setNumber(String number) {

		txtNumberEditMode.sendKeys(number);

	}

	public void clickEditPasswordButton() {

		btnEditPassword.click();

	}

	public void clickUpdatePasswordButton() {

		btnUpdatePassword.click();

	}

	public void clickDiscardPasswordChangesButton() {

		btnDiscardPasswordChanges.click();

	}

	public void setCurrentPassword(String currentPassword) {

		clearFieldData(txtCurrentPassword);
		txtCurrentPassword.sendKeys(currentPassword);

	}

	public void setNewPassword(String newPassword) {

		clearFieldData(txtNewPassword);
		txtNewPassword.sendKeys(newPassword);

	}

	public void setConfirmPassword(String confirmPassword) {

		clearFieldData(txtConfirmPassword);
		txtConfirmPassword.sendKeys(confirmPassword);

	}

	public String getCurrentPasswordErrorMessage() {

		return errorCurrentPassword.getAttribute("innerHTML");

	}

	public String getNewPasswordErrorMessage() {

		return errorNewPassword.getAttribute("innerHTML");

	}

	public String getConfirmPasswordErrorMessage() {

		return errorConfirmPassword.getAttribute("innerHTML");

	}

	public String getInvalidPasswordErrorMessage() {

		return errorInvalidPassword.getAttribute("innerHTML");

	}

	public String getCurrentPasswordToggleState() {

		return txtCurrentPassword.getAttribute("type");

	}

	public String getNewPasswordToggleState() {

		return txtNewPassword.getAttribute("type");

	}

	public String getConfirmPasswordToggleState() {

		return txtConfirmPassword.getAttribute("type");

	}

	public void clickToggleCurrentPasswordButton() {

		toggleCurrentPassword.click();

	}

	public void clickToggleNewPasswordButton() {

		toggleNewPassword.click();

	}

	public void clickToggleConfirmPasswordButton() {

		toggleConfirmPassword.click();

	}

	public String getPasswordChangedMessage() {

		return passwordChangedSuccessfully.getAttribute("innerHTML");

	}

	public boolean isPasswordEditable() {

		return btnEditPassword.isDisplayed();

	}

}
