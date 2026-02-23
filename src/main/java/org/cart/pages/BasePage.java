package org.cart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

        protected WebDriver driver;
        protected WebDriverWait wait;

        public BasePage(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }

        // A "Safe Click" method that waits for visibility and click ability
        protected void click(By locator) {
            wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        }

        // A "Safe Type" method
        protected void type(By locator, String text) {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
        }

        //A safe getText method
        protected String getText(By locator) {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.getText();
    }

        //A method to wait for element to be visible
        protected WebElement elementToBeVisible(By locator){
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element;
        }

        // A method to check element is present in its DOM
       protected WebElement elementToBePresent(By locator){
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return element;
    }


    }

