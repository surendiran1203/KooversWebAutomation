@P @test @Customer3


Feature: Customer


  @TC_Customer_mandatory_fields_010   @CreateCustomerMandatoryfields
  Scenario:TC_Customer_mandatory_fields_010 Verify if user is able to create a customer using mandatory fields
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Koovers Category and Contact Number and New koovers Category and City
    Then User enter Address and state and pin code and phone number and vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first_name and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation and click ok button


  @TC_Customer_all_fields_011   @Createcustomerallfields @Smoke  @Sanity
  Scenario:TC_Customer_all_fields_011 Verify if user is able to create a customer using all fields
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


  @TC_Customer_012  @CreateCustomerWithoutenteringcontactdetails
  Scenario:TC_Customer_012 Verify whether the User is able to create a New Customer using mandatory fields without entering contact details.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Koovers Category and Contact Number and New koovers Category and City
    Then User enter Address and state and pin code and phone number and vehicleSegment and status
    Then User clicks on same as billing address checkbox
    Then User clicks on save button and able to view error message


  @TC_Customer_013  @Submitformwithoutenteringdetails
  Scenario:TC_Customer_013 Verify if the user is able submit form with out entering details.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User clicks on save button and able to view error messages in the fields

  @TC_Customer_014  @ViewCreatedcustomerdetails
  Scenario:TC_Customer_014 Verify whether the User is able to View the created Customer details under Customer[New].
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
    Then User click on Refresh Customer list Button in customer
    Then User enter customer name in the searchbar
    Then User click on view icon and verify customer details


  @TC_Customer_Edit_015   @EditCustomeraddGSTFile
  Scenario:TC_Customer_Edit_015 Verify whether the User is able to Edit and  add GST File into created  Customer details under Customer[New].
    Given Log In to DMS
    When User clicks submit button
    Then  User click on Customer option
    Then User click on Add customer Button
    Then User enters Name and Koovers Category and Contact Number and New koovers Category and City
    Then User enter Address and state and pin code and phone number and vehicleSegment and status
    Then User clicks on same as billing address checkbox
    And  User clicks on Contacts Tab
    And  User clicks on Contacts plus icon
    Then User enters first_name and mobile number
    And  User clicks on Ok button
    Then User click on save button in a page
    Then User verify the alert message of customer creation and click ok button
    Then User click on Refresh Customer list Button in customer
    Then User enter customer name in the searchbar in the inquiry screen
    Then User click on edit icon in the customer inquiry screen
    Then User click on GST File tab in the add customer page
    Then User select Document Type from the dropdown list
    And User click on choose file button and click upload image button
    Then User verify the update alert message and click ok button
    And User click on View icon in the add customer page for viewing uploaded GST
    Then User click on save button in a page
    Then User verify the customer update alert message and click ok button













