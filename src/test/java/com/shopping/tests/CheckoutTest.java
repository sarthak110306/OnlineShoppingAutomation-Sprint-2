
package com.shopping.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    WebDriverWait wait;

    public void addProductAndCheckout() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        driver.findElement(
            By.id("add-to-cart-sauce-labs-backpack")
        ).click();

        driver.findElement(By.className("shopping_cart_link"))
              .click();

        driver.findElement(By.id("checkout")).click();
    }

    

    @Test(priority = 2)
    public void enterCustomerDetails() {

    	addProductAndCheckout();

    	driver.findElement(By.id("first-name"))
    		.sendKeys("Rahul");

    	driver.findElement(By.id("last-name"))
    		.sendKeys("Sharma");

    	driver.findElement(By.id("postal-code"))
          	.sendKeys("400001");

    	driver.findElement(By.id("continue")).click();

    // Wait until the next checkout page opens
    	wait.until(
    			ExpectedConditions.urlContains("checkout-step-two.html")
    			);

    	String title = driver.findElement(
    			By.className("title")
    			).getText();

    	Assert.assertEquals(title, "Checkout: Overview");

    	System.out.println("Customer details submitted");
    }


    @Test(priority = 3)
    public void verifyEmptyDetails() {

        addProductAndCheckout();

        driver.findElement(By.id("continue")).click();

        String error = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
            error.contains("First Name is required")
        );

        System.out.println("Empty details validation passed");
    }
}
