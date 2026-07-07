Feature: Bank transactions

  @smoke @transactions @admin
  Scenario: Create a new transfer transaction with valid data succeeds
    When I open the new transaction form from the dashboard
    And I create the following transaction
      | type     | from    | to       | amount | description  |
      | Transfer | Savings | Checking | 100    | Monthly move |
    Then the transaction should be saved successfully

  @transactions @admin
  Scenario: Create a new deposit transaction with valid data succeeds
    When I open the new transaction form from the dashboard
    And I create the following transaction
      | type    | from    | to | amount | description   |
      | Deposit | Savings |    | 100    | Paycheck       |
    Then the transaction should be saved successfully

  @negative @transactions @admin
  Scenario: Create a transaction with an invalid amount is blocked by validation
    When I open the new transaction form from the dashboard
    And I create the following transaction
      | type     | from    | to       | amount | description  |
      | Transfer | Savings | Checking | -100   | Invalid move |
    Then the transaction form should remain open

  @transactions @admin
  Scenario: Filter the transaction list by type
    When I navigate to transactions from the dashboard
    And I filter transactions by type "Deposit"
    Then every displayed transaction should have type "Deposit"

  @transactions @viewer
  Scenario: Viewer role can view but not create transactions
    When I navigate to transactions from the dashboard
    Then the new transaction action should not be visible
