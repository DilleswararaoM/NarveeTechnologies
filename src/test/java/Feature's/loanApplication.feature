Feature:Application verification\

  @DemoTesting
  Scenario: Customer applies loan and employee verifies
    Given customer logs in to application
    When customer applies for loan apply
    And loan application number is captured
#    Then employee logs in for verification
#    And employee verifies loan application with customer application