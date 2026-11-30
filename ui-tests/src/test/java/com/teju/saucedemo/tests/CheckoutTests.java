package com.teju.saucedemo.tests;

import com.teju.framework.utils.CsvReader;
import com.teju.saucedemo.pages.CheckoutCompletePage;
import com.teju.saucedemo.pages.CheckoutInfoPage;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class CheckoutTests extends BaseTest {

    @DataProvider(name = "checkoutValidation")
    public Object[][] checkoutValidation() {
        return CsvReader.read("testdata/checkout-validation.csv");
    }

    private CheckoutInfoPage goToCheckoutWithBackpack() {
        return loginAsStandardUser().addToCart(BACKPACK).openCart().checkout();
    }

    @Test(description = "Full purchase from login to the thank you page")
    public void fullPurchaseEndToEnd() {
        CheckoutCompletePage complete = goToCheckoutWithBackpack()
                .fillForm("tejaswi", "lokhande", "992365")
                .continueToOverview()
                .finish();
        Assert.assertEquals(complete.title(), "Checkout: Complete!");
        Assert.assertEquals(complete.confirmationHeader(), "Thank you for your order!");
    }

    @Test(dataProvider = "checkoutValidation", description = "Missing form fields show the right error (data from CSV)")
    public void checkoutFormValidation(String description, String first, String last, String zip, String expectedError) {
        CheckoutInfoPage form = goToCheckoutWithBackpack().fillForm(first, last, zip).continueExpectingError();
        Assert.assertEquals(form.errorText(), expectedError, description);
    }

}
