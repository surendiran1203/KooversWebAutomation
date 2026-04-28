#@test @Account
Feature:  My Account

  @TC_MyAccount_001 @submit_form_without_entering_data  @Smoke  @Sanity
  Scenario:TC_MyAccount_001 Verify whether the user is able save form with out entering data in the text fields.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on My account dropdown in menu
    Then  User click on change Password option
    Then  User click on Save button



  @TC_MyAccount_002 @Current_password_and_new_password_and_wrong_Confirm_password @Smoke  @Sanity
  Scenario:TC_MyAccount_002 Verify if the user is provided correct current password and new password and wrong confirm password.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on My account dropdown in menu
    Then User click on change Password option
    Then User enter correct current password and new password and wrong confirm password in the text fields


  @TC_MyAccount_003 @Entering_new_password_and_wrong_Confirm_password_not_following_rules @Smoke  @Sanity
  Scenario:TC_MyAccount_003 Verify whether the user is entered New Password and confirm password is not as per following rules.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on My account dropdown in menu
    Then User click on change Password option
    Then User enter current password and new password and confirm password in the text fields


  @TC_MyAccount_changePassword_004 @change_password
  Scenario:TC_MyAccount_changePassword_004 Verify whether the user is able to change password for his account.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on My account dropdown in menu
    Then User click on change Password option
    Then User enter current password and new password and confirm password in the text field


  @TC_MyAccount_logout_005  @checking_Logout
  Scenario:TC_MyAccount_logout_005 Verify whether the User is able to  Logout the Account.
    Given Log In to DMS with new credentials
    When User clicks submit button
    Then  User click on My account dropdown in menu
    Then User click on logout button
