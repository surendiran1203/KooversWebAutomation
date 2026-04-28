@Priya1 @test @PartsOrderp  @EstimateEnquirySearch
Feature: EstimateEnquirySearch

  @TC_Estimate_Enquiry_SearchInvaliddata_001  @Validation_Testing
  Scenario Outline:TC_Estimate_Enquiry_SearchInvaliddata_001 verify user entered invalid enquiry no in estimate order page
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    And user enter invalid data into enumber"<enquiryno>"
    Then Verify the Enquiry Number by providing different invalid data

    Examples:
      |enquiryno|
      |*&^&^^   |
    #  |TYYHHHHH |
     # |-9-8-8-7  |

  @TC_Create_EstimateOrder_usingCommonItems_002 @Validation_Testing
  Scenario Outline:Create_EstimateOrder_usingCommonItems_002 verify user entered invalid enquiry no in New Estimate Order page
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    And User enter invalid data into "<New Koovers Category>" and "<Vehicle Number>"
    Then verify New Koovers Category and Vehicle Number by providing different invalid data

    Examples:
      |New Koovers Category| Vehicle Number|
      |&^%$&%$%^&%         | ^%#$%#$#^$#$^$#|
     # |-8-9-9-7            |----------..... |
    #  |&^%&^%&^7654&%^^&%  |-^&%--*&^&*^^---|
    #  |7865675675          |...............  |

  @TC_Estimate_Enquiry_Search_Create_Estimate_order_car_spares_003 @Validation_Testing
  Scenario Outline:Estimate_Enquiry_Search_Create_Estimate_order_car_spares_003 Verify user entered invalid enquiry no in New Estimate Order page Add Material pop up
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User enter invalid data into "<VehicleNumber>" and "<Partname>" in add material page
    Then verify Vehicle Number and Part name by providing different invalid data
    Examples:
      |VehicleNumber|Partname|
      |^%#$%#$#^$#$$#|^%&%&%&^&&|
     # |-------.....  |----.....|
     # |..............|876876877|
      #|-^&%--*&^&*^^-|  '''  ''|

  @TC_Estimate_Enquiry_Search_Create_Estimate_order_car_spares_by_AddItem_004 @validation_Testing
  Scenario Outline:TC_Estimate_Enquiry_Search_Create_Estimate_order_vehicle_number_004 Verify user entered invalid enquiry no in New Estimate Order page Add Material pop up.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button
    Then User click on Add button in the add material popup
    And User enter invalid data into Quantity"<Quantity>"
    Then verify quantity_No by providing different invalid data
    Examples:
      |Quantity|
      |^^&^    |
     # |-----   |
      #|.       |


  @TC_Estimate_Enquiry_Search_Create_Estimate_order_part_number_005 @Validation_testing
  Scenario Outline:TC_Estimate_Enquiry_Search_Create_Estimate_order_part_number_005 Verify user entered invalid enquiry no in New Estimate Order page Add Material pop up
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User click on part number option in add material popup
    And User enter invalid data in PartNum "<PartNumber>"
    Then Verify PartNumber by providing different invalid data
    Examples:
      |PartNumber|
      |^^&^^%^&&*|
     # |--------  |
     # |8767857   |

  @TC_Estimate_Enquiry_Search_view_stock_edit_estimate_order_006 @Validation_testing
  Scenario Outline:TC_Estimate_Enquiry_Search_view_stock_edit_estimate_order_006 Verify user entered invalid details in edit estimate order page
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    And User enter invalid data in "<Vehicle_Number>","<Part_Code>","<Order_Qty>","<MRP>","<Discount>" and "<Remarks>"
    Then Verify Vehicle_Number,PartCode,Order_Qunatity,MRP,Discount and Remarks by providing different invalid data
    Examples:
      |Vehicle_Number|Part_Code|Order_Qty|MRP|Discount|Remarks|
      |^%$%^$#$%#%%  |^%$%^$#$%|^%$%^$#$%|^%$|^%$%^$#$|^%$%^$#$%#%%|
     # |--------------|---------|---------|---|--------|------------|
     # |..............|.........|yttrtrruy|ttu|yuyutyoi|............|

  @TC_Estimate_Enquiry_Search_Create_Estimate_order_common_items_022  @Create_EstimateOrder_usingCommonItems  @Smoke  @Sanity
  Scenario:TC_Estimate_Enquiry_Search_Create_Estimate_order_common_items_022 Verify if the user is able to create New Estimate Order using Estimate Order Search and by selecting common items under Estimate Enquiry Search.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User Click on Edit icon in Estimate Order Search Page
    Then User click on Upload Image icon in the estimate Order page
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button



  @TC_Estimate_Enquiry_Search_Create_Estimate_order_car_spares_023  @Create_EstimateOrder_usingCar_spares @Sanity
  Scenario:TC_Estimate_Enquiry_Search_Create_Estimate_order_car_spares_023 Verify if the user is able to create New Estimate Order using Estimate Order Search and by selecting car spares and Using select vehicle under Estimate Enquiry Search.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User click on Select Vehicle button in add material popup
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button
    Then User click on Add button in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User enter customer name in search bar in estimate order search page
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User Click on Create Order Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
    Then User select brand from dropdown list
    Then User Click On Save Order Button in the Create Order Page
    Then User Verifies an alert message and Click Ok button



  @TC_Estimate_Enquiry_Search_Create_Estimate_order_vehicle_number_024  @Create_estimateOrder_Using_CarSpares_VehicleNumber @Sanity
  Scenario:TC_Estimate_Enquiry_Search_Create_Estimate_order_vehicle_number_024 Verify if the user is able to create New Estimate Order using Estimate Order Search and by selecting car spares and Using  Vehicle Number under Estimate Enquiry Search.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User enter vehicle number in the add material popup
    Then User click on Search icon in add material popup
    Then User enter Part name and click search button in page
    Then User clicks on add button in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User Click on Create Order Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
    Then User Click On Save Order Button in the Create Order Page
    Then User Verifies an alert message and Click Ok button



  @TC_Estimate_Enquiry_Search_Create_Estimate_order_part_number_025   @Create_EstimateOrder_Using_PartNumber  @Sanity
  Scenario:TC_Estimate_Enquiry_Search_Create_Estimate_order_part_number_025 Verify if the user is able to create New Estimate Order using Estimate Order Search and by selecting Part Number under Estimate Enquiry Search.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User click on part number option in add material popup
    Then User enter part Number and click search button
    Then User click on add button in add material popup
    Then User click on save button in add material
    Then User enter customer name in the text field
    Then User click on save Order button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User Click on Create Order Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
    Then User Click On Save Order Button in the Create Order Page
    Then User Verifies an alert message and Click Ok button




  @TC_Estimate_Enquiry_Search_add_item_common_items_026   @Add_Item_Using_commonItems_Created_estimatedOrder  @Sanity
  Scenario:TC_Estimate_Enquiry_Search_add_item_common_items_026 Verify if the user is able to Add item using Common Items Under Estimate Enquiry Search section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User click on Plus icon in the edit estimate order page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User verifies the Items added alert message in the estimate order page
    Then User Click on Update Checkbox in Edit Estimate Order screen
    Then User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page
    Then User verifies the Items successfully added alert message in the estimate order page




  @TC_Estimate_Enquiry_Search_add_item_car_spares_027   @Add_item_Using_CapSpares_Created_Estimate_order
  Scenario: Verify if the user is able to Add item using cars spares and Using select vehicle  Under Estimate Enquiry Search section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User click on Select Vehicle button in add material popup
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button
    Then User click on Add button in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User click on Plus icon in the edit estimate order page
    Then User click on Select Vehicle button in add material popup
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button
    Then User click on Add button in the add material popup
    Then User click on save button in the add material popup
    Then User verifies the Items added alert message in the estimate order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User selects brand from dropdown list
    Then User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page
    Then User verifies the Items successfully added alert message in the estimate order page





  @TC_Estimate_Enquiry_Search_add_item_vehicle_number_028   @Add_Item_Using_CarSpares_VehicleNumber_Created_estimateOrder
  Scenario:TC_Estimate_Enquiry_Search_add_item_vehicle_number_028 Verify if the user is able to Add item using cars spares and Using Vehicle Number Under Estimate Enquiry Search section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User enter vehicle number in the add material popup
    Then User click on Search icon in add material popup
    Then User enter Part name and click search button in page
    Then User clicks on add button in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User click on Plus icon in the edit estimate order page
    Then User enter vehicle number in the add material popup
    Then User click on Search icon in add material popup
    Then User enter Part name and click search button in page
    Then User clicks on add button in the add material popup
    Then User click on save button in the add material popup
    Then User verifies the Items added alert message in the estimate order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page
    Then User verifies the Items successfully added alert message in the estimate order page



  @TC_Estimate_Enquiry_Search_add_item_part_number_029  @AddItem_Using_PartNumber_Created_EstimateOrder
  Scenario:TC_Estimate_Enquiry_Search_add_item_part_number_029 Verify if the user is able to Add item using Part Number  Under Estimate Enquiry Search section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    Then User click on part number option in add material popup
    Then User enter part Number and click search button
    Then User click on add button in add material popup
    Then User click on save button in add material
    Then User enter customer name in the text field
    Then User click on save Order button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User click on Plus icon in the edit estimate order page
    Then User click on part number option in add material popup
    Then User enter part Number and click search button
    Then User click on add button in add material popup
    Then User click on save button in the add material popup
    Then User verifies the Items added alert message in the estimate order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page
    Then User verifies the Items successfully added alert message in the estimate order page


  @TC_Estimate_Enquiry_Search_Update_status_image_030   @Update_Item_Status_Of_Created_Estimate_Order
  Scenario:TC_Estimate_Enquiry_Search_Update_status_image_030 Verify if the user is able to Update Item Status in Estimate order details Under Estimate section using Estimate Enquiry search
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User selects Item status from the dropdown in the edit estimate Order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User selects Update Item status from update dropdown in the edit estimate order page
    Then User verifies Update Item status alert message in the edit estimate order page
    Then User click on Actions dropdown and click send confirm notification to customer
    Then User verifies the send notification alert message in the estimate order page
    Then User selects AssignTo from the dropdown in the edit estimate Order page
#    Then User Click on AssignTo Checkbox in Edit Estimate Order page
    Then User selects Update AssignTo from update dropdown in the edit estimate order page
    Then User verifies Update AssignTo alert message in the edit estimate order page
    Then User Click on Upload image icon
    Then User click on choose file button and click upload image button in the edit estimate order page
    Then User Click On Actions Dropdown and click on save option
    Then User verifies the Items successfully added alert message in the estimate order page




  @TC_Estimate_Enquiry_Search_view_stock_031   @View_Stock_Available
  Scenario:TC_Estimate_Enquiry_Search_view_stock_031 Verify if the user is able to view stock available details of created orders under Edit estimate order page.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User click on Stock Details Button
    Then User verifies the details of products shown in nearest company Branch and click close icon




  @TC_Estimate_Enquiry_Search_create_order_032  @Create_Order_For_estimate_order
  Scenario:TC_Estimate_Enquiry_Search_create_order_032 Verify if the user is able to create order for the estimate order under Estimate Enquiry search
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
#    Then User Click on Edit Icon in the EstimateOrder Page
    Then User Click on Edit icon in Estimate Order Search Page
    Then User click on Upload Image icon in the estimate Order page
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User Click on Create Order Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
    Then User Click On Save Order Button in the Create Order Page
    Then User Verifies an alert message and Click Ok button





  @TC_Estimate_Enquiry_Search_view_enquiry_Number_regular_033   @View_Estimate_Order_Details_usingEnquiryNo
  Scenario:TC_Estimate_Enquiry_Search_view_enquiry_Number_regular_033 Verify if the user is able to view specific estimate order details using enquiry No under Estimate order search  page and under regular section.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Estimate Order Search Page and verifies the title of the page
    Then User click on New Estimate Order button
    Then User click on add item button in the Estimate Order Page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in the add material popup
    Then User enter customer name in the text field
    Then User click on save button in the order page
    Then User verify the alert message and Click ok button
    Then User select items based on status in the estimate order search
    Then User enter Enquiry number in the estimate order page
    Then User click on Search button in the estimate order Search
    Then User Click on Edit icon in the Estimate Order Search Page
    Then User enter ETA from the dropdown in the edit estimate Order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User selects Update ETA from update dropdown in the edit estimate order page
    Then User verifies Update ETA alert message in the edit estimate order page

  @TC_Estimate_Enquiry_Search_view_enquiry_Number_insurance_034   @View_InsuranceEstimateOrder_Details_Using_EnquiryNo
  Scenario:TC_Estimate_Enquiry_Search_view_enquiry_Number_insurance_034 Verify if the user is able to view specific Estimate order details using enquiry No under Estimate order search  page and under insurance section
    Given Log In to DMS
    When User clicks submit button
    Then User click on Estimate Enquiry search option
    Then User click Insurance option
    Then User enter Enquiry No in the Insurance Estimate Order page and click search Button



  @TC_Estimate_Enquiry_Search_region_043   @View_order_Details_Using_region
  Scenario:TC_Estimate_Enquiry_Search_region_043 Verify if the user is able to update assignTo with same name for one or more line items in edit estimate order page.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Estimate Enquiry search option
    Then User selects from and to dates in estimate order search page and click search button
    Then User selects region from dropdown and click search button
    Then User verifies the line items based on selection of region in estimate order search page






