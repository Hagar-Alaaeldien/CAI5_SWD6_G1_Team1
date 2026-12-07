package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.saucedemo.steps", "com.saucedemo.hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/checkout-info-report.html"
    },
        tags = "@checkout-info")
public class CheckoutInformationTestRunner extends AbstractTestNGCucumberTests {
}
