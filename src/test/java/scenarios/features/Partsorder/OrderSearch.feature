@1 @test @PartsOrderSearch @PartsOrderp
Feature: OrderSearch
#issue i need to check this one
#  @TC_Order_Search_view_order_status_regular_017  @ViewOrders_BasedOn_Status
#  Scenario:TC_Order_Search_view_order_status_regular_017 Verify if the user is able to view orders based on Status under order Inquiry of regular section
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on PartOrder option
#    Then User click on Order search Option
#    Then User view order details based on selected status
#    Then User select the Update status to cancelled and enter remarks
#    Then User verifies the update alert message and click ok button


  @TC_Order_Search_Update_005   @Edit_Created_orderDetails  @Sanity
  Scenario:TC_Order_Search_Update_005 Verify if the user is able to Update order details Under Parts order section using Order Search Option.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
    Then User select Assign To from DropdownList
    Then User Click On Actions Dropdown and click on Update option in the update order details page
    Then User verifies the update alert message and click ok button



  @TC_Order_Search_Add_item_common_items_006    @AddItem_UsingCommonItems @Sanity
  Scenario:TC_Order_Search_Add_item_common_items_006 Verify if the user is able to Add item using Common Items Under Parts order section using Order Search Option.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on PartOrder option
    Then User click on Order search Option
#    Then User enter OrderNumber in the searchBar
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
    Then User click on add item option in actions dropdown button
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User verifies the update alert message and click ok button






  @TC_Order_Search_Add_item_car_spares_007    @AddItem_UsingCarSpares @Smoke  @Sanity
  Scenario:TC_Order_Search_Add_item_car_spares_007 Verify if the user is able to Add item using cars spares and Using select vehicle  Under Parts order section using Order Search Option.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on PartOrder option
    Then User click on Order search Option
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
#    Then User enter OrderNumber in the searchBar
#    Then User Click on Edit icon in the Order Search Page
    Then User click on add item option in actions dropdown button
    Then User click on Select Vehicle button in add material popup
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button in page
    Then User click on add button in the add material popup
    Then User click on save button in the add material popup
    Then User verifies the update alert message and click ok button
    Then User clicks on Back Button in Update order page


  @TC_Order_Search_Add_item_vehicle_number_008    @AddItem_UsingCarSpares_vehicleNumber @Sanity
  Scenario:TC_Order_Search_Add_item_vehicle_number_008 Verify if the user is able to Add item using cars spares and Using Vehicle Number Under Parts order section using Order Search Option.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on PartOrder option
    Then User click on Order search Option
#    Then User enter OrderNumber in the searchBar
#    Then User click on Edit icon in the list
#    Then User Click on Edit icon in the Order Search Page
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
    Then User click on add item option in actions dropdown button
    Then User enter vehicle number in the add material popup
    Then User clicks Search icon
    Then User enter Part name and click search button in page
    Then User click on add button in  add material popup page
    Then User click on save button in the add material popup
    Then User verifies the update alert message and click ok button
    Then User clicks on Back Button in Update order page

  @TC_Order_Search_Add_item_part_number_009   @AddItem_UsingPartNumber
  Scenario:TC_Order_Search_Add_item_part_number_009 Verify if the user is able to Add item using  Part Number  Under Parts order section using Order Search Option.
    Given Log In to DMS
    When User clicks submit button
    Then  User click on PartOrder option
    Then User click on Order search Option
    Then User enter OrderNumber in the searchBar
#    Then User click on Edit icon in the list
#    Then User Click on Edit icon in the Order Search Page
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
    Then User click on add item option in actions dropdown button
    Then User click on part number option in add material popup
    Then User enter part number and click search button
    Then User click on save button in the add material popup
    Then User verifies the update alert message and click ok button
    Then User clicks on Back Button in Update order page

#  requirement removed only select all line items to display like check box removed
#  @TC_Order_Search_view_print_order_010   @View_order_Using_Print
#  Scenario:TC_Order_Search_view_print_order_010 Verify if the user is able to view Order confirmed Print  by selecting One create order Under Parts order section using Order Search Option.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on PartOrder option
#    Then User click on Order search Option
#    Then User enter OrderNumber in the searchBar
#    Then User click on Edit icon in the list
#    Then User enter vendor name in update order details
#    Then User Click On Actions Dropdown and click on Update option in the update order details page
#    Then User verifies the update alert message and click ok button
#    Then User click on one item checkbox in the list
#    Then User click on print icon in the action dropdown button
#    Then User verifies the order details present in the page

  @TC_Order_Search_view_print_multiple_orders_011   @View_MultipleOrders_usingPrint
  Scenario:TC_Order_Search_view_print_multiple_orders_011 Verify if the user is able to view ordered confirmed Print of  created orders under parts order section using order search option.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
#    Then User enter OrderNumber in the search
#    Then User enter vendor Name in the update order details page
    Then User Click On Actions Dropdown and click on Update option in the update order details page
    Then User verifies the update alert message and click ok button
#    Then User click on second item checkbox in the list
    Then User click on print icon in the action dropdown button
    Then User verifies the order details present in the page


  @TC_Order_Search_view_Stock_available_012   @View_Stock_available
  Scenario:TC_Order_Search_view_Stock_available_012 Verify if the user is able to view stock available details of created orders under Order inquiry page.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
#    Then User enter OrderNumber in the searchBar
#    Then User click on Edit icon in the list
#    Then User Click on Edit icon in the Order Search Page
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
#    Then User click on stock availability button
    Then User verifies the details of products shown nearest company Branch and click close icon



  @TC_Order_Search_error_Messages_013 @Mandatory_fields_error_messages_CreateOrder  @Smoke  @Sanity
  Scenario:TC_Order_Search_error_Messages_013 Verify if the user is able to click add item under Create order page of under parts order section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Create Order Page and verifies the title of the page
    Then User click on add item button with out entering mandatory details
    Then User verify  error-messages of mandatory fields
    Then User enter enquiryNo More than twenty characters in the Create order page
    Then User Verify the error message in the create order page



  @TC_Order_Search_payment_details_014  @View_PaymentDetails_Customer @Sanity
  Scenario:TC_Order_Search_payment_details_014 Verify if the user is able to view Payment details of specific customer under create order page of under parts order section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Create Order Page and verifies the title of the page
    Then User select name from auto suggestions
    Then User click on Payment Details Button
    Then User verify the paymentType and no.of days and limit and outstanding amount of particular customer



#issue:-not get details while searching using enquiry no
#  @TC_Order_Search_Insurance_orders_016 @View_Created_Insurance_order
#  Scenario:TC_Order_Search_Insurance_orders_016 Verify if the user is able to view created insurance orders under insurance section.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on Orders  Option
#    Then User click on Estimate Enquiry search option page
#    Then User click Insurance option
#    Then User click on enter enquiry number in the search bar in insurance estimate order search
#    Then User click the edit icon in the page
#    Then User Click on Create Order Checkbox in Edit Estimate Order page
#    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
#    Then User click Override and save order button
#    Then User Verifies an alert message and Click Ok button
#    Then User clicks on Insurance Tab option
#    Then User click  Search button in the order Inquiry page
#    Then User Click on Edit icon in the Order Inquiry Page
#    Then User select Assign To from DropdownList
#    Then User Click On Actions Dropdown and click on Update option in the update order details page
#    Then User verifies the update alert message and click ok button







  @TC_Order_Search_view_order_enquiry_Number_regular_018  @Using_Enquiry_number_View_Create_order
  Scenario:TC_Order_Search_view_order_enquiry_Number_regular_018 Verify if the user is able to view Create order based on Enquiry number Under order inquiry of regular section
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    Then User enter enquiryNumber and click search Button







  @TC_Order_Search_Create_order_regular_019   @UsingOrderSearch_CreateOrder
  Scenario:TC_Order_Search_Create_order_regular_019 Verify if the user is able to create order using order inquiry page of  regular section
    Given Log In to DMS
    When User clicks submit button
    Then User click on Order search Option in header menu in page
    Then User clicks on New Order Button in order inquiry page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup page
    Then User click on save order button in the order page
    Then User verifies the alert message and click ok button







#issue:-not able get details searching using enquiry number
#  @TC_Order_Search_view_order_status_Insurance_020  @View_InsuranceOrder_basedOn_Status
#  Scenario:TC_Order_Search_view_order_status_Insurance_020 Verify if the user is able to view Insurance orders based on status under order inquiry of insurance section.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on Orders  Option
#    Then User click on Estimate Enquiry search option page
#    Then User click Insurance option
#    Then User click on enter enquiry number in the search bar in insurance estimate order search
#    Then User click the edit icon in the page
#    Then User Click on Create Order Checkbox in Edit Estimate Order page
#    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
#    Then User click Override and save order button
#    Then User Verifies an alert message and Click Ok button
#    Then User clicks on Insurance Tab option
#    Then User view order details based on select status





#issue:-not able get details searching using enquiry number
#  @TC_Order_Search_view_order_enquiry_Number_update_Insurance_021  @View_InsuranceOrder_BasedOn_EnquiryNumber
#  Scenario:TC_Order_Search_view_order_enquiry_Number_update_Insurance_021 Verify if the user is able to view created order based on Enquiry number Under order inquiry of insurance section
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on Orders  Option
#    Then User click on Estimate Enquiry search option page
#    Then User click Insurance option
#    Then User click on enter enquiry number in the search bar in insurance estimate order search
#    Then User click the edit icon in the page
#    Then User Click on Create Order Checkbox in Edit Estimate Order page
#    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
#    Then User click Override and save order button
#    Then User Verifies an alert message and Click Ok button
#    Then User clicks on Insurance Tab option
#    Then User enter enquiry Number and click search Button in the order inquiry page
#    Then User select the Update status is cancelled and enter remarks
#    Then User verifies the update alert message and click ok button


  @TC_Order_Search_view_region_044   @UsingOrderSearch_view_region
  Scenario:TC_Order_Search_view_region_044 Verify if the user is able to view the region in the order search screen in parts order
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    Then User select from and to dates in order inquiry page and click search button
    Then User select region from dropdown list in order inquiry page and click search button
    Then User verifies the line items displayed based on selection of region in order inquiry page


  @TC_Order_Search_Invaliddata_045   @Regressions
  Scenario Outline:TC_Order_Search_Invaliddata_045 Verify if the user is able to view Create order based on entered invalid Enquiry number Under order inquiry of regular section
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    And User enter invalid "<enquiryNumber>"
    Then User verifies invalid data exists in enquiry number field

    Examples:
      |enquiryNumber|
      |*&^%$####    |
      |TREWWSSSDD   |
      |----------   |

  @TC_Order_Search_Invaliddataedit_046   @Regressions
  Scenario Outline:TC_Order_Search_Invaliddataedit_046 Verify if the user is able to enter invalid data in update order details in order search option.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartOrder option
    Then User click on Order search Option
    Then User create order and click search button
    Then User Click on Edit icon in the Order Search Page
    And User enter invalid "<vehiclenum>" and "<comments>" and "<hsncode>"
    And User enter invalid "<partcode>" and "<Mrp>" and "<orderqty>" and "<inqty>" and "<remarks>"
    Then user verifies the invalid data exists in input fields

    Examples:
      |vehiclenum|comments|hsncode|partcode|Mrp|orderqty|inqty|remarks|
      |*&^%$$##$$%%| *&^%$$$$%%    |$%%##$$$$|$%%##$$$$$|$%%$|****&&^^|****&&^^|*&^%$$$$%%|
      |.....//|99999122333         | //////  |/////////|.....|#$%%S& |#$%% |///////   |
      |*&^%$$>>>&|*&^%$$$$....     |++++++++***|++++++++***|////|*&^%|*/%/#|.......   |




