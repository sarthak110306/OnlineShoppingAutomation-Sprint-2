
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    WebDriverWait wait;

    public void completeCheckout() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        // Add product
        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        // Open cart
        driver.findElement(By.className("shopping_cart_link"))
              .click();

        // Checkout
        driver.findElement(By.id("checkout")).click();

        // Customer details
        driver.findElement(By.id("first-name"))
              .sendKeys("Rahul");

        driver.findElement(By.id("last-name"))
              .sendKeys("Sharma");

        driver.findElement(By.id("postal-code"))
              .sendKeys("400001");

        driver.findElement(By.id("continue")).click();

        wait.until(
            ExpectedConditions.urlContains("checkout-step-two.html")
        );
    }

    @Test(priority = 1)
    public void verifyCheckoutOverview() {

        completeCheckout();

        String title = driver.findElement(
            By.className("title")
        ).getText();

        Assert.assertEquals(title, "Checkout: Overview");

        System.out.println("Checkout overview verified");
    }

    @Test(priority = 2)
    public void verifyOrderProduct() {

        completeCheckout();

        String product = driver.findElement(
            By.className("inventory_item_name")
        ).getText();

        Assert.assertEquals(product, "Sauce Labs Backpack");

        System.out.println("Order product verified");
    }

    @Test(priority = 3)
    public void finishOrder() {

        completeCheckout();

        driver.findElement(By.id("finish")).click();

        String message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.className("complete-header")
            )
        ).getText();

        Assert.assertEquals(message, "Thank you for your order!");

        System.out.println("Order placed successfully");
    }

    @Test(priority = 4)
    public void verifyProductPrice() {

        completeCheckout();

        String price = driver.findElement(
            By.className("inventory_item_price")
        ).getText();

        Assert.assertEquals(price, "$29.99");

        System.out.println("Product price verified: " + price);
    }

    @Test(priority = 5)
    public void verifyPaymentInformation() {

        completeCheckout();

        String payment = driver.findElement(
            By.className("summary_value_label")
        ).getText();

        Assert.assertTrue(
            payment.contains("SauceCard"),
            "Payment information not displayed"
        );

        System.out.println("Payment information verified");
    }

    @Test(priority = 6)
    public void verifyShippingInformation() {

        completeCheckout();

        String shipping = driver.findElement(
            By.xpath("//*[contains(text(),'Shipping Information')]")
        ).getText();

        Assert.assertTrue(
            shipping.contains("Shipping Information"),
            "Shipping information not displayed"
        );

        System.out.println("Shipping information verified");
    }}
