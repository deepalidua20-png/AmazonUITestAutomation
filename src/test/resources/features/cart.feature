Feature: Amazon Cart Management

  Background:
    Given I am on the Amazon Homepage
    When  I search for product "Bed" in the search bar
    And I click on the search button
    Then the page title should contain product name "Bed"
    And the results should be displayed


  Scenario: Add an item to the shopping cart
    Given I select the first product from the results
    When I click on Add to cart button
    Then the cart count should increase to one "1"
    And the confirmation message "Added to cart" should be visible.


  Scenario Outline: Update and Validate the product quantity  from the cart page
    Given I select the first product from the results
    When I change the quantity of the item to "<Quantity>"
    And  I click on Add to cart button
    Then the cart count should be updated to "<Quantity>"
    And the subtotal should reflect the price for "<Quantity>" items

  Examples:
    | Quantity |
    | 2        |
    | 4        |
    | 1        |

