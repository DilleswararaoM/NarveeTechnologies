@receivables
Feature: Receivables module
  Background:
    Given User is on receivables home page

    @payment_method
    Scenario:Fill the payment details
      When Search a loan number "loanNumber"
      Then Fill all the fields of the payment details
      And verify the emi details

    @emi_details
    Scenario: Get the emi details of the user
      When search for the loan number
      Then click on the more emi's

     @Cheque_deposits
     Scenario:Cheque Deposits
       When Go to Cheque Deposit module
       And Click on add Cheque
       Then Select loan "loanNumber"
       And Fill the cheque details

     @customer_call
     Scenario: Customer call logs
       When User go to customer call log page
       And Add customer call log
       Then click on the call log submit button

     Scenario: Customer Call Log Update
       When User is on customer call log page
       And Search for a user to update call log
       Then Update the Call log