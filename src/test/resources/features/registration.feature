@registration @module1
Feature: Registration form validation (US-01 to US-07)
  As a new customer I must be prevented from submitting invalid or
  incomplete registration data.

  # ---------- NEGATIVE / VALIDATION (Critical & High) ----------

  @critical @US-06
  Scenario: Empty form submission must be blocked
    Given the registration page is open
    When I submit the registration form without filling any field
    Then the application must show a validation error

  @high @US-01
  Scenario Outline: Name fields must reject numbers and symbols
    Given the registration page is open
    When I register with first name "<firstName>" and last name "<lastName>"
    Then the application must reject the invalid name input

    Examples:
      | firstName | lastName |
      | John123   | Doe      |
      | Jane      | Sm!th    |
      | 456       | 789      |

  @high @US-02
  Scenario Outline: State must be exactly two alphabetic characters
    Given the registration page is open
    When I register with state value "<state>"
    Then the application must reject the invalid state input

    Examples:
      | state |
      | T     |
      | TEX   |
      | T1    |
      | 12    |

  @high @US-02
  Scenario Outline: ZIP code must be exactly five numeric digits
    Given the registration page is open
    When I register with zip value "<zip>"
    Then the application must reject the invalid zip input

    Examples:
      | zip    |
      | 123    |
      | 123456 |
      | ABCDE  |
      | 12A45  |

  @high @US-03
  Scenario Outline: Phone must be exactly ten numeric digits
    Given the registration page is open
    When I register with phone value "<phone>"
    Then the application must reject the invalid phone input

    Examples:
      | phone       |
      | 12345       |
      | 12345678901 |
      | 98765abcde  |

  @high @US-04
  Scenario Outline: SSN must be exactly nine numeric digits
    Given the registration page is open
    When I register with ssn value "<ssn>"
    Then the application must reject the invalid ssn input

    Examples:
      | ssn        |
      | 12345      |
      | 1234567890 |
      | 12345abcd  |

  # ---------- BOUNDARY (Medium) ----------

  @medium @US-02
  Scenario: ZIP at exactly five digits is accepted at field level
    Given the registration page is open
    When I register with zip value "12345"
    Then the zip field should accept the value without a field error

  # ---------- POSITIVE (Low) ----------

  @low @US-07
  Scenario: Successful registration with all valid data
    Given the registration page is open
    When I register with a complete valid unique customer
    Then the registration should complete successfully
