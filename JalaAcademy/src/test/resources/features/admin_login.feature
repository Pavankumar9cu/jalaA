Feature: Admin login

  Background:
    Given the application is opened
    And I navigate to admin login

  Scenario: Admin login page accessibility
    Then I should see admin-specific login elements

  Scenario: Admin login with valid credentials
    When I login as admin with "training@jalaacademy.com" and "jobprogram"
    Then I should land on the admin dashboard

 Scenario: Admin login with invalid credentials
  When I login as admin with "training@jalaacademy.com" and "bad"
  Then I should see admin invalid credentials error

  Scenario: Admin login link returns to user login
    When I navigate back from admin login
    Then I should see the standard user login page