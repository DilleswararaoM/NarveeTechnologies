
@userRegistration
Feature: User Registration page

  Background:
    Given User is on customer register page

  @Registration
 Scenario: Creating account by Registering
    And Click on the register
    When Enter All the details of the customer to registration
    Then click on register
#    Examples:
#    | First Name | Last Name | Mobile | Email | Password | ConfirmPassword | Location | occupation | LoanReq |
#    | aa |ass | 9874561230 | afhah@dsfa.dshf | AAass*1 | AAass*1 | agasjf | Business | 5454 |


