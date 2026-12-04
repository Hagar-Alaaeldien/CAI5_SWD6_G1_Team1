package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.WebDriver;

/**
 * Checkout step one (your information). Owner: Rokaia.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CheckoutInformationPage extends BasePage {

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.isLoaded");
    }

    public void fillInformation(String first, String last, String postalCode) {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.fillInformation");
    }

    public void enterFirstName(String firstName) {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.enterFirstName");
    }

    public void enterLastName(String lastName) {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.enterLastName");
    }

    public void enterPostalCode(String postalCode) {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.enterPostalCode");
    }

    public void clickContinue() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.clickContinue");
    }

    public void clickCancel() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.clickCancel");
    }

    public String getErrorMessage() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.getErrorMessage");
    }

    public boolean isErrorDisplayed() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.isErrorDisplayed");
    }

    public void dismissError() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.dismissError");
    }

    public boolean areAllFieldsDisplayed() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutInformationPage.areAllFieldsDisplayed");
    }

}
