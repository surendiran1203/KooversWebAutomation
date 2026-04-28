@test
@VendorDiscount_CustomerPriceList @Vplist
Feature: Customer PriceList.



  @TC_CustomerPriceList_015   @Create_New_Customer_PriceList
  Scenario:TC_CustomerPriceList_015 Verify whether the User is able to add/create new customer price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verifies alert message and click ok button


  @TC_CustomerPriceList_001   @View_Existing_Customer_PriceList_using_CustomerName
  Scenario:TC_CustomerPriceList_001 Verify whether the User is able to see existing customer price list with customer name.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User selects customer name and company branch and click search button
    Then User verifies the customer name along with price list number


  @TC_CustomerPriceList_002   @View_Existing_Customer_PriceList_Using_PriceList_number
  Scenario:TC_CustomerPriceList_002 Verify whether the User is able to see existing customer price list with Price list number.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number and company branch and click search button
    Then User verifies the price list name along with price list number



  @TC_CustomerPriceList_003   @View_Existing_CustomerPriceList_Using_CompanyBranch
  Scenario:TC_CustomerPriceList_003 Verify whether the User is able to see existing customer price list with Company branch.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verifies alert message and click ok button


  @TC_CustomerPriceList_004   @View_Existing_CustomerPriceList_using_Search_text_field
  Scenario:TC_CustomerPriceList_004 Verify whether the User is able to see existing customer price list with random data in search text field.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User verifies the price list name along with price list number


  @TC_CustomerPriceList_005   @Update_CustomerPriceList_Status_to_InActive
  Scenario:TC_CustomerPriceList_005 Verify whether the User is able to update the status of existing customer price list to InActive.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User Select update status to InActive of the line item
    Then User verifies the price list name along with price list number and line item status


  @TC_CustomerPriceList_006 @Update_CustomerPriceList_Status_to_Active
  Scenario:TC_CustomerPriceList_006 Verify whether the User is able to update the status of existing customer price list to Active.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User Select update status to Active of the line item
    Then User verifies the price list name along with price list number and line item status





  @TC_CustomerPriceList_007   @Update_CustomerPriceList_Status_to_Hold
  Scenario:TC_CustomerPriceList_007 Verify whether the User is able to update the status of existing customer price list to Hold.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User Select update status to Hold of the line item
    Then User verifies the price list name along with price list number and line item status




  @TC_CustomerPriceList_008   @Update_CustomerPriceList_Status_to_Cancelled
  Scenario:TC_CustomerPriceList_008 Verify whether the User is able to update the status of existing customer price list to Cancelled.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User Select update status to Cancelled of the line item
    Then User verifies the price list name along with price list number and line item status



  @TC_CustomerPriceList_012   @Edit_Existing_Customer_priceList
  Scenario:TC_CustomerPriceList_012 Verify whether the User is able to edit existing customer price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on edit icon in the Customer price list inquiry page
    Then User clicks on add button in a page
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User click on save button in customer price list inquiry page
    Then User Verifies update alert message in customer price list inquiry page




  @TC_CustomerPriceList_013   @Delete_Existing_Customer_PriceList
  Scenario:TC_CustomerPriceList_013 Verify whether the User is able to edit and delete existing customer price list using search text field.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on edit icon in the Customer price list inquiry page
    Then User clicks on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User click on Delete icon
    Then User Verify alert message of price list line item deleted
    Then User click on save button in customer price list inquiry page
    Then User Verifies update alert message in customer price list inquiry page

#issue:-showing system error while edit pricelist.
  @TC_CustomerPriceList_014   @Edit_Discount_In_Existing_Customer_PriceList
  Scenario:TC_CustomerPriceList_014 Verify whether the User is able to edit Discount % in existing customer price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on edit icon in the Customer price list inquiry page
    Then User modify the discount of line item
    Then User click on save button in customer price list inquiry page
    Then User Verifies update alert message in customer price list inquiry page


  @TC_CustomerPriceList_016   @edit_existing_Customer_with_different_Customer_Existing_price_list
  Scenario:TC_CustomerPriceList_016 Verify whether the User is able to edit existing Customer with different Customer in Customer price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on edit icon in the Customer price list inquiry
    Then User modify customer name and save line item for the new customer
    Then User click on save button in customer price list inquiry page
    Then User Verifies update alert message in customer price list inquiry page


#requirment removed like before company branch is thier currently removed
#  @TC_CustomerPriceList_017   @edit_existing_CompanyBranch_with_different_CompanyBranch_Existing_price_list
#  Scenario:TC_CustomerPriceList_017 Verify whether the User is able to edit existing Company Branch with different Company Branch in Customer price list.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on Customer Price List Option in vendor section of the menu
#    Then User click on Add button in page
#    Then User enter price list name and click on add button
#    Then User select main category and sub category in add price list popup in customer price list
#    Then User enter discount and click ok button
#    Then User selects the company branch and select customer and click save button
#    Then User verify alert message of price List save successfully
#    Then User enter price list number in the search text field
#    Then User click on edit icon in the Customer price list inquiry page
##    Then User modify company branch in price list inquiry page
#    Then User click on save button in customer price list inquiry page
#    Then User Verifies update alert message in customer price list inquiry page



  @TC_CustomerPriceList_009   @Copy_ExistingCustomerPriceListOfRegular_to_NewCustomer
  Scenario:TC_CustomerPriceList_009 Verify whether the User is able to Copy the feature  of existing customer price list with price list type as Regular.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on Copy feature button in line item
    Then User enter price list name and select company branch and select customer
    Then User click on save button in customer price list inquiry page
    Then User verifies alert message of copy feature of price list
#
#
#
#
  @TC_CustomerPriceList_010 @Copy_ExistingCustomerPriceListOfInsurance_to_NewCustomer
  Scenario:TC_CustomerPriceList_010 Verify whether the User is able to Copy the feature  of existing customer price list with price list type as Insurance.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on Copy feature button in line item
    Then User enter price list name and select price list type and select company branch and select customer
    Then User click on save button in customer price list inquiry page
    Then User Verifies update alert message in customer price list inquiry page





  @TC_CustomerPriceList_011   @Delete_LineItem_in_CopyOf_existingCustomerPriceList
  Scenario:TC_CustomerPriceList_011 Verify whether the User is able to delete brand items from Copy Feature for existing customer price list.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Customer Price List Option in vendor section of the menu
    Then User click on Add button in page
    Then User enter price list name and click on add button
    Then User select main category and sub category in add price list popup in customer price list
    Then User enter discount and click ok button
    Then User selects the company branch and select customer and click save button
    Then User verify alert message of price List save successfully
    Then User enter price list number in the search text field
    Then User click on edit icon in the Customer price list inquiry page
    Then User click on Delete icon
    Then User Verify alert message of price list line item deleted


