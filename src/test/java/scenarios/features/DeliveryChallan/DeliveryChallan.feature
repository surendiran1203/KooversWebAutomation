@test @DeliveryChallan @Teja

Feature: Delivery Challan

  @TC_DeliveryChallan_012 @SelectDifferentCompanyBranchOfOtherStates
  Scenario: TC_DeliveryChallan_012 Verify whether the User is able to select Different company branch of others states
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter customer name
    And User click on NewDc Button
    And User select other company state branch
    Then user should see customer  state and company branch does not match alert



  @TC_DeliveryChallan_011 @ViewExistingDCUsingDCNumber  @Smoke
  Scenario: TC_DeliveryChallan_011 Verify whether the User is able to find existing Delivery Challan details using DC Number.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter customer name
    And User click on NewDc Button
    And User enters all necessary Details
    And User click save Button in Delivery challan page
    Then user should see Invoice created successfully alert
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    Then Verify if the user is able to see the challan


  @TC_DeliveryChallan_005 @CancelExistingDeliveryChallan
  Scenario: TC_DeliveryChallan_005 Verify whether the User is able to Cancel the existing Delivery Challan Invoice.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on view button in delivery challan page
    And User click on cancel invoice button in page
    And User enter comments and click save
    Then user should see Invoice cancelled successfully alert




  @TC_DeliveryChallan_009  @CreateDeliveryChallan @Smoke  @Sanity
  Scenario: TC_DeliveryChallan_009  Verify whether the User is able to Create New DC with Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter customer name
    And User click on NewDc Button
    And User enters all necessary Details
    And User click save Button in Delivery challan page
    Then user should see Invoice created successfully alert
    And verify if the created delivery challan number exists


  @TC_DeliveryChallan_002 @ViewExistingDeliveryChallan  @Sanity
  Scenario: TC_DeliveryChallan_002 Verify whether the User is able to View the existing Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter customer name
    And User click on NewDc Button
    And User enters all necessary Details
    And User click save Button in Delivery challan page
    Then user should see Invoice created successfully alert
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on view button in delivery challan page
    And Verify if the user can view the customer details


  @TC_DeliveryChallan_001 @ViewExistingDeliveryChallanBasedOnDates  @Sanity
  Scenario: TC_DeliveryChallan_001 Verify whether the User is able to find existing Delivery Challan details using FROM DATE and TO DATE
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter customer name
    And User enter challan number
    And User click on search button in delivery challan page
    And verify if the existing delivery challan number exists




  @TC_DeliveryChallan_006 @EditExistingDeliveryChallanDetails @Sanity
  Scenario:  TC_DeliveryChallan_006 Verify whether the User is able to Edit the existing Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on Edit button in delivery challan page
    And User edit the details
    And User click save Button
    Then user should see Invoice updated successfully alert


  @TC_DeliveryChallan_008 @VerifyPrintPickListDC  @Sanity
  Scenario: TC_DeliveryChallan_008 Verify whether the User is able to Print(Pick List) the existing Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on view button in delivery challan page
    And User click on print picklist
    And verify the url of picklist print window


  @TC_DeliveryChallan_007 @VerifyPrintRegularDC
  Scenario: TC_DeliveryChallan_007 Verify whether the User is able to Print(Regular) the existing Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on view button in delivery challan page
    And User click on print regular
    And verify the url of Regular print window


  @TC_DeliveryChallan_003 @UpdateChallanAsDelivered @Sanity
  Scenario: TC_DeliveryChallan_003 Verify whether the User is able to Update (delivered) the existing Delivery Challan details.
    Given Log In to DMS with Koovers Branch user type
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Delivery challan
    And User enter challan number
    And User click on search button in delivery challan page
    And User click on view button in delivery challan page
    And User click on update in delivery challan page
    Then user should see Item status updated successfully alert

