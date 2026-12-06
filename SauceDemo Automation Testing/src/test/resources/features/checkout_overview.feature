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


  @regression @CHKOVW-G02
  Scenario Outline: Order total for two items
    Given I am logged in as "<user>"
    And I have added the products "<products>" to the cart
    And I am on the checkout overview page
    Then the item total should be <itemTotal>
    And the tax should be <tax>
    And the order total should be <total>

    Examples:
      | tcId               | user                    | products                                                   | itemTotal | tax  | total |
      | TC-CHKOVW-002-STD  | standard_user           | Sauce Labs Backpack, Sauce Labs Bolt T-Shirt               | 45.98     | 3.68 | 49.66 |
      | TC-CHKOVW-012-VIS  | visual_user             | Sauce Labs Backpack, Sauce Labs Bolt T-Shirt               | 45.98     | 3.68 | 49.66 |
      | TC-CHKOVW-013-PERF | performance_glitch_user | Sauce Labs Bolt T-Shirt, Test.allTheThings() T-Shirt (Red) | 31.98     | 2.56 | 34.54 |

  @regression @CHKOVW-G03
  Scenario Outline: Order total for three items
    Given I am logged in as "<user>"
    And I have added the products "<products>" to the cart
    And I am on the checkout overview page
    Then the item total should be <itemTotal>
    And the tax should be <tax>
    And the order total should be <total>

    Examples:
      | tcId              | user          | products                                                        | itemTotal | tax  | total |
      | TC-CHKOVW-003-STD | standard_user | Sauce Labs Backpack, Sauce Labs Bolt T-Shirt, Sauce Labs Onesie | 53.97     | 4.32 | 58.29 |
      | TC-CHKOVW-008-ERR | error_user    | Sauce Labs Onesie, Sauce Labs Backpack, Sauce Labs Bike Light   | 47.97     | 3.84 | 51.81 |

  @regression @CHKOVW-G04
  Scenario Outline: Cancel on Checkout: Overview keeps the cart items
    Given I am logged in as "<user>"
    And I have added the products "<products>" to the cart
    And I am on the checkout overview page
    When I cancel the order from the overview
    Then I should not be on the "Checkout: Complete!" page
    And the cart badge should show 2

    Examples:
      | tcId              | user          | products                                     |
      | TC-CHKOVW-004-STD | standard_user | Sauce Labs Backpack, Sauce Labs Bolt T-Shirt |
      | TC-CHKOVW-010-ERR | error_user    | Sauce Labs Backpack, Sauce Labs Bike Light   |

  @regression @CHKOVW-G05
  Scenario: Overview data is kept after a page refresh
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bolt T-Shirt" to the cart
    And I am on the checkout overview page
    When I refresh the page
    Then I should be on the "Checkout: Overview" page
    And the overview should list the products "Sauce Labs Backpack, Sauce Labs Bolt T-Shirt"
    And the item total should be 45.98
    And the cart badge should show 2

      # TC-CHKOVW-009-ERR, BUG-CHKOVW-001
  @CHKOVW-G08 @known-bug
  Scenario: Finish completes the order for error_user
    Given I am logged in as "error_user"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light, Sauce Labs Onesie" to the cart
    And I am on the checkout overview page
    When I finish the order
    Then I should be on the "Checkout: Complete!" page
    And the order confirmation heading should be "Thank you for your order!"
