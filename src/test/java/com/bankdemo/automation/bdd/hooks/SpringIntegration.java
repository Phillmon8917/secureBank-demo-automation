package com.bankdemo.automation.bdd.hooks;

import com.bankdemo.automation.bdd.context.ScenarioContextConfig;
import com.bankdemo.automation.config.AppContextConfig;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.test.context.ContextConfiguration;

@CucumberContextConfiguration
@ContextConfiguration(classes = {AppContextConfig.class, ScenarioContextConfig.class})
public class SpringIntegration {
}
