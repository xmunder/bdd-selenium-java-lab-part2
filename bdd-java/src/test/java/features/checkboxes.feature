Feature: Checkboxes

  Scenario: Update the state of both checkboxes
    Given the user opens the checkboxes page
    Then checkbox 1 is unchecked
    And checkbox 2 is checked
    When the user clicks checkbox 1
    And the user clicks checkbox 2
    Then checkbox 1 is checked
    And checkbox 2 is unchecked
