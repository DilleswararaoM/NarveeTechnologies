
@HRM
Feature: Performing Actions in HRM Module

Background:
  Given User is Login to the application with email
  And Go to the HRM Module


@add_uer
Scenario Outline: Add user to the HRM 
  When Add User to the HRM using "<name>", "<email>", "<location>", "<mobile>", "<Password>"
  Then Search for the user "<name>" and verify the user
  #And Verify the user

Examples:
  | name            | email           | location| mobile     | Password  |
  | DilleswararaoM  | dilli@gmail.com |  Hyderabad | 9827362583 | Dilli@123 |
 # |	MD |md@gmail.com                  |Hyderabad |	8945646214	 |	Md@123	|


  @DeleteUserHRM
  Scenario: Delete the user from HRM
    #Given User on HRM page
    When Search for the "Fgrewtert"
    And click on the user
    Then Click on delete
    
 @Edit_user
 Scenario: Edit User
 When User search for "name" 
 Then Edit the name with "myname"

