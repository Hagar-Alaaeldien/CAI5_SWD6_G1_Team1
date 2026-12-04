package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.WebDriver;

/**
 * The single product page. Owner: Alaa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.isLoaded");
    }

    public String getName() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.getName");
    }

    public String getDescription() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.getDescription");
    }

    public String getImageSource() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.getImageSource");
    }

    public double getPrice() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.getPrice");
    }

    public void addToCart() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.addToCart");
    }

    public void removeFromCart() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.removeFromCart");
    }

    public boolean isRemoveButtonDisplayed() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.isRemoveButtonDisplayed");
    }

    public void clickBackToProducts() {
        throw new UnsupportedOperationException("TODO (Alaa): implement ProductDetailsPage.clickBackToProducts");
    }

}
