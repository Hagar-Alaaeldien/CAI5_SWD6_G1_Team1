@order-completion
Feature: Order completion

  @regression @ORDCMP-G01
  Scenario Outline: Checkout leads to the order completion page
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I have completed the order
    Then I should be on the "Checkout: Complete!" page
    And the order confirmation heading should be "Thank you for your order!"
    And the order confirmation message should be displayed

    Examples:
      | tcId                | user                    |
      | TC-ORDCMPLT-001-STD | standard_user           |
      | TC-ORDCMP-001-ERR   | error_user              |
      | TC-ORDCMP-001-PRF   | performance_glitch_user |
      | TC-ORDCMP-001-VIS   | visual_user             |

    @known-bug
    Examples:
      | tcId              | user         |
      | TC-ORDCMP-001-PRB | problem_user |

  @regression @ORDCMP-G02
  Scenario Outline: Order confirmation message
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I have completed the order
    Then the order confirmation heading should be "Thank you for your order!"
    And the order confirmation message should be displayed
    And the confirmation image should be displayed

    Examples:
      | tcId                | user                    |
      | TC-ORDCMPLT-002-STD | standard_user           |
      | TC-ORDCMP-002-PRF   | performance_glitch_user |
      | TC-ORDCMP-002-VIS   | visual_user             |

    @known-bug
    Examples:
      | tcId              | user         |
      | TC-ORDCMP-002-PRB | problem_user |
      | TC-ORDCMP-002-ERR | error_user   |

  @regression @ORDCMP-G03
  Scenario Outline: Cart is cleared after the order
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I have completed the order
    Then the cart badge should not be displayed

    Examples:
      | tcId                | user                    |
      | TC-ORDCMPLT-003-STD | standard_user           |
      | TC-ORDCMP-003-PRF   | performance_glitch_user |
      | TC-ORDCMP-003-VIS   | visual_user             |

    @known-bug
    Examples:
      | tcId              | user         |
      | TC-ORDCMP-003-PRB | problem_user |
      | TC-ORDCMP-003-ERR | error_user   |

  @regression @ORDCMP-G04
  Scenario Outline: Back Home button returns to Products
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I have completed the order
    When I click Back Home
    Then I should be on the "Products" page

    Examples:
      | tcId                | user                    |
      | TC-ORDCMPLT-004-STD | standard_user           |
      | TC-ORDCMP-004-PRF   | performance_glitch_user |
      | TC-ORDCMP-004-VIS   | visual_user             |

    @known-bug
    Examples:
      | tcId              | user         |
      | TC-ORDCMP-004-PRB | problem_user |
      | TC-ORDCMP-004-ERR | error_user   |

  @regression @ORDCMP-G05
  Scenario Outline: Cart is empty after returning to the cart
    Given I am logged in as "<user>"
    And I have added "Sauce Labs Backpack" to the cart
    And I have completed the order
    When I click Back Home
    And I open the cart
    Then the cart should be empty

    Examples:
      | tcId                | user                    |
      | TC-ORDCMPLT-005-STD | standard_user           |
      | TC-ORDCMP-005-PRF   | performance_glitch_user |
      | TC-ORDCMP-005-VIS   | visual_user             |

    @known-bug
    Examples:
      | tcId              | user         |
      | TC-ORDCMP-005-PRB | problem_user |
      | TC-ORDCMP-005-ERR | error_user   |

     @ORDCMP-G06 @known-bug
     Scenario: Cancel redirects to Products without completing the order
    Given I am logged in as "visual_user"
    And I have added "Sauce Labs Backpack" to the cart
    And I am on the checkout overview page
    When I cancel the order from the overview
    Then I should be on the "Products" page
    And I should not be on the "Checkout: Complete!" page
