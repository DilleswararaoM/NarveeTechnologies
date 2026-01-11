@loans
  Feature:Loan page
    Background:
      Given User is on the loans page

      @Search_loan
      Scenario:Search for loan details
        And Click on application
        When Search for the reference details
        Then Verify the review by screenshot

        @review_loan
      Scenario: Review the application
        When Search an application to review "Number"
        And Click on the review button
        Then view the application status