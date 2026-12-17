package com.shopping.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

import java.time.Duration;

public class BaseTest {

    public static WebDriver driver;

    @BeforeSuite
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://www.saucedemo.com/");

        System.out.println("Shopping website opened");
    }

    @AfterSuite
    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println("Browser closed");
        }
    }
}