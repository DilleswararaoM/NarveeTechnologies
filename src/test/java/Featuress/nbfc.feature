@NBFC
Feature: Non-Banking Finance Company
  Background:
    Given User is on NBFC home page

    @Add_NBFC
  Scenario: Add Non-Banking Finance Company
    When Add NBFC
    Then Enter All Details required
    And Verify the use is added

      @EditNBFC
   Scenario: Edit NBFC
     When Enter "ac" Search NBFC
     Then Edit Company

  @DeleteNBFC
   Scenario: Delete NBFC
    When Search for a company and delete
    Then verify the deleted company is present in the list

