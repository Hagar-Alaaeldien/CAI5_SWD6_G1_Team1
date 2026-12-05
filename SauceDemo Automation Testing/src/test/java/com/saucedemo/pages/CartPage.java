package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * The cart page. Owner: Esraa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class CartPage extends BasePage {
    private final By cartList = By.className("cart_list");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By itemQuantities = By.className("cart_quantity");
    private final By itemPrices = By.className("inventory_item_price");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    private void waitForCartList(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cartList));
    }
    private List<String> readTexts(By locator){
        waitForCartList();
        return driver.findElements(locator).stream().map(e -> e.getText().trim()).toList();
    }
    private static double toPrice(String text){
        return Double.parseDouble(text.replace("$","").trim());
    }
    private By removeButtonFor(String productName){
        return By.xpath("//div[@class='cart_item'][.//div[@class='inventory_item_name' and normalize-space()='" + productName + "']]//button");
    }
    public boolean isLoaded() {
        return hasPageTitle("Your Cart");
    }

    public List<String> getItemNames() {
        return readTexts(itemNames);
    }

    public List<Double> getItemPrices() {
        return readTexts(itemPrices).stream().map(CartPage::toPrice).toList();
    }

    public List<Integer> getItemQuantities() {
        return readTexts(itemQuantities).stream().map(Integer::parseInt).toList();
    }

    public int getItemCount() {
        waitForCartList();
        return  driver.findElements(cartItems).size();
    }

    public boolean isEmpty() {

        return getItemCount() == 0;
    }

    public boolean isItemInCart(String productName) {
        return getItemNames().contains(productName);
    }

    public void removeItem(String productName) {
        click(removeButtonFor(productName));
    }

    public void clickCheckout() {
        click(checkoutButton);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

}
