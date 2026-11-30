package com.teju.saucedemo.tests;

import com.teju.saucedemo.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SessionTests extends BaseTest {

    @Test(description = "Logout from the menu returns to the login page")
    public void logoutReturnsToLoginPage() {
        LoginPage login = loginAsStandardUser().menu().logout();
        Assert.assertTrue(login.isLoginFormShown());
    }


}
