package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.core.TestData;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutInformationPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CheckoutInformationSteps {

    private CartPage cartPage() {
        return new CartPage(DriverFactory.getDriver());
    }

    private CheckoutInformationPage checkoutInformationPage() {
        return new CheckoutInformationPage(DriverFactory.getDriver());
    }

    @Given("I am on the checkout information page")
    public void iAmOnTheCheckoutInformationPage() {
        cartPage().openCart();
        cartPage().clickCheckout();
    }

    @When("I fill in the checkout information with {string}, {string} and {string}")
    public void iFillInTheCheckoutInformationWith(String firstName, String lastName, String postalCode) {
        checkoutInformationPage().fillInformation(
                TestData.decodeUnicode(firstName),
                TestData.decodeUnicode(lastName),
                TestData.decodeUnicode(postalCode));
    }

    @When("I continue the checkout")
    public void iContinueTheCheckout() {
        checkoutInformationPage().clickContinue();
    }

    @When("I cancel the checkout")
    public void iCancelTheCheckout() {
        checkoutInformationPage().clickCancel();
    }

    @When("I dismiss the checkout error")
    public void iDismissTheCheckoutError() {
        checkoutInformationPage().dismissError();
    }

    @Then("I should see the checkout error {string}")
    public void iShouldSeeTheCheckoutError(String expectedMessage) {
        Assert.assertEquals(checkoutInformationPage().getErrorMessage(), expectedMessage,
                "Unexpected checkout error message");
    }

    @Then("the checkout error should not be displayed")
    public void theCheckoutErrorShouldNotBeDisplayed() {
        Assert.assertFalse(checkoutInformationPage().isErrorDisplayed(),
                "Expected the checkout error message to be gone after dismissing it");
    }

    @Then("all the checkout information fields and buttons should be displayed")
    public void allTheCheckoutInformationFieldsAndButtonsShouldBeDisplayed() {
        Assert.assertTrue(checkoutInformationPage().areAllFieldsDisplayed(),
                "Expected First Name, Last Name, Postal Code, Cancel and Continue to be displayed");
    }
}