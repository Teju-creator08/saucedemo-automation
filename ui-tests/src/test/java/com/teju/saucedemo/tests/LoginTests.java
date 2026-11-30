package com.teju.saucedemo.tests;

import com.teju.framework.config.ConfigReader;
import com.teju.framework.utils.CsvReader;
import com.teju.saucedemo.pages.InventoryPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return CsvReader.read("testdata/invalid-logins.csv");
    }

    @Test(description = "A valid user reaches the products page")
    public void standardUserCanLogIn() {
        InventoryPage inventory = loginAsStandardUser();
        Assert.assertTrue(inventory.isLoaded(), "Products page should be open");
        Assert.assertTrue(inventory.currentUrl().contains("inventory.html"));
    }

  

    @Test(description = "The locked out user is blocked with a clear message")
    public void lockedOutUserSeesError() {
        loginPage.submitExpectingFailure(ConfigReader.get("user.locked"), ConfigReader.get("password"));
        Assert.assertEquals(loginPage.errorText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(dataProvider = "invalidLogins", description = "Wrong or missing credentials show the right error (data from CSV)")
    public void invalidLoginShowsError(String description, String username, String password, String expectedError) {
        loginPage.submitExpectingFailure(username, password);
        Assert.assertTrue(loginPage.isErrorShown(), "Error should be visible for: " + description);
        Assert.assertEquals(loginPage.errorText(), expectedError);
    }

}
