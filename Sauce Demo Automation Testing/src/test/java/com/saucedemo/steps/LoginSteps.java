package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.core.TestData;
import com.saucedemo.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/**
 * Owner: Hagar.
 * Sentences this class must define (each sentence exists in ONE place only, see guide section 5.4):
 * - Login-only steps: wrong credentials, empty fields, error message, password masked, Enter key, dismiss error.
 * - Use TestData.decodeUnicode(...) for the Unicode / invisible-character inputs.
 * Rules: no locators and no driver calls here. Call page objects, and assert here.
 */
public class LoginSteps {

    private LoginPage loginPage() {
        return new LoginPage(DriverFactory.getDriver());
    }

    @When("I log in as {string}")
    public void iLogIn(String username) {
        loginPage().loginAs(username);
    }

    @When("I try to log in with username {string} and password {string}")
    public void iTryToLogIn(String username, String password) {
        // decodeUnicode turns text like \u200b into the real character
        loginPage().login(TestData.decodeUnicode(username), TestData.decodeUnicode(password));
    }

    @When("I enter the username {string}")
    public void iEnterTheUsername(String username) {
        loginPage().enterUsername(TestData.decodeUnicode(username));
    }

    @When("I enter the password {string}")
    public void iEnterThePassword(String password) {
        loginPage().enterPassword(TestData.decodeUnicode(password));
    }

    @When("I submit the login form with the Enter key")
    public void iSubmitWithTheEnterKey() {
        loginPage().submitWithEnterKey();
    }

    @When("I dismiss the login error")
    public void iDismissTheLoginError() {
        loginPage().dismissError();
    }

    @Then("I should see the login error {string}")
    public void iShouldSeeTheLoginError(String errorMsg) {
        Assert.assertEquals(loginPage().getErrorMessage(), errorMsg, "Incorrect error message displayed");
    }

    @Then("a login error should be displayed")
    public void aLoginErrorShouldBeDisplayed() {
        Assert.assertTrue(loginPage().isErrorDisplayed(), "No login error was displayed");
    }

    @Then("the login error should not be displayed")
    public void theLoginErrorShouldNotBeDisplayed() {
        Assert.assertFalse(loginPage().isErrorDisplayed(), "Login error stayed displayed");
    }

    @Then("I should be on the login page")
    public void iShouldBeOnTheLoginPage() {
        Assert.assertTrue(loginPage().isLoginFormDisplayed(), "User not redirected to the login page");
    }

    @Then("the password should be masked")
    public void thePasswordShouldBeMasked() {
        Assert.assertTrue(loginPage().isPasswordMasked(), "Password not masked");
    }

    @Then("I should see either the login page or the {string} page")
    public void iShouldSeeEitherTheLoginPageOrThePage(String expectedTitle) {
        LoginPage login = loginPage();
        Assert.assertTrue(login.isLoginPageOrPageDisplayed(expectedTitle),
                "Expected the login page or the '" + expectedTitle + "' page, but the URL is " + login.getCurrentUrl());
    }
}