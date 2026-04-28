
@test
@Surendiran  @Jagadish
@masters
@TC_GenericMasterInquiry
Feature: Create Generic Master Inquiry functionality


  @TC_GenericMasterInquiry_042        @SearchExistingGenericMasterServiceUsingMasterCode  @Sanity
  Scenario: TC_GenericMasterInquiry_042  Verify whether the User is able to search the existing Generic Master services using Master code
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user select MasterCodeMaterial and click on search
    Then User enter data in search text field
    Then user verify the existing data


  @TC_GenericMasterInquiry_043        @SearchExistingGenericMasterServiceWithSearchTextField
  Scenario: TC_GenericMasterInquiry_043  Verify whether the User is able to search the existing Generic Master services with search text field.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user select MasterCodeMaterial and click on search
    Then User enter data in search text field
    Then user verify the existing data


  @TC_GenericMasterInquiry_044       @DeleteExistingGenericMasterService
  Scenario: TC_GenericMasterInquiry_044  Verify whether the User is able to delete  the existing Generic Master services.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user select MasterCodeMaterial and click on search
    Then user clicks on delete icon
    Then user see Delete and click on Ok
    Then user see Delete successfully deleted message


  @TC_GenericMasterInquiry_045      @EditExistingGenericMasterService
  Scenario: TC_GenericMasterInquiry_045  Verify whether the User is able to edit  the existing Generic Master services.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user select MasterCodeMaterial and click on search
    Then user clicks on edit icon
    Then user updates HSN_Code and click on save button
    Then user see AlertMessage


  @TC_GenericMasterInquiry_046        @AddGenericMasterForMaterialWithEmptyData
  Scenario: TC_GenericMasterInquiry_046 Verify whether the User is able to add/create new Generic Master for Material with empty data.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User click on save button and view error message


   @TC_GenericMasterInquiry_047     @AddGenericMasterForMaterialWithMandatoryData
  Scenario: TC_GenericMasterInquiry_047  Verify whether the User is able to add/create new Generic Master for Material with mandatory data.
    Given Log In to DMS
     When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then user enter the mandatory details Master_Code and HSN_Code
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_048      @AddGenericMasterForMaterialWithNecessaryData @Smoke  @Sanity
  Scenario: TC_GenericMasterInquiry_048 Verify whether the User is able to add/create new Generic Master for Material with necessary data.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then user enter the necessary details Master_Code and HSN_Code and Material_Name and Vehicle_Segment and Category
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_049       @AddGenericMasterForRegionWithEmptyData
  Scenario: TC_GenericMasterInquiry_049  Verify whether the User is able to add/create new Generic Master for Region with empty data.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Region from dropdown
    Then User click on save button and see error message


  @TC_GenericMasterInquiry_050        @AddGenericMasterForRegionWithMandatoryData
  Scenario: TC_GenericMasterInquiry_050  Verify whether the User is able to add/create new Generic Master for Region with mandatory field.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Region from dropdown
    Then user enter Location and City
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_051          @AddGenericMasterForRegionWithNecessaryData
  Scenario: TC_GenericMasterInquiry_051 Verify whether the User is able to add/create new Generic Master for Region with necessary field.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Region from dropdown
    Then user enter Location and City and State and Region and Pincode and Description
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_052                @AddGenericMasterForRackNumber
  Scenario: TC_GenericMasterInquiry_052 Verify whether the User is able to add/create new Generic Master for Rack Number.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Rack from dropdown
    Then user enter rack number
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_053            @AddGenericMasterForServiceType
  Scenario: TC_GenericMasterInquiry_053 Verify whether the User is able to add/create new Generic Master for Service Type.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Service from dropdown
    Then user enter service type
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_054        @AddGenericMasterForUserType
  Scenario: TC_GenericMasterInquiry_054 Verify whether the User is able to add/create new Generic Master for User Type.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_User from dropdown
    Then user enter user type
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_055        @AddGenericMasterForAppUserType
  Scenario: TC_GenericMasterInquiry_055 Verify whether the User is able to add/create new Generic Master for App User Type.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_App from dropdown
    Then user enter app user type
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_056          @AddGenericMasterForMainRegion
  Scenario: TC_GenericMasterInquiry_056 Verify whether the User is able to add/create new Generic Master for Main Region.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_main_region from dropdown
    Then user enter Main_Region and Region_Code for the main region
    Then User click on save button and see alert_message


  @TC_GenericMasterInquiry_057          @AddGenericMasterForTransportVendor
  Scenario: TC_GenericMasterInquiry_057 Verify whether the User is able to add/create new Generic Master for Transport Vendor.
    Given Log In to DMS
    When User clicks submit button
    When User click on Masters option
    Then User click on Generic Master Inquiry
    Then user clicks on Add Generic Master Button
    Then User select Master_Code_Transport from dropdown
    Then user enter vendor name for Transport vendor
    Then User click on save button and see alert_message
