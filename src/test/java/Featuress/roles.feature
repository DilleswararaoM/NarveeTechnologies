@Roles
Feature: Roles module

  Background:
    Given User is on lms login page
    And Go to the roles home page

  @search_by_role
  Scenario:Search For role
    When Search for "hr"
    Then take screenshot to validate

  @add_role
  Scenario: Add role
    When user click on add
    Then Fill all fields "MyRole" "Nothing"

  @Edit_role
  Scenario: Edit role
    When Search for role "hr"
    And click on the role and Edit
    Then Enter the role "role" and description "disc"

  @Delete_role
  Scenario: Delete Role
    When Search for the role "Hr_role" to delete
    And Click on the role to delete
    Then Click on delete to remove role
