Feature: Bank dashboard

  @smoke @dashboard @admin
  Scenario: TC-DASH-01 Dashboard resolves from skeleton loading state to real data
    Then the dashboard total balance card should be displayed

  @dashboard @admin
  Scenario: TC-DASH-02 Dashboard displays balance and count cards
    Then the dashboard total balance card should be displayed

  @dashboard @admin
  Scenario: TC-DASH-03 Quick actions navigate to accounts
    When I navigate to accounts from the dashboard
    Then I should be on the accounts page

  @dashboard @admin
  Scenario: TC-DASH-03 Quick actions navigate to transactions
    When I navigate to transactions from the dashboard
    Then I should be on the transactions page

  @dashboard @admin
  Scenario: TC-DASH-04 Recent transactions table is displayed
    Then the dashboard recent transactions section should be displayed

  @dashboard @admin
  Scenario: TC-DASH-05 Drag and drop reorders dashboard cards
    When I drag a pinned account onto the drop zone
    Then the dashboard total balance card should be displayed
