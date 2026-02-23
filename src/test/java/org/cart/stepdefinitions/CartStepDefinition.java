package org.cart.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.cart.pages.CartPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static org.cart.stepdefinitions.Hooks.driver;

public class CartStepDefinition {
    private CartPage cartPage;

    @Given("I am on the Amazon Homepage")
    public void i_am_on_the_amazon_homepage() {
        // Write code here that turns the phrase above into concrete actions
        WebDriver driver = Hooks.getDriver();
        this.cartPage = new CartPage(driver);

        driver.get("https://www.amazon.in/");
    }

    @When("I search for product {string} in the search bar")
    public void i_search_for_product_in_the_search_bar(String product) {
        // Write code here that turns the phrase above into concrete actions
        cartPage.enterProductName(product);
    }

    @When("I click on the search button")
    public void i_click_on_the_search_button() {
        // Write code here that turns the phrase above into concrete actions
        cartPage.clickSearchButton();
    }

    @Then("the page title should contain product name {string}")
    public void the_page_title_should_contain_product_name(String product) {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertTrue(cartPage.pageTitle().contains(product));
    }

    @Then("the results should be displayed")
    public void the_results_should_be_displayed() {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertEquals(cartPage.verifyResults(),true);
    }

    @Given("I select the first product from the results")
    public void i_select_the_first_product_from_the_results() {
        // Write code here that turns the phrase above into concrete actions
        String originalWindow = driver.getWindowHandle();
        cartPage.selectFirstProduct();

        // Wait for the new window/tab to open
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.numberOfWindowsToBe(2));

        // Switch to the new window
        for (String windowHandle : driver.getWindowHandles()) {
            if (!originalWindow.contentEquals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                System.out.println(driver.getCurrentUrl());
                break;
            }
        }
    }

    @When("I click on Add to cart button")
    public void i_click_on_add_to_cart_button() {
        // Write code here that turns the phrase above into concrete actions
        // Wait for the URL to change before clicking "Add to Cart"
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until((ExpectedConditions.urlContains("/dp/")));
        cartPage.clickAddToCartButton();
    }

    @Then("the cart count should increase to one {string}")
    public void the_cart_count_should_increase_to_one(String cartCount) {
        // Write code here that turns the phrase above into concrete actions
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until((ExpectedConditions.urlContains("amazon.in/cart/smart-wagon")));

        Assert.assertEquals(cartPage.verifyCartCount(),cartCount);
    }

    @Then("the confirmation message {string} should be visible.")
    public void the_confirmation_message_should_be_visible(String confMsg) {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertEquals(cartPage.confirmationMessage(),confMsg);
    }

    @When("I change the quantity of the item to {string}")
    public void i_change_the_quantity_of_the_item_to(String quantity) {
        // Write code here that turns the phrase above into concrete actions
        cartPage.changeQuantity(quantity);
    }

    @Then("the cart count should be updated to {string}")
    public void the_cart_count_should_be_updated_to(String quantity) {
        // Write code here that turns the phrase above into concrete actions
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until((ExpectedConditions.urlContains("amazon.in/cart/smart-wagon")));

        Assert.assertEquals(cartPage.verifyCartCount(),quantity);
    }


    @Then("the subtotal should reflect the price for {string} items")
    public void the_subtotal_should_reflect_the_price_for_items(String quantity) {
        // Write code here that turns the phrase above into concrete actions
        int quantityValue = Integer.parseInt(quantity);
        Double unitPrice = cartPage.getUnitPrice();
        Double expectedSubtotal = quantityValue * unitPrice;

        Double actualSubtotal = Double.parseDouble(cartPage.verifySubtotal().replaceAll("[^\\d.]", ""))/100.0;

        Assert.assertEquals(actualSubtotal,expectedSubtotal,0.01);
    }







}