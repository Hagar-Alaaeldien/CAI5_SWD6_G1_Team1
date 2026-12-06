package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.pages.CartPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Owner: Esraa.
 * Sentences this class must define (each sentence exists in ONE place only, see guide section 5.4):
 * - Needed first: I proceed to checkout  (CartPage.clickCheckout)
 * - Also: the cart should contain {string}, the cart should not contain {string}, ...
 * Rules: no locators and no driver calls here. Call page objects, and assert here.
 */
public class CartSteps {
    private static final Map<String, Double> CATALOGUE_PRICES = Map.of("Sauce Labs Backpack", 29.99,
            "Sauce Labs Bike Light", 9.99,
            "Sauce Labs Bolt T-Shirt", 15.99,
            "Sauce Labs Fleece Jacket", 49.99,
            "Sauce Labs Onesie", 7.99,
            "Test.allTheThings() T-Shirt (Red)", 15.99);
    private static List<String> splitProducts(String products){
        return Arrays.stream(products.split(",")).map(String::trim).toList();
    }
    private CartPage cartPage(){
        return new CartPage(DriverFactory.getDriver());
    }
    @When("I remove {string} from the cart page")
    public void iRemoveFromTheCartPage(String productName){
        cartPage().removeItem(productName);
    }
    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName){
        Assert.assertTrue(cartPage().isItemInCart(productName), "Expected the cart to contain "+productName);
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String productName){
        Assert.assertFalse(cartPage().isItemInCart(productName), "Expected the cart NOT to contain "+productName);
    }

    @Then("the cart should be empty")
    public void theCartShouldBeEmpty(){
        CartPage cart = cartPage();
        Assert.assertTrue(cart.isEmpty(), "Expected an empty cart but found "+cart.getItemNames());
    }
    @When("I click Continue Shopping")
    public void iClickContinueShopping(){
        cartPage().clickContinueShopping();
    }
    @When("I proceed to checkout")
    public void iProceedToCheckout(){
        cartPage().clickCheckout();
    }
    @Then("the cart price of {string} should be {double}")
    public void theCartPriceOfShouldBe(String productName, double expectedPrice){
        CartPage cart = cartPage();
        List<String> names = cart.getItemNames();
        int index = names.indexOf(productName);
        if (index == -1){
            Assert.fail("Expected "+productName+" in the cart but found "+names);
        }
        double actualPrice = cart.getItemPrices().get(index);
        Assert.assertEquals(actualPrice, expectedPrice, "Wrong cart price for "+ productName);

    }
    @Then("the cart should list the products {string} each with quantity {int} and the correct price")
    public void theCartShouldListTheProducts(String products, int expectedQuantity){
        List<String> expectedNames = splitProducts(products);
        CartPage cart = cartPage();
        List<String> names = cart.getItemNames();
        List<Integer> quantities = cart.getItemQuantities();
        List<Double> prices = cart.getItemPrices();
        Assert.assertTrue(names.containsAll(expectedNames), "Expected the cart to list "+expectedNames+" but it lists "+names);
        for (int i = 0; i < names.size(); i++){
            String name = names.get(i);
            Assert.assertEquals(names.size(), expectedNames.size(), "Wrong number of items in the cart: " + names);
            Assert.assertEquals(quantities.get(i).intValue(), expectedQuantity, "Wrong quantity for "+name);
            Double expectedPrice = CATALOGUE_PRICES.get(name);
            Assert.assertNotNull(expectedPrice, "No catalogue price for "+name);
            Assert.assertEquals(prices.get(i), expectedPrice, "Wrong price for "+ name);
        }

    }
}
