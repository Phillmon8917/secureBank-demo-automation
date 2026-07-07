package com.bankdemo.automation.bdd.hooks;

import com.bankdemo.automation.auth.AuthProfiles;
import com.bankdemo.automation.config.TestConfig;
import com.bankdemo.automation.pages.LoginPage;
import io.cucumber.java.Before;
import io.github.phillmon.selenium.auth.SharedAuthState;
import org.springframework.beans.factory.annotation.Autowired;

public class AuthHooks extends BaseHooks {

    @Autowired
    private LoginPage loginPage;

    /** Logs in as admin before any scenario tagged @admin. Reuses an earlier admin login if one is already cached. */
    @Before(value = "@admin", order = 1)
    public void loginAsAdmin() {
        login(AuthProfiles.ADMIN);
    }

    /** Logs in as viewer before any scenario tagged @viewer. Reuses an earlier viewer login if one is already cached. */
    @Before(value = "@viewer", order = 1)
    public void loginAsViewer() {
        login(AuthProfiles.VIEWER);
    }

    /** Logs in as the given profile, or reuses a cached login for that profile if one already exists. */
    private void login(String profile) {
        SharedAuthState.ensureAuthenticated(profile, driver, AuthProfiles.landingUrl(), () -> {
            loginPage.navigateTo(TestConfig.baseUrl());
            loginPage.login(AuthProfiles.requestFor(profile));
        });
    }
}
