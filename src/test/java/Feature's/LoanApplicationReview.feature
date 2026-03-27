Feature: Loan Application Review Dashboard
  As a loan reviewer
  I want to review and manage loan applications
  So that I can approve/reject applications efficiently

  Background:
    Given user is logged in as loan reviewer
    And user navigates to Application Home page
@test
  Scenario: Verify Applications table displays correctly
    When Applications table is visible
    Then table should display columns
    And table should show pagination "Page 1 of X"
    And table row count should be greater than 0



  Scenario: Search for specific application
    When user searches for application ID "APP001"
    Then search results should display only matching applications
    And non-matching applications should be hidden

  Scenario Outline: Filter applications by status
    When user applies filter "<status>"
    Then table should display only applications with status "<status>"
    And filter badge should show count
    And other status applications should be hidden

    Examples:
      | status    |
      | Pending   |
      | Approved  |
      | Rejected  |

  Scenario: Sort table by Full Name
    When user clicks "Full Name" column header
    Then table should sort applications alphabetically A-Z
    When user clicks "Full Name" column header again
    Then table should sort applications Z-A

  Scenario: View application details
    When user clicks view icon on application ID "APP001"
    Then application details modal should open
    And modal should display applicant details "Sunil Kumar", "sunil@email.com", "9876543210"
    And modal should show current status "Pending"
    When user closes modal
    Then modal should close and table visible

  Scenario: Change pagination
    Given table shows 10 records per page
    When user selects "25 records per page" from dropdown
    Then table should display 25 records per page
    When user clicks "Next" page button
    Then table should navigate to page 2

  Scenario: Bulk actions - Select multiple applications
    When user selects checkboxes for 3 applications
    And user selects "Reject" bulk action
    Then confirmation dialog should appear
    When user confirms rejection
    Then selected applications status should change to "Rejected"
    And success message should appear

  Scenario: Export applications data
    When user clicks "Export" button
    Then Excel/CSV download should start
    And downloaded file should contain all visible table data

  Scenario: Handle empty search results
    When user searches for non-existent ID "NONEXISTENT"
    Then table should show "No results found" message
    And "Clear search" button should be visible

  Scenario: Responsive table behavior
    When window is resized to mobile view
    Then table should adapt to mobile layout
    And all essential columns remain visible
