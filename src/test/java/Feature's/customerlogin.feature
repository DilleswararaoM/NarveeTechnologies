Feature: Customer login page

  Background:
    Given Customer is on login page
    #When Customer Enter email

  @Customer_Login
  Scenario: Login as Customer
    When Customer Enter email
    Then Customer is on Home page

  @Personal_Loan
  Scenario: Personal loan page
    When Customer Enter email
    When Customer go to personal loan page
    Then Submit the application

    @invalid_login
  Scenario: Invalid login attempt with otp
    When Customer go to personal loan page
    Then Submit the application
    And error message "Authentication Error" should be displayed

  @invalid_email
  Scenario: Invalid email format
    When Customer Enter invalid email "invalidemail"
    Then error message "Invalid email format" should be displayed