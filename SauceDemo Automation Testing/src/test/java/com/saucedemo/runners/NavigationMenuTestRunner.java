package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.saucedemo.steps", "com.saucedemo.hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/nav-menu-report.html"
    },
    tags = "@nav-menu"
)
public class NavigationMenuTestRunner extends AbstractTestNGCucumberTests {
}
