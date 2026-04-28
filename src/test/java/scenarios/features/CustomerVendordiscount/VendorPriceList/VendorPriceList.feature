@test @VendorDiscount_VendorPriceList @Vplist

Feature: Vendor PriceList
#issue:-System error is showing while creating the vendor pricelist.
  @TC_VendorPriceList_018   @Create_NewVendorPriceList
  Scenario:TC_VendorPriceList_018 Verify whether the User is able to add/create new vendor price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page

#issue:-showing system error while creating.
  @TC_VendorPriceList_019   @View_Created_VendorPriceList_usingVendorName
  Scenario:TC_VendorPriceList_019 Verify whether the User is able to see existing Vendor list with Vendor name.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name and click search button
    Then User verifies the price list details along with vendor name



  @TC_VendorPriceList_020 @View_Created_VendorPriceList_usingPriceNumber
  Scenario:TC_VendorPriceList_020 Verify whether the User is able to see existing Vendor list with Price number.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter price number and click search button
    Then User verifies the price list details along with price number


  @TC_VendorPriceList_021   @View_Created_VendorPriceList_UsingSearch_Text_field
  Scenario:TC_VendorPriceList_021 Verify whether the User is able to see existing vendor price list with random data in search text field.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search bar
    Then User verifies the price list details along with vendor name

#issue:-when i click search only showing after creating vendor list.
#  @TC_VendorPriceList_022   @Update_PriceList_status_InActive
#  Scenario:TC_VendorPriceList_022 Verify whether the User is able to update the status of existing Vendor price list to InActive.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on vendor price list option in the vendor section in menu
##    Then User click on vendor price list option in the vendor menu
#    Then User click on add button in price list inquiry page
#    Then User enter price list name and click add button
#    Then User select main category and sub category in add price list popup
#    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
#    Then User enter vendor name and click save button
#    Then User verifies an alert message and click ok button in price list page
#    Then User enter vendor name in the search bar
#    Then User verifies the price list details along with vendor name
#    Then User click on update status button and select status is inactive
#    Then User verify the alert message of update status of vendor price list


#issue
  @TC_VendorPriceList_023   @Update_PriceList_status_Active
  Scenario:TC_VendorPriceList_023 Verify whether the User is able to update the status of existing Vendor price list to Active.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search bar
    Then User verifies the price list details along with vendor name
    Then User click on update status button and select status is active
    Then User verify the alert message of update status of vendor price list


  @TC_VendorPriceList_024   @Update_PriceList_status_Hold
  Scenario:TC_VendorPriceList_024 Verify whether the User is able to update the status of existing Vendor price list to Hold.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search bar
    Then User verifies the price list details along with vendor name
    Then User click on update status button and select status is Hold
    Then User verify the alert message of update status of vendor price list

#issue
  @TC_VendorPriceList_025   @Update_PriceList_status_cancelled
  Scenario:TC_VendorPriceList_025 Verify whether the User is able to update the status of existing Vendor price list to Cancelled.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
#    Then User click on vendor price list option in the vendor menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search bar
    Then User verifies the price list details along with vendor name
    Then User click on update status button and select status is cancelled
    Then User verify the alert message of update status of vendor price list



  @TC_VendorPriceList_026    @Copy_priceList_to_Existing_Vendor
  Scenario:TC_VendorPriceList_026 Verify whether the User is able to Copy the feature  of existing Vendor price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor menu option
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search text field
    Then User click on copy feature button and edit the discount of existing price list
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button in page
    Then User verifies an alert message and click ok button in price list page

#issue
  @TC_VendorPriceList_027    @Delete_LineItem_IN_PriceList
  Scenario:TC_VendorPriceList_027 Verify whether the User is able to delete brand items from Copy Feature for existing Vendor price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search text field
    Then User verify the price list details along with vendor name
    Then User click on edit icon in the price list inquiry page
    Then User click on add button in price list page
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User click on Delete icon in price list page
    Then User Verify the alert message of price list line item deleted

# issue
  @TC_VendorPriceList_028   @Edit_Existing_Vendor_PriceList
  Scenario:TC_VendorPriceList_028 Verify whether the User is able to edit existing Vendor price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search text field
    Then User click on edit icon in the price list inquiry page
    Then User click on add button in price list page
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User click on save button in page
    Then User verifies alert message of save price list




  @TC_VendorPriceList_029   @Delete_LineItem_In_Existing_vendor_priceList
  Scenario:TC_VendorPriceList_029 Verify whether the User is able to delete existing Vendor price list using search text field.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search text field
    Then User click on edit icon in the price list inquiry page
    Then User click on add button in price list page
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User click on Delete icon in price list page
    Then User Verify the alert message of price list line item deleted


  @TC_VendorPriceList_030   @Edit_Discount_In_Existing_PriceList
  Scenario:TC_VendorPriceList_030 Verify whether the User is able to edit Discount % in existing Vendor price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on vendor price list option in the vendor section in menu
    Then User click on add button in price list inquiry page
    Then User enter price list name and click add button
    Then User select main category and sub category in add price list popup
    Then User enter discount and pd and Tod and cd for required material type and brand and click ok button
    Then User enter vendor name and click save button
    Then User verifies an alert message and click ok button in price list page
    Then User enter vendor name in the search text field
    Then User verify the price list details along with vendor name
    Then User click on edit icon in the price list inquiry page
    Then User enter discount of particular line item
    Then User click on save button in page
    Then User verifies an alert message and click ok button in price list page

