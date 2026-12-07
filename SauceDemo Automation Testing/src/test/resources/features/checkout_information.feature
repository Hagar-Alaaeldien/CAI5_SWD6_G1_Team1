@checkout-info
Feature: Checkout information

  @regression @CHKINFO-G01
  Scenario Outline: Continue with valid checkout information
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I fill in the checkout information with "Test", "User" and "12345"
    And I continue the checkout
    Then I should be on the "Checkout: Overview" page

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-001-STD | standard_user           |
      | TC-CHKINFO-001-PRF | performance_glitch_user |
      | TC-CHKINFO-001-VIS | visual_user             |

    @known-bug
    Examples:
      | tcId               | user         |
      | TC-CHKINFO-001-PRB | problem_user |
      | TC-CHKINFO-001-ERR | error_user   |

  @regression @CHKINFO-G02
  Scenario Outline: Continue with all fields empty
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I continue the checkout
    Then I should be on the "Checkout: Your Information" page
    And I should see the checkout error "Error: First Name is required"

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-002-STD | standard_user           |
      | TC-CHKINFO-002-PRB | problem_user            |
      | TC-CHKINFO-002-ERR | error_user              |
      | TC-CHKINFO-002-PRF | performance_glitch_user |
      | TC-CHKINFO-002-VIS | visual_user             |

  @regression @CHKINFO-G03
  Scenario Outline: Continue with First Name empty
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I fill in the checkout information with "", "User" and "12345"
    And I continue the checkout
    Then I should be on the "Checkout: Your Information" page
    And I should see the checkout error "Error: First Name is required"

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-003-STD | standard_user           |
      | TC-CHKINFO-003-ERR | error_user              |
      | TC-CHKINFO-003-PRF | performance_glitch_user |
      | TC-CHKINFO-003-VIS | visual_user             |

    @known-bug
    Examples:
      | tcId               | user         |
      | TC-CHKINFO-003-PRB | problem_user |

  @regression @CHKINFO-G04
  Scenario Outline: Continue with Last Name empty
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I fill in the checkout information with "Test", "" and "12345"
    And I continue the checkout
    Then I should be on the "Checkout: Your Information" page
    And I should see the checkout error "Error: Last Name is required"

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-004-STD | standard_user           |
      | TC-CHKINFO-004-PRB | problem_user            |
      | TC-CHKINFO-004-PRF | performance_glitch_user |
      | TC-CHKINFO-004-VIS | visual_user             |

    @known-bug
    Examples:
      | tcId               | user       |
      | TC-CHKINFO-004-ERR | error_user |

  @regression @CHKINFO-G05
  Scenario Outline: Continue with Postal Code empty
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I fill in the checkout information with "Test", "User" and ""
    And I continue the checkout
    Then I should be on the "Checkout: Your Information" page
    And I should see the checkout error "Error: Postal Code is required"

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-005-STD | standard_user           |
      | TC-CHKINFO-005-ERR | error_user              |
      | TC-CHKINFO-005-PRF | performance_glitch_user |
      | TC-CHKINFO-005-VIS | visual_user             |

    @known-bug
    Examples:
      | tcId               | user         |
      | TC-CHKINFO-005-PRB | problem_user |

  @regression @CHKINFO-G06
  Scenario Outline: Dismiss the checkout error message
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I continue the checkout
    Then I should see the checkout error "Error: First Name is required"
    When I dismiss the checkout error
    Then the checkout error should not be displayed
    And I should be on the "Checkout: Your Information" page

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-006-STD | standard_user           |
      | TC-CHKINFO-006-PRB | problem_user            |
      | TC-CHKINFO-006-ERR | error_user              |
      | TC-CHKINFO-006-PRF | performance_glitch_user |
      | TC-CHKINFO-006-VIS | visual_user             |

  @regression @CHKINFO-G07
  Scenario Outline: Cancel checkout from the information page
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I cancel the checkout
    Then I should be on the "Your Cart" page
    And the cart should contain "Sauce Labs Backpack"

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-007-STD | standard_user           |
      | TC-CHKINFO-007-PRB | problem_user            |
      | TC-CHKINFO-007-ERR | error_user              |
      | TC-CHKINFO-007-PRF | performance_glitch_user |
      | TC-CHKINFO-007-VIS | visual_user             |

  @CHKINFO-G09 @known-bug
  Scenario: Fields containing only spaces are rejected
    Given I am logged in as "standard_user"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    When I fill in the checkout information with "\u0020\u0020\u0020", "\u0020\u0020\u0020" and "\u0020\u0020\u0020"
    And I continue the checkout
    Then I should be on the "Checkout: Your Information" page
    And I should see the checkout error "Error: First Name is required"
  @regression @CHKINFO-G10
  Scenario Outline: Checkout Information page layout
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout information page
    Then I should be on the "Checkout: Your Information" page
    And all the checkout information fields and buttons should be displayed

    Examples:
      | tcId               | user                    |
      | TC-CHKINFO-010-STD | standard_user           |
      | TC-CHKINFO-010-PRB | problem_user            |
      | TC-CHKINFO-010-ERR | error_user              |
      | TC-CHKINFO-010-PRF | performance_glitch_user |
      | TC-CHKINFO-010-VIS | visual_user             |
