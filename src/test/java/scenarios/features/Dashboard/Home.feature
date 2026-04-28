@Srinath @test @home @Customer3
@Customer
Feature: Home


  @TC_Home_001 @Refresh_Customer_list @Smoke  @Sanity
  Scenario:TC_Home_001 Verify if the user is able to refresh customer list under Home
    Given Log In to DMS
    When  User clicks submit button
    Then  User verify refresh customer list button is visible in homepage
    Then  User click on Refresh Customer list Button




#  @TC_Home_002  @Refresh_Workshop_list  @Smoke  @Sanity
#  Scenario:TC_Home_002 Verify if the user is able to refresh Workshop list under Home
#    Given Log In to DMS
#    When User clicks submit button
#    Then  User verify refresh workshop list button is visible in homepage
#    Then User click on Refresh Workshop list Button


