package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

/**
 * Checkout step two (overview). Owner: Esraa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CheckoutOverviewPage extends BasePage {
    private final By cartList = By.className("cart_list");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemPrices = By.className("inventory_item_price");
    private final By subtotalLabel = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");
    private final By totalLabel = By.className("summary_total_label");
    private final By pageTitle = By.className("title");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }
    private void waitForCartList(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartList));
    }
    private List<String> readTexts (By locator){
        waitForCartList();
        return driver.findElements(locator).stream().map(e ->e.getText().trim()).toList();
    }
    private static double toPrice(String text){
        return Double.parseDouble(text.replace("$", "").trim());
    }
    private double readAmount(By label){
        String text = getText(label);
        return Double.parseDouble(text.substring(text.indexOf('$') + 1).trim());
    }
    public boolean isLoaded() {
        try {
            return wait.until(ExpectedConditions.textToBe(pageTitle, "Checkout: Overview"));
        } catch (TimeoutException e) {
            return false;
        }
    }
    public List<String> getItemNames() {
        return readTexts(itemNames);
    }

    public List<Double> getItemPrices() {
        return readTexts(itemPrices).stream().map(CheckoutOverviewPage::toPrice).toList();
    }

    public double getSubtotal() {
        return readAmount(subtotalLabel);
    }

    public double getTax() {
        return readAmount(taxLabel);
    }

    public double getTotal() {
        return readAmount(totalLabel);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public void clickCancel() {
        click(cancelButton);
    }

}
