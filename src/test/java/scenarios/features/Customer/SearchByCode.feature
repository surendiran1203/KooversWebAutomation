@P @test @Customer3
Feature: search by code.

  @TC_SearchByCode_View_Customer_Name_001   @ViewCustomerDetails @Smoke  @Sanity
  Scenario:TC_SearchByCode_View_Customer_Name_001 Verify whether the User is able view specific customer details using search bar under Customer Search.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then User enter customer name in the searchbar
    Then  User click on view icon in inquiry page


  @TC_SearchByCode_View_Customer_Code_002   @UsingCustomerCodeViewCustomerDetails
  Scenario:TC_SearchByCode_View_Customer_Code_002 Verify whether the User is able to view Specific customer details using Customer Code.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter Customer code in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page


  @TC_SearchByCode_View_Customer_Name_003   @UsingCustomerNameViewCustomerDetails
  Scenario:TC_SearchByCode_View_Customer_Name_003 Verify whether the User is able to view Specific customer details using Customer Name
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter Customer Name in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page


  @TC_SearchByCode_View_Mobile_Number_004   @UsingMobileNumberViewCustomerDetails
  Scenario:TC_SearchByCode_View_Mobile_Number_004 Verify whether the User is able to view Specific customer details using Mobile Number
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter Mobile Number in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page



  @TC_SearchByCode_View_GSTIN_005   @UsingGSTINViewCustomerDetails
  Scenario:TC_SearchByCode_View_GSTIN_005 Verify whether the User is able to view Specific customer details using GSTIN
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter GSTIN Number in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page

  @TC_SearchByCode_View_City_006  @UsingCityViewCustomerDetails
  Scenario:TC_SearchByCode_View_City_006 Verify whether the User is able to view Specific customer details using City
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter City in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page


  @TC_SearchByCode_View_007   @UsingCustomerCodeCustomernameMobilenumberGSTINCityViewCustomerDetails @Smoke  @Sanity
  Scenario:TC_SearchByCode_View_007 Verify whether the user is able to view specific customer details using provided fields in the Customer Inquiry page under Search By Code.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter customer code and customer name and mobile number and GSTIN and City in the Customer Inquiry page
    Then  User click on Search button
    Then  User click on view icon in inquiry page

  @TC_SearchByCode_View_008   @Usingsearchbarviewcustomerdetails
  Scenario:TC_SearchByCode_View_008 Verify whether the User is able view specific customer details using search bar under Search By Code.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
    Then User enter Credit Outstanding Limit and Credit Outstanding Days
    Then User enters Address and state and pin code and  vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first name and last name and email and Telephone number and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation of all fields and click ok button
    Then User click on Refresh Customer list Button in customer page
    Then  User click on Search By code option
    Then  User enter City in  Customer Inquiry page
    Then  User click on Search button
    Then User enter customer name in the searchbar
    Then  User click on view icon in inquiry page





#  @TC_SearchByCode_deactivate_009   @Deactivate_customer
#  Scenario:TC_SearchByCode_deactivate_009 Verify whether the User is able to deactivate the customer using provided fields search and using search bar under search by code.
#    Given Log In to DMS
#    When User clicks submit button
#    Then  User click on Customer option
#    Then User click on Add customer Button
#    Then User enters Name and Customer Category and Koovers Category and Description and contact Number
#    Then User enter new koovers category and Primary Service Offered and Secondary Service Offered
#    Then User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id
#    Then User enter Credit Outstanding Limit and Credit Outstanding Days
#    Then User enters Address and state and pin code and  vehicleSegment and status
#    Then User clicks on same as billing address checkbox
#    And  User clicks on Contacts Tab
#    And  User clicks on Contacts plus icon
#    Then User enters first name and last name and email and Telephone number and mobile number
#    And  User clicks on Ok button
#    Then User click on save button in a page
#    Then User verify the alert message of customer creation of all fields and click ok button
#    Then User click on Refresh Customer list Button in customer page
#    Then  User click on Search By code option
#    Then  User enter Customer code in the Customer Inquiry page
#    Then  User click on Search button
#    Then  User click on  De-activate button in inquiry page
#    Then  User verify the customer deactivated alert message and click ok button




  #removed from the requirement

#  @TC_SearchByCode_delete_016   @Deletecustomer
#  Scenario:TC_SearchByCode_delete_016 Verify whether the User is able to Delete the created  Customer under Customer[New].
#    Given Log In to DMS
#    When User clicks submit button
#    Then  User click on Customer option
#    Then User click on Add customer Button
#    Then User enters Name and Koovers Category and Contact Number and New koovers Category and City
#    Then User enter Address and state and pin code and phone number and vehicleSegment and status
#    Then User clicks on same as billing address checkbox
#    And  User clicks on Contacts Tab
#    And  User clicks on Contacts plus icon
#    Then User enters first_name and mobile number
#    And  User clicks on Ok button
#    Then User click on save button in a page
#    Then User verify the alert message of customer creation and click ok button
#    Then User click on Refresh Customer list Button in customer page
#    Then User enter customer name in searchbar
#    Then User click on delete icon in the customer inquiry screen
#    Then User verify the customer delete alert message and click ok button