@openaccount @module2
Feature: Open New Account validation (US-08 to US-10)
  As a logged-in customer I open a new account funded from an existing one.

  Background:
    Given a customer is logged in and on the Open New Account page

  @high @US-08
  Scenario: Opening without selecting an account type must be blocked
    When I attempt to open an account without choosing an account type
    Then the open-account action must be blocked with a validation error

  @high @US-09
  Scenario: Opening without selecting a source account must be blocked
    When I attempt to open an account without choosing a source account
    Then the open-account action must be blocked with a validation error

  @medium @US-09
  Scenario: Source account dropdown loads existing accounts dynamically
    Then the source account dropdown should contain at least one account

  @low @US-10
  Scenario: Successful CHECKING account opening returns a new account number
    When I open a "CHECKING" account from the first source account
    Then a new account number should be displayed
