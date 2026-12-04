package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import java.util.List;
import org.openqa.selenium.WebDriver;

/**
 * Checkout step two (overview). Owner: Esraa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CheckoutOverviewPage extends BasePage {

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.isLoaded");
    }

    public List<String> getItemNames() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.getItemNames");
    }

    public List<Double> getItemPrices() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.getItemPrices");
    }

    public double getSubtotal() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.getSubtotal");
    }

    public double getTax() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.getTax");
    }

    public double getTotal() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.getTotal");
    }

    public void clickFinish() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.clickFinish");
    }

    public void clickCancel() {
        throw new UnsupportedOperationException("TODO (Esraa): implement CheckoutOverviewPage.clickCancel");
    }

}
