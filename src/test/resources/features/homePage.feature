Feature: testing homepage functionality

  Scenario: Verify homepage after login
    Given user is on OrangeHRM login page
    When user enters username "Admin" and password "admin123"
    Then Dashboard element is displayed on screen