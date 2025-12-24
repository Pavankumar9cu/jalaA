Feature: Session management

  Background:
    Given I am logged in with "training@jalaacademy.com" and "jobprogram"

  Scenario: Logout ends session
    When I logout
    Then I should be redirected to login
    And accessing dashboard URL should prompt for login

  Scenario: Back navigation after logout
    When I logout
    And I use browser back
    Then I should not see authenticated pages

  Scenario: Multiple tabs respect session
    When I open a new tab with dashboard
    Then the session should be shared
    And after logout, both tabs require login

  Scenario: Session times out after inactivity
    When I wait for session timeout
    Then I should be prompted to login on action