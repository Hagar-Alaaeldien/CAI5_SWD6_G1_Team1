package com.saucedemo.pages;

import com.saucedemo.core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage extends BasePage {

    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By errorCloseButton = By.cssSelector("[data-test='error-button']"); // VERIFY in DevTools

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return isDisplayed(firstNameInput) && isDisplayed(continueButton);
    }

    public void fillInformation(String first, String last, String postalCode) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(postalCode);
    }

    public void enterFirstName(String firstName) {
        type(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameInput, lastName);
    }

    public void enterPostalCode(String postalCode) {
        type(postalCodeInput, postalCode);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void clickCancel() {
        click(cancelButton);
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

    public boolean areAllFieldsDisplayed() {
        return isDisplayed(firstNameInput)
                && isDisplayed(lastNameInput)
                && isDisplayed(postalCodeInput)
                && isDisplayed(cancelButton)
                && isDisplayed(continueButton);
    }
}