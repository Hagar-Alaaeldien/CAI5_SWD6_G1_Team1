package com.saucedemo.steps;

import com.saucedemo.core.DriverFactory;
import com.saucedemo.pages.components.MenuComponent;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.HashSet;
import java.util.List;

public class NavigationMenuSteps {

    private MenuComponent menu() {
        return new MenuComponent(DriverFactory.getDriver());
    }

    // ---- shared sentences (section 5.4) ----

    @When("I open the menu")
    public void iOpenTheMenu() {
        menu().open();
    }

    @When("I log out")
    public void iLogOut() {
        menu().logout();
    }

    @When("I reset the app state")
    public void iResetTheAppState() {
        menu().resetAppState();
        // Reset App State leaves the menu open, and its overlay would block the next click.
        if (menu().isOpen()) {
            menu().close();
        }
    }

    // ---- NAV-G01 to G06 ----

    @When("I close the menu")
    public void iCloseTheMenu() {
        menu().close();
    }

    @When("I select {string} from the menu")
    public void iSelectFromTheMenu(String optionName) {
        menu().clickOption(optionName);
    }

    @Then("the menu should be open")
    public void theMenuShouldBeOpen() {
        Assert.assertTrue(menu().isOpen(), "Expected the navigation menu to be open");
    }

    @Then("the menu should be closed")
    public void theMenuShouldBeClosed() {
        Assert.assertFalse(menu().isOpen(), "Expected the navigation menu to be closed");
    }

    @Then("the menu close button should be displayed")
    public void theMenuCloseButtonShouldBeDisplayed() {
        Assert.assertTrue(menu().isCloseButtonDisplayed(),
                "Expected the menu close (X) button to be displayed");
    }

    @Then("the current URL should contain {string}")
    public void theCurrentUrlShouldContain(String fragment) {
        Assert.assertTrue(menu().isCurrentUrlContaining(fragment),
                "Expected the URL to contain '" + fragment + "' but it was " + menu().getCurrentUrl());
    }

    // ---- NAV-G13, G14 ----

    @When("I open and close the menu {int} times")
    public void iOpenAndCloseTheMenuTimes(int times) {
        for (int i = 0; i < times; i++) {
            menu().open();
            menu().close();
        }
    }

    @Then("the menu options should be in this order:")
    public void theMenuOptionsShouldBeInThisOrder(DataTable expectedOptions) {
        Assert.assertEquals(menu().getOptionNames(), expectedOptions.asList(),
                "Unexpected menu options or order");
    }

    @Then("the menu should list each option only once")
    public void theMenuShouldListEachOptionOnlyOnce() {
        List<String> names = menu().getOptionNames();
        Assert.assertFalse(names.isEmpty(), "Expected the menu to list its options");
        Assert.assertEquals(new HashSet<>(names).size(), names.size(),
                "Menu options are duplicated: " + names);
    }

    // ---- NAV-G15, G17, G26 ----

    @When("I open the page {string} directly")
    public void iOpenThePageDirectly(String path) {
        menu().openUrl(path);
    }

    @Then("the menu button should not be displayed")
    public void theMenuButtonShouldNotBeDisplayed() {
        Assert.assertFalse(menu().isMenuButtonDisplayed(),
                "Expected the menu button not to be displayed on this page");
    }
}