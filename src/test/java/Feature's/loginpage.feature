
Feature: Login to the application and add a user
 
Background:

    Given Employee on the login page
     When User Enter the username
     #"dilleswararaomodalavalasa@gmail.com"

 @Login
  Scenario: Login functionality
   
    Then Go to hrm homepage
    #Then Go to hrm and seach for the "Dill"
	   And AddUser 1 to the list 

 #http://10.10.0.200/lms/#/customer-login
@search
 Scenario: Take Screenshot of the existing user
  When User is search for the existing user "Ravi"
  Then Take screenshot of the result