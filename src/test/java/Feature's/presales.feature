
@presale
Feature: Pre-sale module

  Background:
    Given User in on Login page
    And Enter username and click on login
    When Go to pre-sale homepage

  @Add_Pre_Sales
  Scenario: Add pre-sale
    Then Click on add
    And Add Pre_Sale 1


  @search_user_pre_sale
  Scenario: User search for the existing data
    And Search for the "data" data with
    Then Show the results

  @personal_info_update
 Scenario Outline: Update Personal Information
    When Search for the user "A A" and select user by account number
    And Click on the Personal Information Update
    Then Enter data into all the fields <row>
    And Submit the form
    Examples:
    | row |
    | 1 |
    | 2 |