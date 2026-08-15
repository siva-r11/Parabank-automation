@fundtransfer @module3
Feature: Fund Transfer validation (US-11 to US-13)
  As a logged-in customer I transfer money between my accounts.

  Background:
    Given a customer is logged in and on the Fund Transfer page

  @critical @US-11
  Scenario: Empty amount must be blocked
    When I attempt a transfer with an empty amount
    Then the transfer must be blocked with a validation error

  @critical @US-11
  Scenario Outline: Non-numeric or non-positive amounts must be blocked
    When I attempt a transfer with amount "<amount>"
    Then the transfer must be blocked with a validation error

    Examples:
      | amount |
      | abc    |
      | -50    |
      | 0      |
      | 10.5.5 |

  @high @US-12
  Scenario: From and To account dropdowns load dynamically
    Then both transfer account dropdowns should contain at least one account

  @low @US-13
  Scenario: Successful transfer shows confirmation with amount and accounts
    When I transfer "10" from the first account to the second account
    Then a transfer confirmation should be displayed
