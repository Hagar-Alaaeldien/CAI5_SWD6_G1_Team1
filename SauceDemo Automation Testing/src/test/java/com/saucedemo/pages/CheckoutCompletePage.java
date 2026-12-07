package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private final By headerLabel = By.cssSelector("[data-test='complete-header']");
    private final By messageLabel = By.cssSelector("[data-test='complete-text']");
    private final By confirmationImage = By.cssSelector("[data-test='pony-express']");
    private final By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(headerLabel);
    }

    public String getHeaderText() {
        return getText(headerLabel);
    }

    public String getMessageText() {
        return getText(messageLabel);
    }

    public boolean isConfirmationMessageDisplayed() {
        return isDisplayed(messageLabel);
    }

    public boolean isConfirmationImageDisplayed() {
        return isDisplayed(confirmationImage);
    }

    public void clickBackHome() {
        click(backHomeButton);
    }
}