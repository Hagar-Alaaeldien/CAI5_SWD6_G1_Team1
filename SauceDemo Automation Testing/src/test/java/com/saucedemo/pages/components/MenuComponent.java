package com.saucedemo.pages.components;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MenuComponent extends BasePage {

    private final By menuButton = By.id("react-burger-menu-btn");
    private final By closeButton = By.id("react-burger-cross-btn");
    private final By menuPanel = By.className("bm-menu-wrap"); // VERIFY in DevTools (aria-hidden true/false)
    private final By allItemsLink = By.id("inventory_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By resetStateLink = By.id("reset_sidebar_link");
    private final By optionLinks = By.cssSelector(".bm-item-list .menu-item"); // VERIFY in DevTools

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    // ---- open / close ----

    public void open() {
        click(menuButton);
        wait.until(webDriver -> isOpen());
    }

    public void close() {
        click(closeButton);
        wait.until(webDriver -> !isOpen());
    }

    // ---- state ----

    public boolean isOpen() {
        List<WebElement> found = driver.findElements(menuPanel);
        return !found.isEmpty() && "false".equals(found.get(0).getAttribute("aria-hidden"));
    }

    public boolean isMenuButtonDisplayed() {
        return isDisplayed(menuButton);
    }

    public boolean isCloseButtonDisplayed() {
        return isDisplayed(closeButton); // VERIFY in DevTools: false while the menu is closed
    }

    /** Option texts in screen order. Read from textContent, so it also works while the menu is closed. */
    public List<String> getOptionNames() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionLinks));
        return driver.findElements(optionLinks).stream()
                .map(option -> option.getAttribute("textContent").trim())
                .toList();
    }

    /** Waits for the URL to contain the text; false if it never does. */
    public boolean isCurrentUrlContaining(String fragment) {
        try {
            return wait.until(ExpectedConditions.urlContains(fragment));
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---- options ----

    public void clickAllItems() {
        openIfNeeded();
        click(allItemsLink);
    }

    public void clickAbout() {
        openIfNeeded();
        click(aboutLink);
    }

    public void logout() {
        openIfNeeded();
        click(logoutLink);
    }

    public void resetAppState() {
        openIfNeeded();
        click(resetStateLink);
    }

    /** Clicks the option with this exact text: All Items, About, Logout or Reset App State. */
    public void clickOption(String optionName) {
        switch (optionName) {
            case "All Items" -> clickAllItems();
            case "About" -> clickAbout();
            case "Logout" -> logout();
            case "Reset App State" -> resetAppState();
            default -> throw new IllegalArgumentException("Unknown menu option: " + optionName);
        }
    }

    private void openIfNeeded() {
        if (!isOpen()) {
            open();
        }
    }
}