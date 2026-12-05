@inventory
Feature: Product inventory

  @regression @smoke @INV-G01
  Scenario Outline: Inventory page access and initial rendering
    Given I am logged in as "<user>"
    Then I should be on the "Products" page
    And the sort control should be displayed
    And the products page should show 6 products

    Examples:
      | tcId            | user                    |
      | TC-INV-001-STD  | standard_user           |
      | TC-INV-001-PRB  | problem_user            |
      | TC-INV-001-PERF | performance_glitch_user |
      | TC-INV-001-ERR  | error_user              |

    @known-bug
    Examples:
      | tcId           | user        |
      | TC-INV-001-VIS | visual_user |

  @regression @smoke @INV-G02
  Scenario Outline: Inventory contains exactly six unique products
    Given I am logged in as "<user>"
    Then the products page should show 6 unique products

    Examples:
      | tcId            | user                    |
      | TC-INV-002-STD  | standard_user           |
      | TC-INV-002-PRB  | problem_user            |
      | TC-INV-002-PERF | performance_glitch_user |
      | TC-INV-002-ERR  | error_user              |
      | TC-INV-002-VIS  | visual_user             |

  @regression @INV-G03
  Scenario Outline: All inventory product names are correct
    Given I am logged in as "<user>"
    Then each of these product names should appear exactly once:
      | Sauce Labs Backpack               |
      | Sauce Labs Bike Light             |
      | Sauce Labs Bolt T-Shirt           |
      | Sauce Labs Fleece Jacket          |
      | Sauce Labs Onesie                 |
      | Test.allTheThings() T-Shirt (Red) |

    Examples:
      | tcId            | user                    |
      | TC-INV-003-STD  | standard_user           |
      | TC-INV-003-PRB  | problem_user            |
      | TC-INV-003-PERF | performance_glitch_user |
      | TC-INV-003-ERR  | error_user              |
      | TC-INV-003-VIS  | visual_user             |

  @regression @INV-G04
  Scenario Outline: All inventory product descriptions are correct
    Given I am logged in as "<user>"
    Then every product should have a non-empty description
    And each product description should match its details page

    Examples:
      | tcId            | user                    |
      | TC-INV-004-STD  | standard_user           |
      | TC-INV-004-PRB  | problem_user            |
      | TC-INV-004-PERF | performance_glitch_user |
      | TC-INV-004-ERR  | error_user              |
      | TC-INV-004-VIS  | visual_user             |

  @regression @smoke @INV-G06
  Scenario Outline: All inventory prices are correct and formatted
    Given I am logged in as "<user>"
    Then the products should have these prices:
      | Sauce Labs Backpack               | 29.99 |
      | Sauce Labs Bike Light             | 9.99  |
      | Sauce Labs Bolt T-Shirt           | 15.99 |
      | Sauce Labs Fleece Jacket          | 49.99 |
      | Sauce Labs Onesie                 | 7.99  |
      | Test.allTheThings() T-Shirt (Red) | 15.99 |
    And every price should show a dollar sign and two decimals

    Examples:
      | tcId            | user                    |
      | TC-INV-006-STD  | standard_user           |
      | TC-INV-006-PRB  | problem_user            |
      | TC-INV-006-PERF | performance_glitch_user |
      | TC-INV-006-ERR  | error_user              |

    @known-bug
    Examples:
      | tcId           | user        |
      | TC-INV-006-VIS | visual_user |

  @regression @INV-G07
  Scenario Outline: Default inventory sort order is Name (A to Z)
    Given I am logged in as "<user>"
    Then the selected sort option should be "Name (A to Z)"
    And the product names should be in ascending order

    Examples:
      | tcId            | user                    |
      | TC-INV-007-STD  | standard_user           |
      | TC-INV-007-PRB  | problem_user            |
      | TC-INV-007-PERF | performance_glitch_user |
      | TC-INV-007-ERR  | error_user              |
      | TC-INV-007-VIS  | visual_user             |

  @regression @smoke @INV-G14
  Scenario Outline: Open each product details page from its name
    Given I am logged in as "<user>"
    When I open every product's details page by its name
    Then each details page should show the product that was selected

    Examples:
      | tcId            | user                    |
      | TC-INV-014-STD  | standard_user           |
      | TC-INV-014-PERF | performance_glitch_user |
      | TC-INV-014-ERR  | error_user              |
      | TC-INV-014-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-014-PRB | problem_user |

  @regression @INV-G15
  Scenario Outline: Open product details by selecting its image
    Given I am logged in as "<user>"
    When I open every product's details page by its image
    Then each details page should show the product that was selected

    Examples:
      | tcId            | user                    |
      | TC-INV-015-STD  | standard_user           |
      | TC-INV-015-PERF | performance_glitch_user |
      | TC-INV-015-ERR  | error_user              |
      | TC-INV-015-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-015-PRB | problem_user |

  @regression @smoke @INV-G16
  Scenario Outline: Details page contains complete product information
    Given I am logged in as "<user>"
    When I open every product's details page by its name
    Then every details page should show a name, a non-empty description, a loaded image and the correct price

    Examples:
      | tcId            | user                    |
      | TC-INV-016-STD  | standard_user           |
      | TC-INV-016-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-016-PRB | problem_user |
      | TC-INV-016-ERR | error_user   |
      | TC-INV-016-VIS | visual_user  |

  @regression @smoke @INV-G17
  Scenario Outline: Inventory and details data are consistent
    Given I am logged in as "<user>"
    When I open every product's details page by its name
    Then every details page should match its inventory card in name, description, image and price

    Examples:
      | tcId            | user                    |
      | TC-INV-017-STD  | standard_user           |
      | TC-INV-017-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-017-PRB | problem_user |
      | TC-INV-017-ERR | error_user   |
      | TC-INV-017-VIS | visual_user  |

  @regression @INV-G18
  Scenario Outline: Return to inventory using Back to Products
    Given I am logged in as "<user>"
    When I open the details page of "Sauce Labs Backpack"
    And I go back to the products page from the details page
    Then I should be on the "Products" page
    And the products page should show 6 products

    Examples:
      | tcId            | user                    |
      | TC-INV-018-STD  | standard_user           |
      | TC-INV-018-PRB  | problem_user            |
      | TC-INV-018-PERF | performance_glitch_user |
      | TC-INV-018-ERR  | error_user              |
      | TC-INV-018-VIS  | visual_user             |

  @regression @browser-history @INV-G19
  Scenario Outline: Browser Back from product details returns to inventory
    Given I am logged in as "<user>"
    When I open the details page of "Sauce Labs Backpack"
    And I go back in the browser
    Then I should be on the "Products" page
    And the products page should show 6 products

    Examples:
      | tcId            | user                    |
      | TC-INV-019-STD  | standard_user           |
      | TC-INV-019-PRB  | problem_user            |
      | TC-INV-019-PERF | performance_glitch_user |
      | TC-INV-019-ERR  | error_user              |
      | TC-INV-019-VIS  | visual_user             |

  @regression @smoke @INV-G20
  Scenario Outline: Add each product to the cart from inventory
    Given I am logged in as "<user>"
    When I add every product to the cart one by one
    Then every product button should show "Remove"
    And the cart badge should show 6

    Examples:
      | tcId            | user                    |
      | TC-INV-020-STD  | standard_user           |
      | TC-INV-020-PERF | performance_glitch_user |
      | TC-INV-020-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-020-PRB | problem_user |
      | TC-INV-020-ERR | error_user   |

  @regression @smoke @INV-G21
  Scenario Outline: Remove each product from the cart from inventory
    Given I am logged in as "<user>"
    And I have added every product to the cart
    When I remove every product from the cart on the products page
    Then every product button should show "Add to cart"
    And the cart badge should not be displayed

    Examples:
      | tcId            | user                    |
      | TC-INV-021-STD  | standard_user           |
      | TC-INV-021-PERF | performance_glitch_user |
      | TC-INV-021-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-021-PRB | problem_user |
      | TC-INV-021-ERR | error_user   |

  @regression @INV-G22
  Scenario Outline: Add and remove a product from its details page
    Given I am logged in as "<user>"
    When I open the details page of "Sauce Labs Backpack"
    And I add the product to the cart from the details page
    Then the details page button should show "Remove"
    And the cart badge should show 1
    When I remove the product from the cart from the details page
    Then the details page button should show "Add to cart"
    And the cart badge should not be displayed

    Examples:
      | tcId            | user                    |
      | TC-INV-022-STD  | standard_user           |
      | TC-INV-022-PERF | performance_glitch_user |
      | TC-INV-022-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-022-PRB | problem_user |
      | TC-INV-022-ERR | error_user   |

  @regression @smoke @INV-G23
  Scenario Outline: Cart state is consistent between inventory and details
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    When I open the details page of "Sauce Labs Backpack"
    Then the details page button should show "Remove"
    When I open the details page of "Sauce Labs Bike Light"
    And I add the product to the cart from the details page
    And I go back to the products page from the details page
    Then the product button for "Sauce Labs Backpack" should show "Remove"
    And the product button for "Sauce Labs Bike Light" should show "Remove"
    And the cart badge should show 2

    Examples:
      | tcId            | user                    |
      | TC-INV-023-STD  | standard_user           |
      | TC-INV-023-PERF | performance_glitch_user |
      | TC-INV-023-ERR  | error_user              |
      | TC-INV-023-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-023-PRB | problem_user |

  @regression @smoke @INV-G24
  Scenario Outline: Inventory price matches cart price
    Given I am logged in as "<user>"
    And I have recorded the price of every product
    And I have added every product to the cart
    When I open the cart
    Then the cart price of each item should match its recorded price

    Examples:
      | tcId            | user                    |
      | TC-INV-024-STD  | standard_user           |
      | TC-INV-024-PERF | performance_glitch_user |
      | TC-INV-024-ERR  | error_user              |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-024-PRB | problem_user |
      | TC-INV-024-VIS | visual_user  |

  @regression @INV-G25
  Scenario Outline: Inventory stays complete after cart operations and sorting
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light" to the cart
    When I sort the products by "Price (low to high)"
    And I open the details page of "Sauce Labs Onesie"
    And I go back to the products page from the details page
    Then the products page should show 6 products
    And the cart badge should show 2

    Examples:
      | tcId            | user                    |
      | TC-INV-025-STD  | standard_user           |
      | TC-INV-025-PERF | performance_glitch_user |
      | TC-INV-025-ERR  | error_user              |
      | TC-INV-025-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-025-PRB | problem_user |

  @regression @INV-G26
  Scenario Outline: Inventory is correct after a browser refresh
    Given I am logged in as "<user>"
    And I have recorded the product names and prices
    When I refresh the page
    Then the products page should show 6 products
    And the product names and prices should match the recorded ones

    Examples:
      | tcId            | user                    |
      | TC-INV-026-STD  | standard_user           |
      | TC-INV-026-PRB  | problem_user            |
      | TC-INV-026-PERF | performance_glitch_user |
      | TC-INV-026-ERR  | error_user              |
      | TC-INV-026-VIS  | visual_user             |

  @regression @INV-G29
  Scenario Outline: Reset App State restores inventory and cart state
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light" to the cart
    When I reset the app state
    Then the cart badge should not be displayed
    And every product button should show "Add to cart"

    Examples:
      | tcId           | user          |
      | TC-INV-029-STD | standard_user |

    # TODO check the tcIds below against the Triage sheet: the tracker lists 030-PERF/ERR/VIS here
    @known-bug
    Examples:
      | tcId            | user                    |
      | TC-INV-029-PRB  | problem_user            |
      | TC-INV-030-PERF | performance_glitch_user |
      | TC-INV-030-ERR  | error_user              |
      | TC-INV-030-VIS  | visual_user             |

  @regression @INV-G30
  Scenario Outline: Cart state persists after logout and login
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    Then the cart badge should show 1
    And the product button for "Sauce Labs Backpack" should show "Remove"
    When I log out
    And I try to log in with username "<user>" and password "secret_sauce"
    Then the cart badge should show 1
    And the product button for "Sauce Labs Backpack" should show "Remove"
    When I open the cart
    Then the cart should contain "Sauce Labs Backpack"
    And the cart price of "Sauce Labs Backpack" should be 29.99

    Examples:
      | tcId           | user          |
      | TC-INV-030-STD | standard_user |
      | TC-INV-030-PRB | problem_user  |