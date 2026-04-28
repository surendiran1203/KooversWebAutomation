@Srinath @test @login
Feature: Login

  @TC_Login_001 @login_with_valid_credentials  @Smoke @Sanity
  Scenario:TC_Login_001 Verify if user is able to login with valid credentials
    Given Log In to DMS
    When User clicks submit button
    Then User lands on home screen






  @TC_Login_002 @login_with_invalid_credentials
  Scenario:TC_Login_002 Verify if user is able to login with invalid credentials
    Given Log In to DMS with Invalid credentials
    When User click on submit button
    Then User verifies error messages


  @TC_Login_003 @login_without_entering_data
 Scenario:TC_Login_003 Verify if the user is able to submit form without entering data
     Given Log In to DMS with empty credentials
     When User click the submit button
     Then User verify field level error messages


  @TC_Login_004 @login_twice_same_browser @Smoke  @Sanity
 Scenario:TC_Login_004 Verify whether the User is able to Login into account using same browser Twice.
    Given Log In to DMS
    When User clicks submit button
    Then User opens new tab
    Then Log In to DMS
    Then User clicks submit button
    Then User verifies simultaneously login same browser twice
