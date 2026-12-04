package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import java.util.List;
import org.openqa.selenium.WebDriver;

/**
 * The cart page. Owner: Esraa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.isLoaded");
    }

    public List<String> getItemNames() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.getItemNames");
    }

    public List<Double> getItemPrices() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.getItemPrices");
    }

    public List<Integer> getItemQuantities() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.getItemQuantities");
    }

    public int getItemCount() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.getItemCount");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.isEmpty");
    }

    public boolean isItemInCart(String productName) {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.isItemInCart");
    }

    public void removeItem(String productName) {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.removeItem");
    }

    public void clickCheckout() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.clickCheckout");
    }

    public void clickContinueShopping() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CartPage.clickContinueShopping");
    }

}
