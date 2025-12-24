Feature: User login

  Background:
    Given the application is opened

  Scenario: Valid login with correct credentials
    When I login with "training@jalaacademy.com" and "jobprogram"
    Then I should land on the dashboard

  Scenario: Login with invalid email format
    When I login with "invalid" and "jobprogram"
    Then I should see an email format error

  Scenario: Login with incorrect password
    When I login with "training@jalaacademy.com" and "wrongpass"
    Then I should see invalid credentials error

  Scenario: Login with empty fields
    When I try to sign in without entering email and password
    Then I should see required field errors

  Scenario: Remember Me persists session
    When I enable Remember Me and login with "training@jalaacademy.com" and "jobprogram"
    And I close and reopen the browser
    Then I should still be logged in

  Scenario: Remember Me disabled does not persist session
    When I disable Remember Me and login with "training@jalaacademy.com" and "jobprogram"
    And I close and reopen the browser
    Then I should be asked to login again

  Scenario: Case sensitivity check for email
    When I login with "TRAINING@JALAACADEMY.COM" and "jobprogram"
    Then I should land on the dashboard

  Scenario: Trim whitespace in inputs
    When I login with "  training@jalaacademy.com  " and "  jobprogram  "
    Then I should land on the dashboard