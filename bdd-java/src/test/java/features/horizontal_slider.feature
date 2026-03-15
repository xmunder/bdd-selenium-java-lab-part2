Feature: Horizontal Slider

  Scenario: Update the value when moving the horizontal slider
    Given the user opens the horizontal slider page
    When the user moves the slider 2 steps to the right
    Then the slider value increases
    When the user moves the slider 1 steps to the left
    Then the slider value decreases
