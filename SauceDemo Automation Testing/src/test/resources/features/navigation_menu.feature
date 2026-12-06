@nav-menu
Feature: Navigation menu

  @regression @NAV-G01
  Scenario Outline: Menu opens from the Products page
    Given I am logged in as "<user>"
    When I open the menu
    Then the menu should be open
    And the menu close button should be displayed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-001-STD | standard_user           |
      | TC-NAVMENU-001-PFG | performance_glitch_user |
      | TC-NAVMENU-001-ERR | error_user              |
      | TC-NAVMENU-001-VIS | visual_user             |

  @regression @NAV-G02
  Scenario Outline: Menu closes with the X control
    Given I am logged in as "<user>"
    And I open the menu
    When I close the menu
    Then the menu should be closed
    And I should be on the "Products" page

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-002-STD | standard_user           |
      | TC-NAVMENU-002-PFG | performance_glitch_user |
      | TC-NAVMENU-002-ERR | error_user              |
      | TC-NAVMENU-002-VIS | visual_user             |

  @regression @NAV-G03
  Scenario Outline: All Items navigates to Products from the Products page
    Given I am logged in as "<user>"
    And I open the menu
    When I select "All Items" from the menu
    Then I should be on the "Products" page
    And the menu should be closed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-003-STD | standard_user           |
      | TC-NAVMENU-003-PFG | performance_glitch_user |
      | TC-NAVMENU-003-ERR | error_user              |
      | TC-NAVMENU-003-VIS | visual_user             |

  @regression @NAV-G04
  Scenario Outline: All Items returns from the Cart page to Products
    Given I am logged in as "<user>"
    And I open the cart
    When I open the menu
    And I select "All Items" from the menu
    Then I should be on the "Products" page
    And the menu should be closed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-004-STD | standard_user           |
      | TC-NAVMENU-004-PFG | performance_glitch_user |
      | TC-NAVMENU-004-ERR | error_user              |
      | TC-NAVMENU-004-VIS | visual_user             |

  @regression @NAV-G05
  Scenario Outline: All Items returns from a details page to Products
    Given I am logged in as "<user>"
    And I open the details page of "Sauce Labs Backpack"
    When I open the menu
    And I select "All Items" from the menu
    Then I should be on the "Products" page
    And the menu should be closed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-005-STD | standard_user           |
      | TC-NAVMENU-005-PRB | problem_user            |
      | TC-NAVMENU-005-PFG | performance_glitch_user |
      | TC-NAVMENU-005-ERR | error_user              |
      | TC-NAVMENU-005-VIS | visual_user             |

  @regression @NAV-G06
  Scenario Outline: About opens the Sauce Labs website
    Given I am logged in as "<user>"
    And I open the menu
    When I select "About" from the menu
    Then the current URL should contain "saucelabs.com"

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-006-STD | standard_user           |
      | TC-NAVMENU-006-PFG | performance_glitch_user |
      | TC-NAVMENU-006-ERR | error_user              |
      | TC-NAVMENU-006-VIS | visual_user             |

    @known-bug
    Examples:
      | tcId               | user         |
      | TC-NAVMENU-006-PRB | problem_user |

  @regression @smoke @NAV-G07
  Scenario Outline: Logout ends the session from the Products page
    Given I am logged in as "<user>"
    When I log out
    Then I should be on the login page

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-007-STD | standard_user           |
      | TC-NAVMENU-007-PRB | problem_user            |
      | TC-NAVMENU-007-PFG | performance_glitch_user |
      | TC-NAVMENU-007-ERR | error_user              |
      | TC-NAVMENU-007-VIS | visual_user             |

  @regression @NAV-G08
  Scenario Outline: Logout ends the session from the Cart page
    Given I am logged in as "<user>"
    And I open the cart
    When I log out
    Then I should be on the login page

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-008-STD | standard_user           |
      | TC-NAVMENU-008-PRB | problem_user            |
      | TC-NAVMENU-008-PFG | performance_glitch_user |
      | TC-NAVMENU-008-ERR | error_user              |
      | TC-NAVMENU-008-VIS | visual_user             |

  @regression @NAV-G09
  Scenario Outline: Logout ends the session from a details page
    Given I am logged in as "<user>"
    And I open the details page of "Sauce Labs Backpack"
    When I log out
    Then I should be on the login page

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-009-STD | standard_user           |
      | TC-NAVMENU-009-PRB | problem_user            |
      | TC-NAVMENU-009-PFG | performance_glitch_user |
      | TC-NAVMENU-009-ERR | error_user              |
      | TC-NAVMENU-009-VIS | visual_user             |

  @regression @smoke @NAV-G10
  Scenario Outline: Reset App State clears items added to the cart
    Given I am logged in as "<user>"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light" to the cart
    Then the cart badge should show 2
    When I reset the app state
    And I open the cart
    Then the cart badge should not be displayed
    And the cart should be empty

    Examples:
      | tcId               | user          |
      | TC-NAVMENU-010-STD | standard_user |

    @known-bug
    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-010-PRB | problem_user            |
      | TC-NAVMENU-010-PFG | performance_glitch_user |
      | TC-NAVMENU-010-ERR | error_user              |
      | TC-NAVMENU-010-VIS | visual_user             |

  @regression @NAV-G11
  Scenario Outline: Reset App State clears the cart while on the Cart page
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I open the cart
    When I reset the app state
    Then the cart should be empty
    And the cart badge should not be displayed
    And I should be on the "Your Cart" page

    Examples:
      | tcId               | user          |
      | TC-NAVMENU-011-STD | standard_user |

    @known-bug
    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-011-PRB | problem_user            |
      | TC-NAVMENU-011-PFG | performance_glitch_user |
      | TC-NAVMENU-011-ERR | error_user              |
      | TC-NAVMENU-011-VIS | visual_user             |

  @regression @NAV-G12
  Scenario Outline: Reset App State works when the cart is already empty
    Given I am logged in as "<user>"
    When I reset the app state
    Then I should be on the "Products" page
    And the cart badge should not be displayed

    Examples:
      | tcId               | user          |
      | TC-NAVMENU-012-STD | standard_user |

    @known-bug
    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-012-PRB | problem_user            |
      | TC-NAVMENU-012-PFG | performance_glitch_user |
      | TC-NAVMENU-012-ERR | error_user              |
      | TC-NAVMENU-012-VIS | visual_user             |

  @regression @NAV-G13
  Scenario Outline: Menu can be opened and closed repeatedly
    Given I am logged in as "<user>"
    When I open and close the menu 5 times
    Then the menu should be closed
    And the menu should list each option only once

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-013-STD | standard_user           |
      | TC-NAVMENU-013-PRB | problem_user            |
      | TC-NAVMENU-013-PFG | performance_glitch_user |
      | TC-NAVMENU-013-ERR | error_user              |
      | TC-NAVMENU-013-VIS | visual_user             |

  @regression @NAV-G14
  Scenario Outline: Menu options and their order
    Given I am logged in as "<user>"
    When I open the menu
    Then the menu options should be in this order:
      | All Items       |
      | About           |
      | Logout          |
      | Reset App State |
    And the menu close button should be displayed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-014-STD | standard_user           |
      | TC-NAVMENU-014-PRB | problem_user            |
      | TC-NAVMENU-014-PFG | performance_glitch_user |
      | TC-NAVMENU-014-ERR | error_user              |
      | TC-NAVMENU-014-VIS | visual_user             |

  @regression @smoke @NAV-G15
  Scenario: Logged-out user cannot open the Products page by URL
    Given I am on the login page
    When I open the page "/inventory.html" directly
    Then I should be on the login page

  @regression @browser-history @NAV-G16
  Scenario Outline: Browser Back does not restore the session after Logout
    Given I am logged in as "<user>"
    When I log out
    And I go back in the browser
    Then I should be on the login page

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-016-STD | standard_user           |
      | TC-NAVMENU-016-PRB | problem_user            |
      | TC-NAVMENU-016-PFG | performance_glitch_user |
      | TC-NAVMENU-016-ERR | error_user              |
      | TC-NAVMENU-016-VIS | visual_user             |

  @regression @NAV-G17
  Scenario: Menu is unavailable on the login page
    Given I am on the login page
    Then the menu button should not be displayed

  @regression @NAV-G18
  Scenario Outline: Reset App State does not log the user out
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    When I reset the app state
    Then I should be on the "Products" page
    And the cart badge should not be displayed

    Examples:
      | tcId               | user                    |
      | TC-NAVMENU-018-STD | standard_user           |
      | TC-NAVMENU-018-PRB | problem_user            |
      | TC-NAVMENU-018-PFG | performance_glitch_user |
      | TC-NAVMENU-018-ERR | error_user              |
      | TC-NAVMENU-018-VIS | visual_user             |

  @regression @NAV-G22
  Scenario: Reset App State restores the default sorting
    Given I am logged in as "standard_user"
    When I sort the products by "Price (low to high)"
    And I reset the app state
    Then the selected sort option should be "Name (A to Z)"

  @regression @NAV-G23
  Scenario: Reset App State restores the product buttons
    Given I am logged in as "standard_user"
    And I have added the products "Sauce Labs Backpack, Sauce Labs Bike Light" to the cart
    Then the product button for "Sauce Labs Backpack" should show "Remove"
    And the product button for "Sauce Labs Bike Light" should show "Remove"
    When I reset the app state
    Then the product button for "Sauce Labs Backpack" should show "Add to cart"
    And the product button for "Sauce Labs Bike Light" should show "Add to cart"

  @regression @browser-history @NAV-G25
  Scenario: Browser Forward does not restore the session after Logout
    Given I am logged in as "standard_user"
    When I log out
    And I go back in the browser
    And I go forward in the browser
    Then I should be on the login page

  @regression @smoke @NAV-G26
  Scenario: locked_out_user cannot access the menu
    Given I am on the login page
    When I try to log in with username "locked_out_user" and password "secret_sauce"
    Then I should see the login error "Epic sadface: Sorry, this user has been locked out."
    And I should be on the login page
    And the menu button should not be displayed