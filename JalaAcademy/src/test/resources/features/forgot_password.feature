Feature: Password recovery

  Background:
    Given the application is opened
    And I navigate to forgot password

  Scenario: Navigate to forgot password page
    Then I should see the password recovery form

  Scenario: Request reset with registered email
    When I submit reset for "training@jalaacademy.com"
    Then I should see reset confirmation message

  Scenario: Request reset with unregistered email
    When I submit reset for "unknown@example.com"
    Then I should see user not found error

  Scenario: Validate email format in reset
    When I submit reset for "not-an-email"
    Then I should see email format error