package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import com.saucedemo.core.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

/** The login page. Owner: Hagar. */
public class LoginPage extends BasePage {

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorCloseButton = By.className("error-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.get("baseUrl"));
    }

    /** Logs in with the password from config.properties. */
    public void loginAs(String username) {
        login(username, ConfigReader.get("password"));
    }

    public void login(String username, String password){
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void enterUsername(String username) {
        type(usernameInput, username);
    }

    public void enterPassword(String password) {
        type(passwordInput, password);
    }

    public void clickLogin() {
        click(loginButton);
    }

    /** Presses Enter in the password field instead of clicking Login. */
    public void submitWithEnterKey() {
        driver.findElement(passwordInput).sendKeys(Keys.ENTER);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public void dismissError() {
        click(errorCloseButton);
    }

    /** True if the password field hides what is typed (input type is "password"). */
    public boolean isPasswordMasked() {
        return "password".equals(driver.findElement(passwordInput).getAttribute("type"));
    }

    /** True while the login form is still showing (login failed or not attempted). */
    public boolean isLoginFormDisplayed() {
        return isDisplayed(loginButton);

    }/** Waits until the login form OR a page with this header title is showing. */
    public boolean isLoginPageOrPageDisplayed(String expectedTitle) {
        try {
            wait.until(d -> isLoginFormDisplayed() || hasPageTitle(expectedTitle));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }


}
