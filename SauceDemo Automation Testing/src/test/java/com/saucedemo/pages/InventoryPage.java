package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import com.saucedemo.core.SortOption;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class InventoryPage extends BasePage {

    private final By inventoryList = By.cssSelector("[data-test='inventory-list']"); // VERIFY in DevTools
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']"); // VERIFY in DevTools
    private final By itemNames = By.cssSelector("[data-test='inventory-item-name']"); // VERIFY in DevTools
    private final By itemPrices = By.cssSelector("[data-test='inventory-item-price']"); // VERIFY in DevTools
    private final By itemDescriptions = By.cssSelector("[data-test='inventory-item-desc']"); // VERIFY in DevTools
    private final By itemImages = By.cssSelector(".inventory_item_img img"); // VERIFY in DevTools

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // ---- locator builders for ONE product (the product name is the key) ----

    private String itemXpath(String productName) {
        // VERIFY in DevTools
        return "//div[@data-test='inventory-item-name' and text()='" + productName
                + "']/ancestor::div[@class='inventory_item']";
    }

    private By addButtonOf(String productName) {
        return By.xpath(itemXpath(productName) + "//button[starts-with(@data-test,'add-to-cart')]"); // VERIFY
    }

    private By removeButtonOf(String productName) {
        return By.xpath(itemXpath(productName) + "//button[starts-with(@data-test,'remove')]"); // VERIFY
    }

    private By cartButtonOf(String productName) {
        return By.xpath(itemXpath(productName) + "//button"); // VERIFY
    }

    private By nameLinkOf(String productName) {
        return By.xpath("//div[@data-test='inventory-item-name' and text()='" + productName + "']"); // VERIFY
    }

    private By imageLinkOf(String productName) {
        return By.xpath(itemXpath(productName) + "//img"); // VERIFY
    }

    // ---- state ----

    public boolean isLoaded() {
        return isDisplayed(inventoryList);
    }

    public boolean isSortControlDisplayed() {
        return isDisplayed(sortDropdown);
    }

    public boolean isRemoveButtonDisplayed(String productName) {
        return isDisplayed(removeButtonOf(productName));
    }

    // ---- cart actions ----

    public void addToCart(String productName) {
        click(addButtonOf(productName));
    }

    public void removeFromCart(String productName) {
        click(removeButtonOf(productName));
    }

    // ---- reading products (screen order) ----

    public List<String> getProductNames() {
        return getTexts(itemNames);
    }

    public List<Double> getProductPrices() {
        return getTexts(itemPrices).stream()
                .map(text -> Double.parseDouble(text.replace("$", "").trim()))
                .toList();
    }

    /** Prices exactly as shown on screen, for example "$29.99". */
    public List<String> getProductPriceTexts() {
        return getTexts(itemPrices);
    }

    public List<String> getProductDescriptions() {
        return getTexts(itemDescriptions);
    }

    public List<String> getProductImageSources() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemImages));
        return driver.findElements(itemImages).stream()
                .map(image -> image.getAttribute("src").trim())
                .toList();
    }

    public int getProductCount() {
        return getProductNames().size();
    }

    public double getPriceOf(String productName) {
        int index = getProductNames().indexOf(productName);
        if (index < 0) {
            throw new IllegalArgumentException("Product not found on the products page: " + productName);
        }
        return getProductPrices().get(index);
    }

    /** Text on the product's button: "Add to cart" or "Remove". */
    public String getButtonLabelOf(String productName) {
        return getText(cartButtonOf(productName));
    }

    // ---- sorting ----

    public void selectSortOption(SortOption option) {
        new Select(wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)))
                .selectByVisibleText(option.getLabel());
    }

    public String getSelectedSortOption() {
        return new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)))
                .getFirstSelectedOption().getText().trim();
    }

    // ---- navigation ----

    public void openProductDetails(String productName) {
        click(nameLinkOf(productName));
    }

    public void openProductDetailsByImage(String productName) {
        click(imageLinkOf(productName));
    }
}