package com.framework.tests;

import com.framework.base.BaseTest;
import com.framework.pages.InventoryPage;
import com.framework.pages.LoginPage;
import com.framework.utils.ConfigReader;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void loginBeforeTest() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.open(ConfigReader.get("base.url"))
                .login(ConfigReader.get("valid.username"), ConfigReader.get("valid.password"));
    }

    @Test(description = "Add single item to cart")
    @Description("Login, add Backpack, verify cart count = 1")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddSingleItemToCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());

        Assert.assertTrue(inventoryPage.isOnInventoryPage(), "Not on Inventory page!");

        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartCount(), "1", "Cart count should be 1");
    }

    @Test(description = "Add two items to cart")
    public void testAddTwoItemsToCart() {
        InventoryPage inventoryPage = new InventoryPage(getDriver());

        inventoryPage.addBackpackToCart()
                .addBikeLightToCart();
        inventoryPage.waitForCartCount("2");
        Assert.assertEquals(inventoryPage.getCartCount(), "2", "Cart count should be 2");
    }
}