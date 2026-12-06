package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.core.TestData;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutCompletePage;
import com.saucedemo.pages.CheckoutInformationPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class OrderCompletionSteps {

    private CartPage cartPage() {
        return new CartPage(DriverFactory.getDriver());
    }

    private CheckoutInformationPage checkoutInformationPage() {
        return new CheckoutInformationPage(DriverFactory.getDriver());
    }

    private CheckoutOverviewPage checkoutOverviewPage() {
        return new CheckoutOverviewPage(DriverFactory.getDriver());
    }

    private CheckoutCompletePage checkoutCompletePage() {
        return new CheckoutCompletePage(DriverFactory.getDriver());
    }

    @Given("I have completed the order")
    public void iHaveCompletedTheOrder() {
        cartPage().openCart();
        cartPage().clickCheckout();
        checkoutInformationPage().fillInformation(
                TestData.VALID_FIRST_NAME, TestData.VALID_LAST_NAME, TestData.VALID_POSTAL_CODE);
        checkoutInformationPage().clickContinue();
        checkoutOverviewPage().clickFinish();
    }

    @When("I click Back Home")
    public void iClickBackHome() {
        checkoutCompletePage().clickBackHome();
    }

    @Then("the order confirmation heading should be {string}")
    public void theOrderConfirmationHeadingShouldBe(String expectedHeading) {
        Assert.assertEquals(checkoutCompletePage().getHeaderText(), expectedHeading,
                "Unexpected order confirmation heading");
    }

    @Then("the order confirmation message should be displayed")
    public void theOrderConfirmationMessageShouldBeDisplayed() {
        Assert.assertTrue(checkoutCompletePage().isConfirmationMessageDisplayed(),
                "Expected the order confirmation message to be displayed");
    }

    @Then("the confirmation image should be displayed")
    public void theConfirmationImageShouldBeDisplayed() {
        Assert.assertTrue(checkoutCompletePage().isConfirmationImageDisplayed(),
                "Expected the order confirmation image to be displayed");
    }

    // TODO(remove): delete this step if Esraa's CartSteps already defines "the cart should be empty"
    @Then("the cart should be empty")
    public void theCartShouldBeEmpty() {
        Assert.assertTrue(cartPage().isEmpty(),
                "Expected the cart to be empty, but it contains: " + cartPage().getItemNames());
    }
}