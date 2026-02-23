package org.cart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage{

    //Constructor
    public CartPage(WebDriver driver){
        super(driver);
    }

    //By Locators
    private final By searchInputLocator = By.id("twotabsearchtextbox");
    private final By searchButtonLocator = By.id("nav-search-submit-button");
    private final By resultContainerLocator = By.cssSelector(".s-main-slot");
    private final By firstProductLocator = By.xpath("(//div[@data-component-type='s-search-result']//a[contains(@class,'a-link-normal')])[1]");
    private final By robustAddToCartLocator = By.id("add-to-cart-button");
    private final By buyBoxLocator = By.id("buybox");
    private final By skipBtnLocator = By.cssSelector("#attachSiNoCoverage, #attachSiNoCoverage-announce, #siNoCoverage-announce");
    private final By cartCountLocator = By.id("nav-cart-count");
    private final By confirmationMsgLocator = By.id("NATC_SMART_WAGON_CONF_MSG_SUCCESS");
    private final By quantityDropdownLocator = By. name("quantity");
    private final By subtotalLocator = By.id("sw-subtotal");
    private final By actualPriceLocator = By.cssSelector(".ewc-unit-price");




    //methods
    public void enterProductName(String product){
        type(searchInputLocator,product);
    }

    public void clickSearchButton(){
        click(searchButtonLocator);
    }

    public String pageTitle(){
        //System.out.println("Driver status: " + driver);
        String title = driver.getTitle();
        return title;
    }

    public Boolean verifyResults(){
        return driver.findElement(resultContainerLocator).isDisplayed();
    }

    public void selectFirstProduct(){
        // Wait for the element to be present
        WebElement element = elementToBePresent(firstProductLocator);

        // Scroll to it using JavaScript , it's in the clickable area
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

        // Click on the first link
        click(firstProductLocator);
    }

    public void clickAddToCartButton() {
        // Wait for the Buy Box to be present in its DOM
        elementToBePresent(buyBoxLocator);

        // Wait for the Add to cart button to be visible
        WebElement addToCartButton = elementToBeVisible(robustAddToCartLocator);

        // Scrolling to the top often hides the button UNDER the search bar. Center is safer. Center the button
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center'});", addToCartButton);

        // Perform the click (Attempting standard first, then Actions)
        try {
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
        } catch (Exception e) {
            System.out.println("Standard click intercepted, using Actions...");
            new org.openqa.selenium.interactions.Actions(driver).moveToElement(addToCartButton).click().perform();
        }

        // Handle the specific Warranty popup  (often lead to cart empty)
        try {
            // Amazon sometimes uses an iframe or a dynamic overlay for this
            WebElement skip = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(skipBtnLocator));

            // We use JS click here
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", skip);
            System.out.println("Dismissed warranty popup.");
        } catch (Exception e) {
            System.out.println("No warranty popup detected.");
        }
    }


    public String verifyCartCount(){
        String count = getText(cartCountLocator);
        return count;
    }

    public String confirmationMessage(){
       String confMsg = getText(confirmationMsgLocator);
       return confMsg;
    }

    public void changeQuantity(String quantity){
        WebElement element = elementToBeVisible(quantityDropdownLocator);
        Select qauntityDropdown = new Select(element);
        qauntityDropdown.selectByVisibleText(quantity);
    }

    public String verifySubtotal(){
        String subtotal = getText(subtotalLocator);
        return subtotal;
    }

    public Double getUnitPrice(){
        String total = getText(actualPriceLocator);
        return Double.parseDouble(total.replaceAll("[^\\d.]", ""));
    }














}
