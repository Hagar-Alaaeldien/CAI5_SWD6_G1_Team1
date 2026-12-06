@checkout-overview
Feature: Checkout overview

  # Owner: Esraa. Scenarios come from the Triage sheet (filter Automation Owner = Esraa).
  # Every scenario needs: @regression (or @known-bug), its scenario-group tag, and a tcId column in Examples.
  @regression @CHKOVW-G01
  Scenario Outline: Order total for one item
    Given I am logged in as "<user>"
    And I have added the products "<products>" to the cart
    And I am on the checkout overview page
    Then the item total should be <itemTotal>
    And the tax should be <tax>
    And the order total should be <total>

    Examples:
      | tcId              | user          | products              | itemTotal | tax  | total |
      | TC-CHKOVW-001-STD | standard_user | Sauce Labs Backpack   | 29.99     | 2.40 | 32.39 |
      | TC-CHKOVW-011-VIS | visual_user   | Sauce Labs Bike Light | 9.99      | 0.80 | 10.79 |