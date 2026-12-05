package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductDetailsPage extends BasePage {

    private final By nameLabel = By.cssSelector("[data-test='inventory-item-name']"); // VERIFY in DevTools
    private final By descriptionLabel = By.cssSelector("[data-test='inventory-item-desc']"); // VERIFY in DevTools
    private final By priceLabel = By.cssSelector("[data-test='inventory-item-price']"); // VERIFY in DevTools
    private final By productImage = By.className("inventory_details_img"); // VERIFY in DevTools
    private final By addToCartButton = By.id("add-to-cart"); // VERIFY in DevTools
    private final By removeButton = By.id("remove"); // VERIFY in DevTools
    private final By backToProductsButton = By.id("back-to-products"); // VERIFY in DevTools

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(nameLabel);
    }

    public String getName() {
        return getText(nameLabel);
    }

    public String getDescription() {
        return getText(descriptionLabel);
    }

    public String getImageSource() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productImage))
                .getAttribute("src").trim();
    }

    public double getPrice() {
        return Double.parseDouble(getText(priceLabel).replace("$", "").trim());
    }

    /** True when the browser has really decoded the image (not just an img tag with a src). */
    public boolean isImageLoaded() {
        try {
            return wait.until(webDriver -> {
                Object loaded = ((JavascriptExecutor) webDriver).executeScript(
                        "var img = arguments[0]; return img.complete && img.naturalWidth > 0;",
                        webDriver.findElement(productImage));
                return Boolean.TRUE.equals(loaded) ? Boolean.TRUE : null;
            });
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public void removeFromCart() {
        click(removeButton);
    }

    public boolean isRemoveButtonDisplayed() {
        return isDisplayed(removeButton);
    }

    /** Text on the product button: "Add to cart" or "Remove". */
    public String getCartButtonText() {
        return isDisplayed(removeButton) ? getText(removeButton) : getText(addToCartButton);
    }

    public void clickBackToProducts() {
        click(backToProductsButton);
    }
}