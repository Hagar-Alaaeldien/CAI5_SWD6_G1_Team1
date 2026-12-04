package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"com.saucedemo.steps", "com.saucedemo.hooks"},
    plugin = {
        "pretty",
        "html:target/cucumber-reports/sorting-report.html"
    },
    tags = "@inventory and @sorting"
)
public class SortingTestRunner extends AbstractTestNGCucumberTests {
}
