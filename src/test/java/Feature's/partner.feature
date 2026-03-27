Feature: partner module

  Scenario: move the partner to partner application from pre partner
    Given user on the partner page
    When user click on the move to partner application button
    And enter all the details required and submit
    Then verify the partner is moved to partner application

  Scenario:  partner application
    Given user on the partner application page
    When user search for the partner and click on the view button
    And click on the review button and enter the cibil score and submit
    Then verify all the documents and submit
    And verify the partner is moved to partner physical verification

  Scenario: upload and view the document  uploaded
    Given user on the partner physical verification page
    When user search for the partner and click on the view button
    And click on the upload document button and upload the document
    And verify the document is uploaded successfully and click on accept button
    Then verify the mail is send to the given email id in the form

  Scenario: Go to the mail and upload docments through the link
    Given user go to the mail and click on the link to upload the document
    When user upload the document and submit
    Then verify the document is uploaded successfully and click on accept button
    And Verify the partner is moved to signed aggriment

  Scenario: Accept partner signed agreement and move to HRM module
    Given user on the partner signed aggriment page
    When user search for the partner and click on the view button
    And click on the submit
    Then verify the partner is moved to Approved and displayed in the HRM module

  Scenario: Reject the signed agreement
    Given user on the partner signed aggriment page
    When user search for the partner and click on the view button
    And click on the reject button
    Then verify the partner is moved to Rejected

  Scenario: Reject the documents in the physical verification module
    Given user on the partner Physical verification page
    When user search for the partner
    And click on the upload document button and upload the document
    And verify the document is uploaded successfully and click on reject button
    Then verify the partner is moved to Rejected
