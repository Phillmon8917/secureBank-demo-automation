Feature: Bank accounts

  @smoke @accounts @admin
  Scenario: Create a new account with valid data succeeds
    When I open the add account form from the dashboard
    And I create the following account
      | name          | type    | balance |
      | Vacation Fund | Savings | 500     |
    Then the account should appear in the accounts list

  @negative @accounts @admin
  Scenario: Create a new account with missing data shows a validation error
    When I open the add account form from the dashboard
    And I create the following account
      | name | type    | balance |
      |      | Savings | 500     |
    Then I should see an account validation error

  @accounts @viewer
  Scenario: Viewer role sees accounts but cannot edit or delete them
    When I navigate to accounts from the dashboard
    Then no account edit actions should be visible
