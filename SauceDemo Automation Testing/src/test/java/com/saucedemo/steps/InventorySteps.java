package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.ProductDetailsPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;

public class InventorySteps {

    /** One product card on the products page. */
    private record ProductInfo(String name, String description, String imageSource, double price) { }

    /** What one product details page showed. */
    private record DetailsInfo(String name, String description, String imageSource, double price,
                               boolean imageLoaded) { }

    private static final Pattern PRICE_FORMAT = Pattern.compile("^\\$\\d+\\.\\d{2}$");
    private static final double PRICE_DELTA = 0.001;

    // Remembered between the steps of ONE scenario (Cucumber builds a new instance per scenario).
    private List<ProductInfo> recordedProducts = new ArrayList<>();
    private List<ProductInfo> selectedProducts = new ArrayList<>();
    private List<DetailsInfo> openedDetails = new ArrayList<>();

    private InventoryPage inventoryPage() {
        return new InventoryPage(DriverFactory.getDriver());
    }

    private ProductDetailsPage detailsPage() {
        return new ProductDetailsPage(DriverFactory.getDriver());
    }

    private CartPage cartPage() {
        return new CartPage(DriverFactory.getDriver());
    }

    // ---- helpers ----

    private boolean isSamePrice(double actual, double expected) {
        return Math.abs(actual - expected) < PRICE_DELTA;
    }

    private List<ProductInfo> readInventoryProducts() {
        List<String> names = inventoryPage().getProductNames();
        List<String> descriptions = inventoryPage().getProductDescriptions();
        List<String> images = inventoryPage().getProductImageSources();
        List<Double> prices = inventoryPage().getProductPrices();
        Assert.assertEquals(descriptions.size(), names.size(), "Every product card should have a description");
        Assert.assertEquals(images.size(), names.size(), "Every product card should have an image");
        Assert.assertEquals(prices.size(), names.size(), "Every product card should have a price");
        List<ProductInfo> products = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            products.add(new ProductInfo(names.get(i), descriptions.get(i), images.get(i), prices.get(i)));
        }
        return products;
    }

    /**
     * Reads every product card, then opens each product in turn, reads its details page and goes back.
     * The cards are read just before opening, so selectedProducts is the "originating inventory card".
     */
    private void openEveryProductDetails(boolean byImage) {
        selectedProducts = readInventoryProducts();
        openedDetails = new ArrayList<>();
        for (ProductInfo product : selectedProducts) {
            if (byImage) {
                inventoryPage().openProductDetailsByImage(product.name());
            } else {
                inventoryPage().openProductDetails(product.name());
            }
            ProductDetailsPage details = detailsPage();
            openedDetails.add(new DetailsInfo(details.getName(), details.getDescription(),
                    details.getImageSource(), details.getPrice(), details.isImageLoaded()));
            details.clickBackToProducts();
        }
    }

    private void addEveryProductToCart() {
        for (String name : inventoryPage().getProductNames()) {
            inventoryPage().addToCart(name);
        }
    }

    private void assertEveryProductButtonShows(String expectedLabel) {
        List<String> problems = new ArrayList<>();
        for (String name : inventoryPage().getProductNames()) {
            String label = inventoryPage().getButtonLabelOf(name);
            if (!expectedLabel.equals(label)) {
                problems.add(name + " shows '" + label + "'");
            }
        }
        Assert.assertTrue(problems.isEmpty(),
                "Expected every product button to show '" + expectedLabel + "' but: " + problems);
    }

    // ---- shared sentences (section 5.4) ----

    @Given("I have added {string} to the cart")
    public void iHaveAddedToTheCart(String productName) {
        inventoryPage().addToCart(productName);
    }

    @Given("I have added these products to the cart:")
    public void iHaveAddedTheseProductsToTheCart(DataTable productNames) {
        for (String productName : productNames.asList()) {
            inventoryPage().addToCart(productName);
        }
    }

    @When("I add {string} to the cart")
    public void iAddToTheCart(String productName) {
        inventoryPage().addToCart(productName);
    }

    @When("I remove {string} from the cart on the products page")
    public void iRemoveFromTheCartOnTheProductsPage(String productName) {
        inventoryPage().removeFromCart(productName);
    }

    // ---- INV-G01 ----

    @Then("the sort control should be displayed")
    public void theSortControlShouldBeDisplayed() {
        Assert.assertTrue(inventoryPage().isSortControlDisplayed(),
                "Expected the sort control to be displayed on the products page");
    }

    @Then("the products page should show {int} products")
    public void theProductsPageShouldShowProducts(int expectedCount) {
        Assert.assertEquals(inventoryPage().getProductCount(), expectedCount,
                "Unexpected number of products on the products page");
    }

    // ---- INV-G02 ----

    @Then("the products page should show {int} unique products")
    public void theProductsPageShouldShowUniqueProducts(int expectedCount) {
        List<String> names = inventoryPage().getProductNames();
        Assert.assertEquals(names.size(), expectedCount,
                "Unexpected number of products on the products page: " + names);
        Assert.assertEquals(new HashSet<>(names).size(), expectedCount,
                "Expected every product name to be unique but found duplicates: " + names);
    }

    // ---- INV-G03 ----

    @Then("each of these product names should appear exactly once:")
    public void eachOfTheseProductNamesShouldAppearExactlyOnce(DataTable expectedNames) {
        List<String> actualNames = inventoryPage().getProductNames();
        for (String expectedName : expectedNames.asList()) {
            Assert.assertEquals(Collections.frequency(actualNames, expectedName), 1,
                    "Expected '" + expectedName + "' exactly once in " + actualNames);
        }
    }

    // ---- INV-G04 ----

    @Then("every product should have a non-empty description")
    public void everyProductShouldHaveANonEmptyDescription() {
        List<String> names = inventoryPage().getProductNames();
        List<String> descriptions = inventoryPage().getProductDescriptions();
        Assert.assertEquals(descriptions.size(), names.size(),
                "Every product card should have a description element");
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < names.size(); i++) {
            if (descriptions.get(i).isBlank()) {
                problems.add(names.get(i));
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Products with an empty description: " + problems);
    }

    @Then("each product description should match its details page")
    public void eachProductDescriptionShouldMatchItsDetailsPage() {
        openEveryProductDetails(false);
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < selectedProducts.size(); i++) {
            ProductInfo card = selectedProducts.get(i);
            DetailsInfo details = openedDetails.get(i);
            if (!card.description().equals(details.description())) {
                problems.add(card.name() + ": card '" + card.description()
                        + "' vs details '" + details.description() + "'");
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Descriptions differ from the details pages: " + problems);
    }

    // ---- INV-G06 ----

    @Then("the products should have these prices:")
    public void theProductsShouldHaveThesePrices(DataTable expectedPrices) {
        List<String> names = inventoryPage().getProductNames();
        List<Double> prices = inventoryPage().getProductPrices();
        List<String> problems = new ArrayList<>();
        for (List<String> row : expectedPrices.asLists()) {
            String name = row.get(0).trim();
            double expected = Double.parseDouble(row.get(1).trim());
            int index = names.indexOf(name);
            if (index < 0) {
                problems.add(name + " is missing");
            } else if (!isSamePrice(prices.get(index), expected)) {
                problems.add(name + " shows " + prices.get(index) + " but should be " + expected);
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Wrong prices on the products page: " + problems);
    }

    @Then("every price should show a dollar sign and two decimals")
    public void everyPriceShouldShowADollarSignAndTwoDecimals() {
        List<String> problems = new ArrayList<>();
        for (String priceText : inventoryPage().getProductPriceTexts()) {
            if (!PRICE_FORMAT.matcher(priceText).matches()) {
                problems.add(priceText);
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Prices not shown as $0.00: " + problems);
    }

    // ---- INV-G07: uses SortingSteps (Hagar): "the selected sort option should be {string}"
    //      and "the product names should be in ascending order" ----

    // ---- INV-G14, G15, G16 ----

    @When("I open every product's details page by its name")
    public void iOpenEveryProductsDetailsPageByItsName() {
        openEveryProductDetails(false);
    }

    @When("I open every product's details page by its image")
    public void iOpenEveryProductsDetailsPageByItsImage() {
        openEveryProductDetails(true);
    }

    @Then("each details page should show the product that was selected")
    public void eachDetailsPageShouldShowTheProductThatWasSelected() {
        Assert.assertFalse(selectedProducts.isEmpty(), "No product details pages were opened");
        Assert.assertEquals(openedDetails.size(), selectedProducts.size(),
                "Expected one details page per product");
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < selectedProducts.size(); i++) {
            String selected = selectedProducts.get(i).name();
            String shown = openedDetails.get(i).name();
            if (!selected.equals(shown)) {
                problems.add("opened '" + selected + "' but the details page shows '" + shown + "'");
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Wrong product on the details page: " + problems);
    }

    @Then("every details page should show a name, a non-empty description, a loaded image and the correct price")
    public void everyDetailsPageShouldShowCompleteProductInformation() {
        Assert.assertFalse(selectedProducts.isEmpty(), "No product details pages were opened");
        Assert.assertEquals(openedDetails.size(), selectedProducts.size(),
                "Expected one details page per product");
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < selectedProducts.size(); i++) {
            ProductInfo card = selectedProducts.get(i);
            DetailsInfo details = openedDetails.get(i);
            if (details.name().isBlank() || !card.name().equals(details.name())) {
                problems.add(card.name() + ": details page name is '" + details.name() + "'");
            }
            if (details.description().isBlank()) {
                problems.add(card.name() + ": description is empty");
            }
            if (!details.imageLoaded()) {
                problems.add(card.name() + ": image did not load");
            }
            if (!isSamePrice(details.price(), card.price())) {
                problems.add(card.name() + ": price " + details.price() + " but card shows " + card.price());
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Incomplete product details pages: " + problems);
    }

    // ---- INV-G17 (the inventory card data is read inside "I open every product's details page by its name") ----

    @Then("every details page should match its inventory card in name, description, image and price")
    public void everyDetailsPageShouldMatchItsInventoryCard() {
        Assert.assertFalse(selectedProducts.isEmpty(), "No product details pages were opened");
        Assert.assertEquals(openedDetails.size(), selectedProducts.size(),
                "Expected one details page per inventory card");
        List<String> problems = new ArrayList<>();
        for (int i = 0; i < selectedProducts.size(); i++) {
            ProductInfo card = selectedProducts.get(i);
            DetailsInfo details = openedDetails.get(i);
            if (!card.name().equals(details.name())) {
                problems.add(card.name() + ": details page shows '" + details.name() + "'");
            }
            if (!card.description().equals(details.description())) {
                problems.add(card.name() + ": description differs");
            }
            if (!card.imageSource().equals(details.imageSource())) {
                problems.add(card.name() + ": image differs");
            }
            if (!isSamePrice(card.price(), details.price())) {
                problems.add(card.name() + ": price " + card.price() + " vs " + details.price());
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Details pages do not match their cards: " + problems);
    }

    // ---- INV-G18, G19, G22, G23, G25 (details page navigation and state) ----

    @When("I open the details page of {string}")
    public void iOpenTheDetailsPageOf(String productName) {
        inventoryPage().openProductDetails(productName);
    }

    @When("I go back to the products page from the details page")
    public void iGoBackToTheProductsPageFromTheDetailsPage() {
        detailsPage().clickBackToProducts();
    }

    @When("I add the product to the cart from the details page")
    public void iAddTheProductToTheCartFromTheDetailsPage() {
        detailsPage().addToCart();
    }

    @When("I remove the product from the cart from the details page")
    public void iRemoveTheProductFromTheCartFromTheDetailsPage() {
        detailsPage().removeFromCart();
    }

    @Then("the details page button should show {string}")
    public void theDetailsPageButtonShouldShow(String expectedLabel) {
        Assert.assertEquals(detailsPage().getCartButtonText(), expectedLabel,
                "Unexpected button text on the details page");
    }

    @Then("the product button for {string} should show {string}")
    public void theProductButtonForShouldShow(String productName, String expectedLabel) {
        Assert.assertEquals(inventoryPage().getButtonLabelOf(productName), expectedLabel,
                "Unexpected button text for " + productName + " on the products page");
    }

    // ---- INV-G20, G21, G29 (whole-catalogue cart actions) ----

    @When("I add every product to the cart one by one")
    public void iAddEveryProductToTheCartOneByOne() {
        addEveryProductToCart();
    }

    @Given("I have added every product to the cart")
    public void iHaveAddedEveryProductToTheCart() {
        addEveryProductToCart();
    }

    @When("I remove every product from the cart on the products page")
    public void iRemoveEveryProductFromTheCartOnTheProductsPage() {
        for (String name : inventoryPage().getProductNames()) {
            inventoryPage().removeFromCart(name);
        }
    }

    @Then("every product button should show {string}")
    public void everyProductButtonShouldShow(String expectedLabel) {
        assertEveryProductButtonShows(expectedLabel);
    }

    // ---- INV-G24 ----

    @Given("I have recorded the price of every product")
    public void iHaveRecordedThePriceOfEveryProduct() {
        recordedProducts = readInventoryProducts();
    }

    @Then("the cart price of each item should match its recorded price")
    public void theCartPriceOfEachItemShouldMatchItsRecordedPrice() {
        Assert.assertFalse(recordedProducts.isEmpty(), "No product prices were recorded");
        List<String> cartNames = cartPage().getItemNames();
        List<Double> cartPrices = cartPage().getItemPrices();
        List<String> problems = new ArrayList<>();
        for (ProductInfo recorded : recordedProducts) {
            int index = cartNames.indexOf(recorded.name());
            if (index < 0) {
                problems.add(recorded.name() + " is not in the cart");
            } else if (!isSamePrice(cartPrices.get(index), recorded.price())) {
                problems.add(recorded.name() + ": cart " + cartPrices.get(index)
                        + " vs inventory " + recorded.price());
            }
        }
        Assert.assertTrue(problems.isEmpty(), "Cart prices differ from inventory prices: " + problems);
    }

    // ---- INV-G25 (sorting itself uses "I sort the products by {string}" from SortingSteps) ----

    @Given("I have added the products {string} to the cart")
    public void iHaveAddedTheProductsToTheCart(String commaSeparatedNames) {
        Arrays.stream(commaSeparatedNames.split(","))
                .map(String::trim)
                .forEach(name -> inventoryPage().addToCart(name));
    }

    // ---- INV-G26 ----

    @Given("I have recorded the product names and prices")
    public void iHaveRecordedTheProductNamesAndPrices() {
        recordedProducts = readInventoryProducts();
    }

    @Then("the product names and prices should match the recorded ones")
    public void theProductNamesAndPricesShouldMatchTheRecordedOnes() {
        Assert.assertFalse(recordedProducts.isEmpty(), "No products were recorded");
        List<ProductInfo> current = readInventoryProducts();
        Assert.assertEquals(current.stream().map(ProductInfo::name).toList(),
                recordedProducts.stream().map(ProductInfo::name).toList(),
                "Product names changed");
        Assert.assertEquals(current.stream().map(ProductInfo::price).toList(),
                recordedProducts.stream().map(ProductInfo::price).toList(),
                "Product prices changed");
    }
}