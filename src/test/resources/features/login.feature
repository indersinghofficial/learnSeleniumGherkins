Feature: testing login functionality

  @Regression
  Scenario: Invalid login with incorrect credentials
    Given user is on OrangeHRM login page
    When user enters username "invalidUser" and password "wrongPass"
    Then an error message "Invalid credentials" should be displayed


  Scenario: Empty username and password
    Given user is on OrangeHRM login page
    When user clicks on login button
    Then username required message is displayed
    And password required message is displayed
