package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.WebDriver;

/**
 * The thank-you page after an order. Owner: Rokaia.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CheckoutCompletePage extends BasePage {

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutCompletePage.isLoaded");
    }

    public String getHeaderText() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutCompletePage.getHeaderText");
    }

    public String getMessageText() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutCompletePage.getMessageText");
    }

    public boolean isConfirmationImageDisplayed() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutCompletePage.isConfirmationImageDisplayed");
    }

    public void clickBackHome() {
        throw new UnsupportedOperationException("TODO (Rokaia): implement CheckoutCompletePage.clickBackHome");
    }

}
