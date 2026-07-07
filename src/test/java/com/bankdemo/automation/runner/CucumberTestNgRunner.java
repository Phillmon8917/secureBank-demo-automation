package com.bankdemo.automation.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features",
        glue = {"com.bankdemo.automation.bdd"},
        plugin = {"pretty", "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        tags = "not @wip"
)
public class CucumberTestNgRunner extends AbstractTestNGCucumberTests {

    /** Feeds each Cucumber scenario to TestNG as a separate test, allowed to run in parallel. */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
