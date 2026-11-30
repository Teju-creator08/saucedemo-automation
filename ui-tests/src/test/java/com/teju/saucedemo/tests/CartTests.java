package com.teju.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.teju.saucedemo.pages.InventoryPage;

public class CartTests extends BaseTest {

    @Test(description = "Adding one item shows badge 1 and turns the button into Remove")
    public void addSingleItemShowsBadge() {
        InventoryPage inventory = loginAsStandardUser().addToCart(BACKPACK);
        Assert.assertEquals(inventory.cartBadgeCount(), 1);
        Assert.assertTrue(inventory.isRemoveButtonShown(BACKPACK));
    }

    @Test(description = "Adding three items shows badge 3")
    public void addMultipleItemsUpdatesBadge() {
        InventoryPage inventory = loginAsStandardUser()
                .addToCart(BACKPACK).addToCart(BIKE_LIGHT).addToCart(ONESIE);
        Assert.assertEquals(inventory.cartBadgeCount(), 3);
    }

    @Test(description = "Removing the item from the products page clears the badge")
    public void removeItemFromInventoryClearsBadge() {
        InventoryPage inventory = loginAsStandardUser().addToCart(BACKPACK).removeFromCart(BACKPACK);
        Assert.assertEquals(inventory.cartBadgeCount(), 0);
        Assert.assertTrue(inventory.isAddButtonShown(BACKPACK));
    }

}
