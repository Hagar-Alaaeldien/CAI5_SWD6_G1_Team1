@cart
Feature: Shopping cart

  # Owner: Esraa. Scenarios come from the Triage sheet (filter Automation Owner = Esraa).
  # Every scenario needs: @regression (or @known-bug), its scenario-group tag, and a tcId column in Examples.
  @regression @CART-ADD-ONE
  Scenario: Adding one item to the cart
    Given I am logged in as "standard_user"
    When I add "Sauce Labs Backpack" to the cart
    Then the product button for "Sauce Labs Backpack" should show "Remove"
    And the cart badge should show 1

  @regression @CART-REMOVE-ALL
  Scenario: Removing all items from the cart
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack" to the cart
    And I have added the products "Sauce Labs Bolt T-Shirt" to the cart
    And I open the cart
    When I remove "Sauce Labs Backpack" from the cart page
    And I remove "Sauce Labs Bolt T-Shirt" from the cart page
    Then the cart should be empty
    And the cart badge should not be displayed
    
  @regression @CART-REMOVE-FROM-CART-PAGE
  Scenario Outline: Removing one item from a cart with three items
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light, Sauce Labs Onesie" to the cart
    And I open the cart
    When I remove "Sauce Labs Backpack" from the cart page
    Then the cart should contain "Sauce Labs Bike Light"
    And the cart should contain "Sauce Labs Onesie"
    And the cart should not contain "Sauce Labs Backpack"
    And the cart badge should show 2

    Examples:
        | tcId            | user          |
        | TC-CART-006-STD | standard_user |
        | TC-CART-013-ERR | error_user    |
        | TC-CART-019-PRB | problem_user  |

  @regression @CART-CONTINUE-SHOPPING
  Scenario: Continue Shopping returns to the products page and keeps the cart
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack" to the cart
    And I open the cart
    When I click Continue Shopping
    Then I should be on the "Products" page
    And the cart badge should show 1

  @regression @CART-PROCEED-TO-CHECKOUT
   Scenario: Proceed to Checkout continue to the checkout page
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack" to the cart
    And I open the cart
    When I proceed to checkout
    Then I should be on the "Checkout" page
     