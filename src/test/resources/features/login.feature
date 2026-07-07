Feature: Bank login

  Background:
    Given I am on the bank login page

  @smoke @login
  Scenario: Successful login as admin navigates to the dashboard
    When I log in with username "admin" and password "admin123"
    Then I should be logged in successfully

  @smoke @login
  Scenario: Successful login as viewer navigates to the dashboard
    When I log in with username "viewer" and password "viewer123"
    Then I should be logged in successfully

  @negative @login
  Scenario: Login with an invalid password shows an error
    When I log in with username "admin" and password "wrong-password"
    Then I should see a login error

  @negative @login
  Scenario: Login with a blank username shows an error
    When I log in with username "" and password "admin123"
    Then I should see a login error
