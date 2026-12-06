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

  @regression @CART-ADD-THREE
  Scenario: Adding three items to the cart
    Given I am logged in as "standard_user"
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bolt T-Shirt" to the cart
    And I add "Sauce Labs Onesie" to the cart
    Then the product button for "Sauce Labs Backpack" should show "Remove"
    And the product button for "Sauce Labs Bolt T-Shirt" should show "Remove"
    And the product button for "Sauce Labs Onesie" should show "Remove"
    And the cart badge should show 3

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
  Scenario: Continue Shopping keeps the cart items
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bolt T-Shirt" to the cart
    And I open the cart
    When I click Continue Shopping
    Then I should be on the "Products" page
    And the product button for "Sauce Labs Backpack" should show "Remove"
    And the product button for "Sauce Labs Bolt T-Shirt" should show "Remove"
    And the cart badge should show 2

  @regression @CART-PRICES
  Scenario Outline: Cart shows the correct price for each item
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light, Sauce Labs Onesie" to the cart
    And I open the cart
    Then the cart price of "Sauce Labs Backpack" should be 29.99
    And the cart price of "Sauce Labs Bike Light" should be 9.99
    And the cart price of "Sauce Labs Onesie" should be 7.99

    Examples:
      | tcId            | user        |
      | TC-CART-020-VIS | visual_user |

  @regression @CART-DISPLAY-ITEMS
  Scenario Outline: Cart page displays the added items
    Given I am logged in as "<user>"
    And I have added the products "<products>" to the cart
    When I open the cart
    Then the cart should list the products "<products>" each with quantity 1 and the correct price

    Examples:
      | tcId             | user                    | products                                                        |
      | TC-CART-002-STD  | standard_user           | Sauce Labs Backpack                                             |
      | TC-CART-005-STD  | standard_user           | Sauce Labs Backpack, Sauce Labs Bolt T-Shirt, Sauce Labs Onesie |
      | TC-CART-018-PRB  | problem_user            | Sauce Labs Backpack, Sauce Labs Bike Light                      |
      | TC-CART-024-PERF | performance_glitch_user | Sauce Labs Bolt T-Shirt, Test.allTheThings() T-Shirt (Red)      |


  @regression @CART-REMOVE-FROM-PRODUCTS
  Scenario Outline: Removing an item from the Products page
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    When I remove "Sauce Labs Backpack" from the cart on the products page
    Then the product button for "Sauce Labs Backpack" should show "Add to cart"
    And the cart badge should not be displayed

    Examples:
      | tcId            | user          |
      | TC-CART-008-STD | standard_user |

    @known-bug
    Examples:
      | tcId            | user         |
      | TC-CART-012-ERR | error_user   |
      | TC-CART-015-PRB | problem_user |


  @regression @CART-ADD-ALL-SIX
  Scenario Outline: All six products can be added to the cart
    Given I am logged in as "<user>"
    When I add every product to the cart one by one
    Then the cart badge should show 6

    Examples:
      | tcId             | user                    |
      | TC-CART-023-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId            | user         |
      | TC-CART-011-ERR | error_user   |
      | TC-CART-014-PRB | problem_user |

  @regression @CART-DETAILS-ADD-REMOVE
  Scenario Outline: Removing an item from the Product Details Page
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light, Sauce Labs Bolt T-Shirt, Sauce Labs Fleece Jacket" to the cart
    When I open the details page of "<product>"
    And I remove the product from the cart from the details page
    Then the details page button should show "Add to cart"
    And the cart badge should show 3

    Examples:
      | tcId            | user         | product                  |
      | TC-CART-021-VIS | visual_user  | Sauce Labs Fleece Jacket |

    @known-bug
    Examples:
      | tcId            | user         | product                  |
      | TC-CART-016-PRB | problem_user | Sauce Labs Fleece Jacket |
      | TC-CART-017-PRB | problem_user | Sauce Labs Backpack      |


  # TC-CART-010-STD, BUG-CART-004
  @CART-EMPTY-CHECKOUT-BLOCKED @known-bug
  Scenario: Checkout is blocked when the cart is empty
    Given I am logged in as "standard_user"
    When I open the cart
    And I proceed to checkout
    Then I should be on the "Your Cart" page

