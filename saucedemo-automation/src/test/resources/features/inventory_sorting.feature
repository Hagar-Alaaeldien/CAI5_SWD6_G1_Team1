@inventory @sorting
Feature: Product sorting

  # Owner: Hagar. Scenarios INV-G08 to INV-G13 from the Triage sheet, run for every user.
  # Rows that failed in manual testing sit in a separate Examples block tagged @known-bug.

  @regression @INV-G08
  Scenario Outline: Sort products by name ascending
    Given I am logged in as "<user>"
    When I sort the products by "Name (A to Z)"
    Then the product names should be in ascending order

    Examples:
      | tcId            | user                    |
      | TC-INV-008-STD  | standard_user           |
      | TC-INV-008-PRB  | problem_user            |
      | TC-INV-008-PERF | performance_glitch_user |
      | TC-INV-008-ERR  | error_user              |
      | TC-INV-008-VIS  | visual_user             |

  @regression @INV-G09
  Scenario Outline: Sort products by name descending
    Given I am logged in as "<user>"
    When I sort the products by "Name (Z to A)"
    Then the product names should be in descending order

    Examples:
      | tcId            | user                    |
      | TC-INV-009-STD  | standard_user           |
      | TC-INV-009-PERF | performance_glitch_user |
      | TC-INV-009-VIS  | visual_user             |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-009-PRB | problem_user |
      | TC-INV-009-ERR | error_user   |

  @regression @smoke @INV-G10
  Scenario Outline: Sort products by price ascending
    Given I am logged in as "<user>"
    When I sort the products by "Price (low to high)"
    Then the product prices should be in ascending order

    Examples:
      | tcId            | user                    |
      | TC-INV-010-STD  | standard_user           |
      | TC-INV-010-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-010-PRB | problem_user |
      | TC-INV-010-ERR | error_user   |
      | TC-INV-010-VIS | visual_user  |

  @regression @smoke @INV-G11
  Scenario Outline: Sort products by price descending
    Given I am logged in as "<user>"
    When I sort the products by "Price (high to low)"
    Then the product prices should be in descending order

    Examples:
      | tcId            | user                    |
      | TC-INV-011-STD  | standard_user           |
      | TC-INV-011-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-011-PRB | problem_user |
      | TC-INV-011-ERR | error_user   |
      | TC-INV-011-VIS | visual_user  |

  @regression @INV-G12
  Scenario Outline: Sort changes correctly when switching options
    Given I am logged in as "<user>"
    When I sort the products by "Name (Z to A)"
    Then the product names should be in descending order
    When I sort the products by "Price (low to high)"
    Then the product prices should be in ascending order
    When I sort the products by "Name (A to Z)"
    Then the product names should be in ascending order
    When I sort the products by "Price (high to low)"
    Then the product prices should be in descending order

    Examples:
      | tcId            | user                    |
      | TC-INV-012-STD  | standard_user           |
      | TC-INV-012-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user         |
      | TC-INV-012-PRB | problem_user |
      | TC-INV-012-ERR | error_user   |
      | TC-INV-012-VIS | visual_user  |

  @regression @INV-G13
  Scenario Outline: Sorting does not change product data
    Given I am logged in as "<user>"
    And I have noted every product's name, description, image and price
    When I apply each of the four sort options
    Then every product should keep its own name, description, image and price

    Examples:
      | tcId            | user                    |
      | TC-INV-013-STD  | standard_user           |
      | TC-INV-013-PRB  | problem_user            |
      | TC-INV-013-PERF | performance_glitch_user |

    @known-bug
    Examples:
      | tcId           | user        |
      | TC-INV-013-ERR | error_user  |
      | TC-INV-013-VIS | visual_user |
