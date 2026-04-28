
@test
@Surendiran  @Jagadish
@masters
@TC_Product_Category
Feature: Create Product Category functionality

   @TC_Product_Category_016       @SeeExistingMaterialUsingMainCategory @Sanity
   #TC_Product Category_016
  Scenario: TC_Product_Category_016 Verify whether the User is able to see existing materials/products using main Category
    Given Log In to DMS
     When User clicks submit button
    When User click on Masters option
    Then user click on products stock items
    Then user enters main category and click on search
     Then user should enter text on search textfield
     Then user verify the line item


    @TC_Product_Category_017    @SeeExistingMaterialUsingMainCategoryAndProductBrands @Smoke  @Sanity
    #TC_Product Category_017
  Scenario: TC_Product_Category_017 Verify whether the User is able to see existing materials/products using main Category and Product Brand
      Given Log In to DMS
      When User clicks submit button
      When User click on Masters option
      Then user click on products stock items
      Then user enters Main Category and Product Brand and click on search
      Then user should enter text on search textfields
      Then user verify the line items



    @TC_Product_Category_018    @SeeExistingMaterialUsingProductCode  @Sanity
    #TC_Product_Category_018
  Scenario: TC_Product_Category_018 Verify whether the User is able to see existing materials/products using Product Code.
      Given Log In to DMS
      When User clicks submit button
      When User click on Masters option
      Then user click on products stock items
      Then user enter Product Code and click on search
      Then user should enter text on search textfields
      Then user verify the line items


    @TC_Product_Category_019       @DeleteExistingMaterial  @Sanity
    #TC_Product_Category_019
  Scenario: TC_Product_Category_019 Verify whether the User is able to delete the existing product/material
    Given Log In to DMS
      When User clicks submit button
    When User click on Masters option
    Then user click on products stock items
    Then user enters main category and click on search
    Then user click on delete icon.
    Then user verify the alert message and click ok button
    Then user verify the alerts message and click ok button


#  @TC_Product_Category_020     @EditExistingMaterialForBasicTab
#  #TC_Product_Category_020
#  Scenario: TC_Product_Category_020 Verify whether the User is able to edit the existing product/material for Basic tab
#    Given Log In to DMS
#    When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user edit Main_Category and Sub_Category and Display_Sequence_No
#    Then user click on Save button
#    Then user verify the alert message and clicks ok button
#
#
#    @TC_Product_Category_021          @EditExistingMaterialForCompatibilityTab
#    #TC_Product_Category_021
#  Scenario: TC_Product_Category_021 Verify whether the User is able to edit the existing product/material for Compatibility Tab
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user click on Compatibility tab
#    Then user enter Vehicle_Make and Vehicle_Model and click on search
#    Then user select vehicle variant and click on Ok button
#    Then user click on Save button
#    Then user verify the alert message and clicks ok button
#
#
#    @TC_Product_Category_022      @EditExistingMaterialForPriceTab
#    #TC_Product_Category_022
#  Scenario: TC_Product_Category_022 Verify whether the User is able to edit the existing product/material for Price tab
#      Given Log In to DMS
#      When User clicks submit button
#      When User click on Masters option
#      Then user click on products stock items
#      Then user enters main category and click on search
#      Then user click on edit icon
#      Then user click on price tab
#      Then user edit price tab details MRP and Discount and Max_Discount
#      Then user click on Save button
#      Then user verify the alert message and clicks ok button
#
#
#    @TC_Product_Category_023        @EditExistingMaterialForTaxTab
#    #TC_Product_Category_023
#  Scenario: TC_Product_Category_023  Verify whether the User is able to edit the existing product/material for Tax tab
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user click on Tax tab
#    Then user click on Tax plus icon
#    Then user enters Tax Name
#    Then User click on Ok button
#    Then user click on Save button
#    Then user verify the notification message and click ok button
#
#
#    @TC_Product_Category_025           @EditExistingMaterialForAdditionalMRPTab
#    #TC_Product_Category_025
#  Scenario: TC_Product_Category_025 Verify whether the User is able to edit the existing product/material for Additional MRP tab
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user click on Additional MRP tab
#    Then user click on add button and enter Material_Type and Product_Brand and MRP
#    Then User click on Okay button.
#    Then user click on Save button
#    Then user verify the notification message and click ok button
#
#
#    @TC_Product_Category_026         @EditExistingMaterialForAlternateItemTab
#    #TC_Product_Category_026
#  Scenario: TC_Product_Category_026 Verify whether the User is able to edit the existing product/material for Alternate Items tab
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user click on Alternate Items
#    Then user click on Add icon
#    Then user enter part number and click on search icon
#    Then user select part number and click on Ok button
#    Then user clicks on Save button
#    Then user verify the notification message and click ok button


    @TC_Product_Category_027       @AddNewMaterialWithEmptyFields @Smoke  @Sanity
    #TC_Product_Category_027
  Scenario: TC_Product_Category_027 Verify whether the User is able to Add new product/material with empty fields
    Given Log In to DMS
      When User clicks submit button
    When User click on Masters option
    Then user click on products stock items
    Then user click on add material button
    Then user click on save without entering any data and should see error message


#    @TC_Product_Category_028         @AddNewMaterialWithNecessaryFields
#    #TC_Product_Category_028
#  Scenario: TC_Product_Category_028 Verify whether the User is able to Add new product/material with all necessary fields
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user click on add material button
#    Then user enters Main_Category and Sub_Category and Name and Code and HSN_Code and Vehicle_Segment and UOM and Is_Offer and Is_Fastmoving and Product_Brand
#    Then user click on Tax tab
#    Then user click on Tax plus icon
#    Then user enters Tax Name
#    Then User click on Ok button
#    Then user click on Save button
#    Then user verify the notification message and click ok button
#
#
#    @TC_Product_Category_029      @AddNewMaterialWithMandatoryFields
#    #TC_Product_Category_029
#  Scenario: TC_Product_Category_029 Verify whether the User is able to Add new product/material with all mandatory fields
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user click on add material button
#    Then user enters Main_Category and Sub_Category and Name and Code and HSN_Code and Vehicle_Segment
#    Then user click on Tax tab
#    Then user click on Tax plus icon
#    Then user enters Tax Name
#    Then User click on Ok button
#    Then user click on Save button
#    Then user verify the notification message and click ok button



#  @TC_Product_Category_024        @EditExistingMaterialForGalleryTab
#    #TC_Product_Category_024
#  Scenario: TC_Product_Category_024  Verify whether the User is able to edit the existing product/material for Gallery tab
#    Given Log In to DMS
#      When User clicks submit button
#    When User click on Masters option
#    Then user click on products stock items
#    Then user enters main category and click on search
#    Then user click on edit icon
#    Then user click on gallery tab










