package org.cart.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

    public class Hooks {
        protected static WebDriver driver;

        @Before
        public void setup() {
            // Initialize the driver
            driver = new ChromeDriver();
            driver.manage().window().maximize();
        }

        @After
        public void tearDown() {
            if (driver != null) {
                driver.quit();
            }
        }

        // This static method allows your Step Definition classes to "grab" the driver
        public static WebDriver getDriver() {
            return driver;
        }
    }

