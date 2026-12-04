package com.saucedemo.pages.components;

import com.saucedemo.core.BasePage;
import java.util.List;
import org.openqa.selenium.WebDriver;

/**
 * The side menu (burger button), present on every logged-in page. Owner: Nada.
 * Every method below is part of the shared contract (guide, section 5.2): keep the names and
 * signatures exactly as they are, replace the TODO bodies, and ADD methods freely.
 * Remember: locators live here, assertions do not.
 */
public class MenuComponent extends BasePage {

    public MenuComponent(WebDriver driver) {
        super(driver);
    }

    public void open() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.open");
    }

    public void close() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.close");
    }

    public boolean isOpen() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.isOpen");
    }

    public boolean isMenuButtonDisplayed() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.isMenuButtonDisplayed");
    }

    public List<String> getOptionNames() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.getOptionNames");
    }

    public void clickAllItems() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.clickAllItems");
    }

    public void clickAbout() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.clickAbout");
    }

    public void logout() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.logout");
    }

    public void resetAppState() {
        throw new UnsupportedOperationException("TODO (Nada): implement MenuComponent.resetAppState");
    }

}
