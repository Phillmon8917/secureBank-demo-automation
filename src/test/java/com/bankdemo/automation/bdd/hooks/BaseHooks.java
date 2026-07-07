package com.bankdemo.automation.bdd.hooks;

import io.github.phillmon.selenium.base.PageModularOptions;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseHooks {

    @Autowired
    protected WebDriver driver;

    /** Clears any soft-assert failures left over from an earlier scenario on this thread. */
    protected void resetSoftAssert() {
        PageModularOptions.resetCurrentThreadSoftAssert();
    }
}
