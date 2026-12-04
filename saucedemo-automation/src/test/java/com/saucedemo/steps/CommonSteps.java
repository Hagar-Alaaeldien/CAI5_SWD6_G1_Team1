package com.saucedemo.steps;

import com.saucedemo.core.BasePage;
import com.saucedemo.core.DriverFactory;
import com.saucedemo.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

/** Steps every feature uses (guide, section 5.4). Owner: Hagar. */
public class CommonSteps {

    private LoginPage loginPage() {
        return new LoginPage(DriverFactory.getDriver());
    }

    /** Any logged-in page: gives access to BasePage methods (cart icon, badge, title, history). */
    private BasePage anyPage() {
        return new BasePage(DriverFactory.getDriver()) {
        };
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage().open();
    }

    @Given("I am logged in as {string}")
    public void iAmLoggedInAs(String username) {
        LoginPage login = loginPage();
        login.open();
        login.loginAs(username);
    }

    @When("I open the cart")
    public void iOpenTheCart() {
        anyPage().openCart();
    }

    @Then("I should be on the {string} page")
    public void iShouldBeOnThePage(String expectedTitle) {
        Assert.assertTrue(anyPage().hasPageTitle(expectedTitle), "Wrong page title");
    }

    @Then("the cart badge should show {int}")
    public void theCartBadgeShouldShow(int expectedCount) {
        Assert.assertEquals(anyPage().getCartBadgeCount(), expectedCount, "Wrong cart badge count");
    }

    @Then("the cart badge should not be displayed")
    public void theCartBadgeShouldNotBeDisplayed() {
        Assert.assertFalse(anyPage().isCartBadgeDisplayed(), "Cart badge should not be displayed");
    }

    @When("I refresh the page")
    public void iRefreshThePage() {
        anyPage().refreshPage();
    }

    @When("I go back in the browser")
    public void iGoBackInTheBrowser() {
        anyPage().navigateBack();
    }

    @When("I go forward in the browser")
    public void iGoForwardInTheBrowser() {
        anyPage().navigateForward();
    }
}
