
@test
@Surendiran  @Jagadish
@masters
@TC_OfferPackageInquiry
Feature: Create Offer Package Inquiry functionality


  @TC_OfferPackageInquiry_030       @CheckExistingOfferPackageByStatus  @Sanity
    #TC_OfferPackageInquiry_030
  Scenario: TC_OfferPackageInquiry_030 Verify whether the User is able to check the existing offer package by status
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User select status and click search button
    Then User enter valid details on search textfield search_text
    Then User should verify the line item of searched result




  @TC_OfferPackageInquiry_031       @DeleteExistingCustomer
    #TC_OfferPackageInquiry_031
  Scenario: TC_OfferPackageInquiry_031 Verify whether the User is able to delete existing customer
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User select status and click search button
    Then User click on delete icon
    Then user see alertMessage1 and clicks on Ok
    Then user see alertMessage2 successfully deleted message


  @TC_OfferPackageInquiry_032        @CreateNewCustomerWithEmptyFields  @Smoke
    #TC_OfferPackageInquiry_032
  Scenario: TC_OfferPackageInquiry_032  Verify whether the User is able to Add/create new customer with empty fields
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on Add button
    Then click on Save button and see error message



  @TC_OfferPackageInquiry_033        @CreateNewCustomerWithNecessaryFields
    #TC_OfferPackageInquiry_033
  Scenario: TC_OfferPackageInquiry_033  Verify whether the User is able to Add/create new customer with necessary fields.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on Add button
    Then User enter necessary fields
    Then user clicks on Save buttons
    Then user see successful alert message and click on OK button


  @TC_OfferPackageInquiry_034        @CreateNewCustomerWithMandatoryFields
    #TC_OfferPackageInquiry_034
  Scenario: TC_OfferPackageInquiry_034  Verify whether the User is able to Add/create new customer with Mandatory fields.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on Add button
    Then User enter mandatory fields
    Then user clicks on Save buttons
    Then user see successful alert message and click on OK button



  @TC_OfferPackageInquiry_035       @AbleToSearchExistingCustomerWithSearchTextField  @Sanity
    #TC_OfferPackageInquiry_035
  Scenario: TC_OfferPackageInquiry_035 Verify whether the User is able to search existing customer using search textfield
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on Add button
    Then User enter mandatory fields
    Then user clicks on Save buttons
    Then user see successful alert message and click on OK button
    Then User enter valid details on search textfield search_text
    Then User should verify the line item of searched result


  @TC_OfferPackageInquiry_036       @EditExistingCustomer @Sanity
    #TC_OfferPackageInquiry_036
  Scenario: TC_OfferPackageInquiry_036 Verify whether the User is able to edit existing customer
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on edit icon
    Then user edit Vehicle Segment and Brand from basic tab
    Then user clicks on Save buttons
    Then user verifies the notification message Alertmessages and click ok button


#  @TC_OfferPackageInquiry_037       @EditExistingCustomerForSamePROMOCODE
#  Scenario: TC_OfferPackageInquiry_037 Verify whether the User is able to Generate same  PROMOCODE for all existing customer.
#    Given Log In to DMS
#    When User clicks submit button
#    When User click on Masters option
#    Then user click on Offer Package Inquiry
#    Then User click on edit icon
#    Then user select type as Promocode
#    Then user should click on Customer List tab
#    Then user should select the product item textbox and click on Generate promocode
#    Then user clicks on Save buttons
#    Then user verifies the notification message Alertmessages and click ok button


#  @TC_OfferPackageInquiry_038       @EditExistingCustomerForDifferentPROMOCODE
#    #TC_OfferPackageInquiry_038
#  Scenario: TC_OfferPackageInquiry_038 Verify whether the User is able to Generate different  PROMOCODE for all existing customer.
#    Given Log In to DMS
#    When User clicks submit button
#    When User click on Masters option
#    Then user click on Offer Package Inquiry
#    Then User click on edit icon
#    Then user select type as Promocode
#    Then user should click on Customer List tab
#    Then user should select the product item textbox and click on Generate different promocode
#    Then user clicks on Save buttons
#    Then user verifies the notification message Alertmessages and click ok button


  @TC_OfferPackageInquiry_039       @AbleToAddTaxExistingCustomer @Sanity
    #TC_OfferPackageInquiry_039
  Scenario: TC_OfferPackageInquiry_039 Verify whether the User is able to add tax for existing customer
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on edit icon
    Then user edit Vehicle Segment and Brand from basic tab
    Then user click on Tax tab
    Then user click on Tax plus icon
    Then user enter Tax Name
    Then User click on Ok button
    Then user clicks on Save buttons
    Then user verifies the notification message Alertmessages and click ok button


  @TC_OfferPackageInquiry_040         @AbleToDeleteTaxExistingCustomer  @Sanity
    #TC_OfferPackageInquiry_040
  Scenario: TC_OfferPackageInquiry_040 Verify whether the User is able to delete tax for existing customer
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then user click on Offer Package Inquiry
    Then User click on edit icon
    Then user edit Vehicle Segment and Brand from basic tab
    Then user click on Tax tab
    Then user clicks delete icon
    Then user clicks on Save buttons
    Then user verifies the notification message Alertmessages and click ok button
