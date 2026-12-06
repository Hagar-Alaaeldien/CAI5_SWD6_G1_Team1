package com.saucedemo.steps;


import com.saucedemo.core.DriverFactory;
import com.saucedemo.core.TestData;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutInformationPage;
import com.saucedemo.pages.CheckoutOverviewPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

/**
 * Owner: Esraa.
 * Sentences this class must define (each sentence exists in ONE place only, see guide section 5.4):
 * - Shortcut: I am on the checkout overview page  (open cart, Checkout, fill valid info, Continue)
 * - Plus your overview steps (totals, Finish, Cancel).
 * Rules: no locators and no driver calls here. Call page objects, and assert here.
 */
public class CheckoutOverviewSteps {
    private CheckoutOverviewPage overviewPage(){
        return new CheckoutOverviewPage(DriverFactory.getDriver());
    }
    @Given("I am on the checkout overview page")
    public void iAmOnTheCheckoutOverviewPage(){
        WebDriver driver = DriverFactory.getDriver();
        CartPage cart = new CartPage(driver);
        cart.openCart();
        cart.clickCheckout();
        CheckoutInformationPage info = new CheckoutInformationPage(driver);
        info.fillInformation(TestData.VALID_FIRST_NAME, TestData.VALID_LAST_NAME, TestData.VALID_POSTAL_CODE);
        info.clickContinue();
        Assert.assertTrue(overviewPage().isLoaded(), "Expected to reach the Checkout Overview page");
    }
    @Then("the item total should be {double}")
    public void theItemTotalShouldBe(double expected){
        Assert.assertEquals(overviewPage().getSubtotal(), expected, 0.001, "Wrong item total");
    }
    @Then("the tax should be {double}")
    public void theTaxShouldBe(double expected){
        Assert.assertEquals(overviewPage().getTax(), expected, 0.001, "Wrong tax");
    }

    @Then("the order total should be {double}")
    public void theOrderTotalShouldBe(double expected){
        Assert.assertEquals(overviewPage().getTotal(), expected, 0.001, "Wrong order total");
    }
    @When("I cancel the order from the overview")
    public void iCancelTheOrderFromTheOverview(){
        overviewPage().clickCancel();
    }
    @Then("I should not be on the {string} page")
    public void iShouldNotBeOnThePage(String title){
        Assert.assertFalse(overviewPage().hasPageTitle(title), "Expected NOT to be on the " + title + " page");
    }
    @Then("the overview should list the products {string}")
    public void theOverviewShouldListTheProducts(String products){
        List<String> expected = CartSteps.splitProducts(products);
        List<String> names = overviewPage().getItemNames();
        Assert.assertEquals(names.size(), expected.size(),"Wrong number of items on the overview: "+names);
        Assert.assertTrue(names.containsAll(expected), "Expected the overview to list "+expected+" but it lists "+names);
    }
    @When("I finish the order")
    public void iFinishTheOrder(){
        overviewPage().clickFinish();
    }

}
