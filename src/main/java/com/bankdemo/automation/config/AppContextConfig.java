package com.bankdemo.automation.config;

import com.bankdemo.automation.driver.BrowserType;
import com.bankdemo.automation.driver.DriverFactory;
import com.bankdemo.automation.pages.AccountsPage;
import com.bankdemo.automation.pages.DashboardPage;
import com.bankdemo.automation.pages.LoginPage;
import com.bankdemo.automation.pages.TransactionsPage;
import io.cucumber.spring.ScenarioScope;
import org.openqa.selenium.WebDriver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ScopedProxyMode;

@Configuration
public class AppContextConfig {

    /** Creates one browser session per test scenario and closes it when the scenario ends. */
    @Bean(destroyMethod = "quit")
    @ScenarioScope(proxyMode = ScopedProxyMode.NO)
    public WebDriver webDriver() {
        return DriverFactory.create(BrowserType.fromString(TestConfig.browser()), TestConfig.headless());
    }

    /** Creates the login page object for the current scenario. */
    @Bean
    @ScenarioScope
    public LoginPage loginPage(WebDriver webDriver) {
        return new LoginPage(webDriver);
    }

    /** Creates the dashboard page object for the current scenario. */
    @Bean
    @ScenarioScope
    public DashboardPage dashboardPage(WebDriver webDriver) {
        return new DashboardPage(webDriver);
    }

    /** Creates the accounts page object for the current scenario. */
    @Bean
    @ScenarioScope
    public AccountsPage accountsPage(WebDriver webDriver) {
        return new AccountsPage(webDriver);
    }

    /** Creates the transactions page object for the current scenario. */
    @Bean
    @ScenarioScope
    public TransactionsPage transactionsPage(WebDriver webDriver) {
        return new TransactionsPage(webDriver);
    }
}
