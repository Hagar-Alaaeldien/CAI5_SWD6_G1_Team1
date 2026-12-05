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

     