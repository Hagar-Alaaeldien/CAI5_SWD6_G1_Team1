package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Entry point. The default run is every stable scenario. Override with
 * mvn clean test -Dcucumber.filter.tags="@smoke"
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.saucedemo.steps", "com.saucedemo.hooks"},
        plugin = {"pretty", "html:target/cucumber-reports/report.html"},
        tags = "@regression and not @known-bug")
public class TestRunner extends AbstractTestNGCucumberTests {
}
