package com.shopping.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    public void login() {

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
              .click();
    }

    @Test(priority = 1)
    public void verifyProductPage() {

        login();

        String title = driver.findElement(
            By.className("title")
        ).getText();

        Assert.assertEquals(title, "Products");

        System.out.println("Product page verified");
    }

    @Test(priority = 2)
    public void verifyProductsDisplayed() {

        login();

        int count = driver.findElements(
            By.className("inventory_item")
        ).size();

        Assert.assertTrue(
            count > 0,
            "Products not displayed"
        );

        System.out.println("Total Products: " + count);
    }

    @Test(priority = 3)
    public void addProductToCart() {

        login();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        String cartCount = driver.findElement(
            By.className("shopping_cart_badge")
        ).getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("Product added to cart");
    }
}