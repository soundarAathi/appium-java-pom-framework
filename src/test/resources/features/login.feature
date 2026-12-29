Feature: Mobile application login

  As a mobile application user
  I want to log in
  So that I can access the home screen

  @smoke @positive
  Scenario: Successful login
    Given the mobile application is launched
    When the user logs in with username "demo-user" and password "demo-password"
    Then the home screen should be displayed

  @negative
  Scenario: Login with invalid credentials
    Given the mobile application is launched
    When the user enters username "invalid-user" and password "wrong-password"
    And the user taps the login button
    Then the login error should contain "Invalid"

  @smoke
  Scenario: Login form accepts credentials before submission
    Given the mobile application is launched
    When the user enters username "demo-user" and password "demo-password"
    Then the home screen should be displayed
