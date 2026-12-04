@login
Feature: Login

  # Rows that failed in manual testing go in a second Examples block tagged @known-bug.
  @LOGIN-VALID-USERS @regression @smoke
  Scenario Outline: Valid users can log in
    Given I am on the login page
    When I log in as "<user>"
    Then I should be on the "Products" page

    Examples:
      | tcId         | user                    |
      | TC-LOGIN-001 | standard_user           |
      | TC-LOGIN-002 | problem_user            |
      | TC-LOGIN-003 | performance_glitch_user |
      | TC-LOGIN-004 | error_user              |
      | TC-LOGIN-005 | visual_user             |

  @LOGIN-LOCKED-OUT @regression @smoke
  Scenario Outline: Login is rejected for locked_out_user
    Given I am on the login page
    When I try to log in with username "locked_out_user" and password "secret_sauce"
    Then I should see the login error "Epic sadface: Sorry, this user has been locked out."
    And I should be on the login page


  @LOGIN-REQUIRED-FIELDS @regression @smoke
  Scenario Outline: All required fields should be filled
    Given I am on the login page
    When I try to log in with username "<user>" and password "<password>"
    Then I should see the login error "<error>"
    And I should be on the login page

    Examples:
      | tcId         | user          | password     | error                              |
      | TC-LOGIN-007 |               |              | Epic sadface: Username is required |
      | TC-LOGIN-008 |               | secret_sauce | Epic sadface: Username is required |
      | TC-LOGIN-009 | standard_user |              | Epic sadface: Password is required |

  @LOGIN-INVALID-CREDENTIALS @regression
  Scenario Outline: Login is rejected for invalid credentials
    Given I am on the login page
    When I try to log in with username "<username>" and password "<password>"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    And I should be on the login page

    Examples:
      | tcId         | username                  | password                 |
      | TC-LOGIN-010 | invalid_user              | secret_sauce             |
      | TC-LOGIN-011 | standard_user             | wrong_password           |
      | TC-LOGIN-012 | invalid_user              | wrong_password           |
      | TC-LOGIN-013 | Standard_User             | secret_sauce             |
      | TC-LOGIN-014 | standard_user             | Secret_Sauce             |
      | TC-LOGIN-015 | \u0020standard_user\u0020 | secret_sauce             |
      | TC-LOGIN-016 | standard_user             | \u0020secret_sauce\u0020 |

  @LOGIN-PASSWORD-MASKED @regression
  Scenario: Password characters are masked
    Given I am on the login page
    When I enter the password "secret_sauce"
    Then the password should be masked

  @LOGIN-ERROR-DISMISS @regression
  Scenario: Login error can be dismissed with the X control
    Given I am on the login page
    When I try to log in with username "invalid_user" and password "wrong_password"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    When I dismiss the login error
    Then the login error should not be displayed

  @LOGIN-ENTER-KEY @regression
  Scenario: Login form can be submitted with the Enter key
    Given I am on the login page
    When I enter the username "standard_user"
    And I enter the password "secret_sauce"
    And I submit the login form with the Enter key
    Then I should be on the "Products" page

  @LOGIN-UNICODE-INPUT @regression @data-driven
  Scenario Outline: Login rejects Unicode and look-alike characters
    Given I am on the login page
    When I try to log in with username "<username>" and password "<password>"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    And I should be on the login page

    Examples:
      | tcId         | username            | password      |
      | TC-LOGIN-020 | 😀standard_user      | secret_sauce  |
      | TC-LOGIN-021 | standard_user       | secret_sauce😀 |
      | TC-LOGIN-022 | مستخدم              | secret_sauce  |
      | TC-LOGIN-023 | standard_user       | كلمة_المرور   |
      | TC-LOGIN-024 | st\u0430ndard_user  | secret_sauce  |
      | TC-LOGIN-025 | standard_user\u03bf | secret_sauce  |
      | TC-LOGIN-026 | ｓｔａｎｄａｒｄ＿ｕｓｅｒ | secret_sauce  |
      | TC-LOGIN-027 | standard\u200b_user | secret_sauce  |
      | TC-LOGIN-028 | standard\u0307_user | secret_sauce  |
      | TC-LOGIN-029 | userمstandard       | secret_sauce  |
      | TC-LOGIN-034 | standard_user\u202e | secret_sauce  |
      | TC-LOGIN-035 | standard\u00a0_user | secret_sauce  |
      | TC-LOGIN-036 | st\u00e1ndard_user  | secret_sauce  |
      | TC-LOGIN-037 | standa\u0301rd_user | secret_sauce  |

  @LOGIN-SPECIAL-WHITESPACE @regression @data-driven
  Scenario Outline: Login rejects spaces-only and special-character input
    Given I am on the login page
    When I try to log in with username "<username>" and password "<password>"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    And I should be on the login page

    Examples:
      | tcId         | username           | password           |
      | TC-LOGIN-030 | \u0020\u0020\u0020 | secret_sauce       |
      | TC-LOGIN-031 | standard_user      | \u0020\u0020\u0020 |
      | TC-LOGIN-032 | !@#$%^&*()         | secret_sauce       |
      | TC-LOGIN-033 | standard_user      | !@#$%^&*()         |

  @LOGIN-INJECTION-INPUT @regression @data-driven @security-robustness
  Scenario Outline: Login rejects SQL-like and script-like input
    Given I am on the login page
    When I try to log in with username "<username>" and password "<password>"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    And I should be on the login page

    Examples:
      | tcId         | username                                   | password                                   |
      | TC-LOGIN-038 | ' OR '1'='1                                | secret_sauce                               |
      | TC-LOGIN-039 | standard_user                              | ' OR '1'='1                                |
      | TC-LOGIN-040 | \u003cscript\u003ealert(1)\u003c/script\u003e | secret_sauce                               |
      | TC-LOGIN-041 | standard_user                              | \u003cscript\u003ealert(1)\u003c/script\u003e |


  @LOGIN-RETRY-AFTER-ERROR @regression
  Scenario: Login succeeds after correcting invalid credentials
    Given I am on the login page
    When I try to log in with username "invalid_user" and password "wrong_password"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    When I log in as "standard_user"
    Then I should be on the "Products" page

  @LOGIN-REFRESH-AFTER-FAIL @regression @browser-history
  Scenario: Login page stays usable after a refresh following a failed login
    Given I am on the login page
    When I try to log in with username "invalid_user" and password "wrong_password"
    Then I should see the login error "Epic sadface: Username and password do not match any user in this service"
    When I refresh the page
    Then I should be on the login page
    When I log in as "standard_user"
    Then I should be on the "Products" page

  @LOGIN-BROWSER-BACK @regression @browser-history
  Scenario: Browser Back after login shows a valid page
    Given I am logged in as "standard_user"
    When I go back in the browser
    Then I should see either the login page or the "Products" page
    When I go forward in the browser
    Then I should see either the login page or the "Products" page


