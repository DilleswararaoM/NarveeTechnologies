
@customerInfo
Feature: customerInfo page


Background: 
Given User is login into the lms

  @search_customer
  Scenario: searching for user name in customerinfo module
    When User in on customerinfo module
    Then Search for the customername "name"

 
