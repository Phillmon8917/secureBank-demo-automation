package com.bankdemo.automation.bdd.context;

import io.cucumber.spring.ScenarioScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ScenarioContextConfig {

    /** Creates a fresh scenario context for each test scenario. */
    @Bean
    @ScenarioScope
    public ScenarioContext scenarioContext() {
        return new ScenarioContext();
    }
}
