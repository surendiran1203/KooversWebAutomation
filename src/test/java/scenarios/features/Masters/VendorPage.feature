
@test
@Surendiran  @Jagadish
@masters
@VendorPage
Feature: Create Vendor functionality


  @TC_Vendor_010    @SearchExistingVendorList @Sanity
      #TC_Vendor_010
    Scenario: TC_Vendor_010 Verify whether the User is able to search the existing Vendor list
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user should search city and see existing vendor list
    Then user should verify the vendor name


  @TC_Vendor_011    @DeleteExistingVendorList @Sanity
      #TC_Vendor_011
    Scenario: TC_Vendor_011 Verify whether the User is able to delete the existing Vendor list
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user should delete the existing vendor list
    Then user verify the alert message and click on ok button
    Then user should handle the alert message


  @TC_Vendor_012      @EditExistingVendorList @Sanity
      #TC_Vendor_012
    Scenario: TC_Vendor_012 Verify whether the User is able to edit the existing Vendor list
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user should edit existing line item
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
    Then user click on same as textbox for address
    Then user click on save button
    Then user see alerts message and click on Ok button


  @TC_Vendor_013    @AddNewVendorWithMandatoryFields  @Sanity
      #TC_Vendor_013
    Scenario: TC_Vendor_013 Verify whether the User is able to add new vendor with Mandatory Fields
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle Segment and Payment Terms
    Then user click on same as textbox for address
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_014       @AddNewVendorWithNecessaryFields @Smoke
      #TC_Vendor_014
    Scenario: TC_Vendor_014 Verify whether the User is able to add new vendor with Necessary Fields
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
    Then user click on same as textbox for address
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_015       @AddNewVendorWithEmptyFields
      #TC_Vendor_015
    Scenario: TC_Vendor_015 Verify whether the User is able to submit with empty form
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user click on save button
    Then user see Alert Message of Vendor
    Then user see the error message






  @TC_Vendor_016      @AddAccountDetails
         #TC_Vendor_016
  Scenario: TC_Vendor_016 Verify whether the User is able to add Account details in vendor screen.
    Given Log In to DMS
    When User clicks submit button
    Then user click on Vendor
      Then user click on Add Vendor
      Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
      Then user click on Account Details Tab
      Then user enter account details
      Then user click on save button
      Then user see alert message and clicks on Ok button


  @TC_Vendor_017      @AddAccountDetailsandDeclaration
         #TC_Vendor_017
  Scenario: TC_Vendor_017 Verify whether the User is able to add bank details and Declaration for Vendor.
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
    Then user click on Account Details Tab
    Then user enter account details
#    Then user click on Declaration tab
#    Then user select Document Type
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_018      @AddDeclarationWithoutAccountDetails
         #TC_Vendor_018
  Scenario: TC_Vendor_018 Verify whether the User is able to add  Declaration without entering bank details for Vendor.
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button

  @TC_Vendor_019      @AddDeclarationTypeMSME
         #TC_Vendor_019
  Scenario: TC_Vendor_019 Verify whether the User is able to add  Declaration for new Vendor.(MSME DECLARATION FORM)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_020      @AddDeclarationTypeCancelledCheque
         #TC_Vendor_020
  Scenario: TC_Vendor_020 Verify whether the User is able to add  Declaration for new Vendor.(CANCELLED CHEQUE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type Cancelled Cheque
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_021      @AddDeclarationTypeMSMECERTIFICATE
         #TC_Vendor_021
  Scenario: TC_Vendor_021 Verify whether the User is able to add  Declaration for new Vendor.(MSME CERTIFICATE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type MSME Certificate
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_022      @AddDeclarationTypeGSTCERTIFICATE
         #TC_Vendor_022
  Scenario: TC_Vendor_022 Verify whether the User is able to add  Declaration for new Vendor.(GST CERTIFICATE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
    Then user click on Account Details Tab
    Then user enter account details
    Then user click on save button
    Then user see alert message and clicks on Ok button


#  @TC_Vendor_017      @AddAccountDetailsandDeclaration
#         #TC_Vendor_017
#  Scenario: TC_Vendor_017 Verify whether the User is able to add bank details and Declaration for Vendor.
#    Given Log In to DMS
#    When User clicks submit button
#    When User click on Master option
#    Then user click on Vendor
#    Then user click on Add Vendor
#    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Account Details Tab
#    Then user enter account details
##    Then user click on Declaration tab
##    Then user select Document Type
##    Then user choose a file to upload
##    Then user see file upload alert message
#    Then user click on save button
#    Then user see alert message and clicks on Ok button


  @TC_Vendor_018      @AddDeclarationWithoutAccountDetails
         #TC_Vendor_018
  Scenario: TC_Vendor_018 Verify whether the User is able to add  Declaration without entering bank details for Vendor.
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button

  @TC_Vendor_019      @AddDeclarationTypeMSME
         #TC_Vendor_019
  Scenario: TC_Vendor_019 Verify whether the User is able to add  Declaration for new Vendor.(MSME DECLARATION FORM)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_020      @AddDeclarationTypeCancelledCheque
         #TC_Vendor_020
  Scenario: TC_Vendor_020 Verify whether the User is able to add  Declaration for new Vendor.(CANCELLED CHEQUE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type Cancelled Cheque
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_021      @AddDeclarationTypeMSMECERTIFICATE
         #TC_Vendor_021
  Scenario: TC_Vendor_021 Verify whether the User is able to add  Declaration for new Vendor.(MSME CERTIFICATE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type MSME Certificate
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_022      @AddDeclarationTypeGSTCERTIFICATE
         #TC_Vendor_022
  Scenario: TC_Vendor_022 Verify whether the User is able to add  Declaration for new Vendor.(GST CERTIFICATE)
    Given Log In to DMS
    When User clicks submit button
    When User click on Master option
    Then user click on Vendor
    Then user click on Add Vendor
    Then user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME
#    Then user click on Declaration tab
#    Then user select Document Type GST Certificate
#    Then user choose a file to upload
#    Then user see file upload alert message
    Then user click on save button
    Then user see alert message and clicks on Ok button


  @TC_Vendor_023 @FieldValidationInVendorAdd

  Scenario: TC_Vendor_023 User will verify the field validation gst number field
