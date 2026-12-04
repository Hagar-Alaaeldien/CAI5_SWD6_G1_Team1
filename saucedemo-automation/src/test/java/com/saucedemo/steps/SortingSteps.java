package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.core.SortOption;
import com.saucedemo.pages.InventoryPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/** Owner: Hagar. Sorting steps (INV-G08 to G13), also reused by INV-G07 and the menu's reset test. */
public class SortingSteps {

    private record Product(String name, String description, String imageSrc, double price) {
    }

    private List<Product> notedProducts;   // per scenario, because Cucumber makes a new instance each time

    private InventoryPage inventoryPage() {
        return new InventoryPage(DriverFactory.getDriver());
    }

    private List<Product> snapshot() {
        InventoryPage page = inventoryPage();
        List<String> names = page.getProductNames();
        List<String> descriptions = page.getProductDescriptions();
        List<String> images = page.getProductImageSources();
        List<Double> prices = page.getProductPrices();
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            products.add(new Product(names.get(i), descriptions.get(i), images.get(i), prices.get(i)));
        }
        return products;
    }

    @When("I sort the products by {string}")
    public void iSortTheProductsBy(String label) {
        inventoryPage().selectSortOption(SortOption.fromLabel(label));
    }

    @Then("the selected sort option should be {string}")
    public void theSelectedSortOptionShouldBe(String label) {
        Assert.assertEquals(inventoryPage().getSelectedSortOption(), label, "Wrong sort option selected");
    }

    @Then("the product names should be in ascending order")
    public void theProductNamesShouldBeInAscendingOrder() {
        List<String> actual = inventoryPage().getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Product names are not in ascending order");
    }

    @Then("the product names should be in descending order")
    public void theProductNamesShouldBeInDescendingOrder() {
        List<String> actual = inventoryPage().getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected, "Product names are not in descending order");
    }

    @Then("the product prices should be in ascending order")
    public void theProductPricesShouldBeInAscendingOrder() {
        List<Double> actual = inventoryPage().getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected, "Product prices are not in ascending order");
    }

    @Then("the product prices should be in descending order")
    public void theProductPricesShouldBeInDescendingOrder() {
        List<Double> actual = inventoryPage().getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());
        Assert.assertEquals(actual, expected, "Product prices are not in descending order");
    }

    // ---- INV-G13: sorting must not change product data ----

    @Given("I have noted every product's name, description, image and price")
    public void iHaveNotedEveryProduct() {
        notedProducts = snapshot();
    }

    @When("I apply each of the four sort options")
    public void iApplyEachOfTheFourSortOptions() {
        for (SortOption option : SortOption.values()) {
            inventoryPage().selectSortOption(option);
        }
    }

    @Then("every product should keep its own name, description, image and price")
    public void everyProductShouldKeepItsOwnData() {
        List<Product> after = snapshot();
        Assert.assertEquals(after.size(), notedProducts.size(), "Product count changed after sorting");
        Assert.assertEquals(new HashSet<>(after), new HashSet<>(notedProducts),
                "A product's data changed after sorting");
    }
}