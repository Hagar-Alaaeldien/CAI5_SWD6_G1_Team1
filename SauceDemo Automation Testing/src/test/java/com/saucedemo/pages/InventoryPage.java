package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import com.saucedemo.core.SortOption;
import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/**
 * The Products page. Owner: Alaa.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class InventoryPage extends BasePage {

    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
    private final By productNames = By.className("inventory_item_name");
    private final By productPrices = By.className("inventory_item_price");
    private final By productDescriptions = By.className("inventory_item_desc");
    private final By productImages = By.cssSelector(".inventory_item_img img");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.isLoaded");
    }

    public List<String> getProductNames() {
        return getTexts(productNames);
    }

    public List<Double> getProductPrices() {
        return getTexts(productPrices).stream()
                .map(text -> Double.parseDouble(text.replace("$", "")))
                .toList();
    }

    public List<String> getProductDescriptions() {
        return getTexts(productDescriptions);
    }

    public List<String> getProductImageSources() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productImages));
        return driver.findElements(productImages).stream()
                .map(image -> image.getAttribute("src"))
                .toList();
    }

    public int getProductCount() {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.getProductCount");
    }

    public double getPriceOf(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.getPriceOf");
    }

    public void addToCart(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.addToCart");
    }

    public void removeFromCart(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.removeFromCart");
    }

    public boolean isRemoveButtonDisplayed(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.isRemoveButtonDisplayed");
    }

    public void selectSortOption(SortOption option) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortDropdown));
        new Select(dropdown).selectByVisibleText(option.getLabel());
    }

    public String getSelectedSortOption() {
        WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));
        return new Select(dropdown).getFirstSelectedOption().getText().trim();
    }

    public void openProductDetails(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.openProductDetails");
    }

    public void openProductDetailsByImage(String productName) {
        throw new UnsupportedOperationException("TODO (Alaa): implement InventoryPage.openProductDetailsByImage");
    }

}
