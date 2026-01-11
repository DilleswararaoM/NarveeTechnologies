Feature: Customer login page

  Background:
    Given Customer is on login page
    When Customer Enter email and password

  @Customer_Login
  Scenario: Login as Customer
    Then Customer is on Home page

  Scenario: Personal loan page
    When Customer go to personal loan page
    Then Submit the application
    