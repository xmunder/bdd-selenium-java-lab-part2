Feature: Drag and Drop

  Scenario: Swap the columns using drag and drop
    Given the user opens the drag and drop page
    Then column A is displayed on the left
    And column B is displayed on the right
    When the user drags column A to column B
    Then column B is displayed on the left
    And column A is displayed on the right
