package com.saucedemo.core;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Parent of every page object. Gives safe click/type/read helpers (they wait),
 * plus what every logged-in page has: the cart icon, the cart badge and the page title.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By pageTitle = By.className("title");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        long seconds = Long.parseLong(ConfigReader.get("timeoutSeconds"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    // ---- helpers for page objects (protected) ----

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText().trim();
    }

    protected List<String> getTexts(By locator) {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        return driver.findElements(locator).stream().map(e -> e.getText().trim()).toList();
    }

    protected boolean isDisplayed(By locator) {
        for (int attempt = 0; attempt < 10; attempt++) {
            try {
                List<WebElement> found = driver.findElements(locator);
                return !found.isEmpty() && found.get(0).isDisplayed();
            } catch (StaleElementReferenceException e) {
                // الصفحة اتحدّثت، نعيد البحث عن العنصر من الأول
            }
        }
        return false;
    }
    // ---- shared public methods (the contract, guide section 5.1) ----

    public void openCart() {
        click(cartLink);
    }



    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }

    /** Number on the cart badge; 0 when there is no badge. */
    public int getCartBadgeCount() {
        return isCartBadgeDisplayed() ? Integer.parseInt(getText(cartBadge)) : 0;
    }

    /** True if the header title is shown and equals the given text. Never throws. */
    public boolean hasPageTitle(String expectedTitle) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                return isDisplayed(pageTitle) && getText(pageTitle).equals(expectedTitle);
            } catch (StaleElementReferenceException e) {
                // نعيد المحاولة
            }
        }
        return false;
    }
    /** Header title such as "Products" or "Your Cart". */
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /** Goes to baseUrl + path, for example "/inventory.html". */
    public void openUrl(String path) {
        driver.get(ConfigReader.get("baseUrl") + path);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateForward() {
        driver.navigate().forward();
    }
}
