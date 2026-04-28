@Pr1 @test @PartsOrderp @EstimateEnquiryDetails
Feature: Estimate Enquiry Details

  @TC_Estimate_Enquiry_Details_View_Confirmed_Date_orders_001 @Validation_testing
  Scenario Outline:TC_Estimate_Enquiry_Details_View_Confirmed_Date_orders_001 verify user entered invalid enquiry no in estimate enquiry page
    Given Log In to DMS
    When User clicks submit button
    Then User click on Estimate Enquiry Details option in PartsOrder page
    And user enter invalid data into enquirynumber"<enquiryno1>"
    Then Verify the enquirynumber by providing different invalid data
    Examples:
      |enquiryno1|
      |*&^&^^    |
      |TYYHHHHH  |
      |________  |
  @TC_Estimate_Enquiry_Details_View_enquiryNo_regular_002 @Validation_testing
  Scenario Outline:TC_Estimate_Enquiry_Details_View_enquiryNo_regular_037 Verify if the user is able to view specific customer details using enquiry No under Estimate enquiry  page and under regular section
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
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User enter Inquiry number in the estimate Inquiry page and click search button
    Then User click edit icon in the estimate Inquiry page
    And user enter invalid data into "<Part_code>","<Order_Quantity>","<MRP1>","<Discount1>" and "<Remarks1>"
    Then Verify the fields by providing different invalid data
    Examples:
      |Part_code|Order_Quantity|MRP1|Discount1|Remarks1|
      |&*^%^&%^%|&^&%*&^*&^*^*|*&^*|&*^^&&^%|*&^*%^%%|
      |---------|yurttrtrtttvtr|hjgg|ytvyttrv|76656565|
      |.........|--            |-   |-       |--------|
      |*&^..*&*-|.             |.   |.       |.       |


  @TC_Estimate_Enquiry_Details_View_Confirmed_Date_orders_035 @View_DateOf_Created_order
  Scenario:TC_Estimate_Enquiry_Details_View_Confirmed_Date_orders_035 Verify if the user is able to view CONFIRMED DATE list using  search by attribute under Estimate enquiry page under regular.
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
    Then User click edit icon in estimate Inquiry page
    Then User enter ETA from the dropdown in the edit estimate Order page
    Then User Click on Update Checkbox in Edit Estimate Order page
    Then User selects Update ETA from update dropdown in the edit estimate order page
    Then User verifies Update ETA alert message in the edit estimate order page
    Then User Click on Create Order Checkbox in Edit Estimate Order page
    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
    Then User Click On Save Order Button in the Create Order Page
    Then User Verifies an alert message and Click Ok button
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User click on search button in Estimate enquiry page
    Then User click on edit icon in edit section in estimate enquiry page
    Then User Verifies an edit item alert message and Click Ok button
    Then User select Confirmed Date from the dropdown list and click on search button



  @TC_Estimate_Enquiry_Details_View_Order_Date_orders_036   @View_OrderDateList_Of_Created_orders
  Scenario:TC_Estimate_Enquiry_Details_View_Order_Date_orders_036 Verify if the user is able to view ORDER DATE  list using  search by attribute under Estimate enquiry page under regular.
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
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User click on Search button in estimate enquiry details


  @TC_Estimate_Enquiry_Details_View_enquiryNo_regular_037 @View_EstimatedOrder_usingEnquiryNo @Smoke
  Scenario:TC_Estimate_Enquiry_Details_View_enquiryNo_regular_037 Verify if the user is able to view specific customer details using enquiry No under Estimate enquiry  page and under regular section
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
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User enter Inquiry number in the estimate Inquiry page and click search button
    Then User click edit icon in the estimate Inquiry page
    Then User enter quantity in add item details page
    Then User enter remarks and click on save button
    Then User Verifies an edit item alert message and Click Ok button



  @TC_Estimate_Enquiry_Details_View_status_038  @View_EstimateOrder_basedOn_Status
  Scenario:TC_Estimate_Enquiry_Details_View_status_038 Verify if the user is able to view items list based on selection Item status under Estimate enquiry page under regular.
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
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User view items based on selection of status



#issue the enquiry no entered and click search it is not showing line item.
#  @TC_Estimate_Enquiry_Details_View_confirmed_Date_insurance_039  @View_ConfirmedDate_Of_EstimateInsuranceOrder @Sanity
#  Scenario:TC_Estimate_Enquiry_Details_View_confirmed_Date_insurance_039 Verify if the user is able to view CONFIRMED DATE  list using  search by attribute under Estimate enquiry page under Insurance.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User click on Estimate Enquiry search option
#    Then User click Insurance option
#    Then User enter Enquiry No in the Insurance Estimate Order page and click search Button
#    Then User click edit icon in estimate Inquiry section
#    Then User enter ETA from the dropdown in the edit estimate Order page
#    Then User Click on Update Checkbox in Edit Estimate Order page
#    Then User selects Update ETA from update dropdown in the edit estimate order page
#    Then User verifies Update ETA alert message in the edit estimate order page
#    Then User Click on Create Order Checkbox in Edit Estimate Order page
#    Then User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page
#    Then User click on save order button in the order page
#    Then User Verifies an alert message and Click Ok button
#    Then User click on PartsOrder option
#    Then User click on Estimate Enquiry Details option
#    Then User click on Insurance Tab Option
#    Then User click on search button in Estimate enquiry in insurance section
#    Then User click on edit icon in edit section in estimate enquiry page
#    Then User Verifies an edit item alert message and Click Ok button
#    Then User select Confirmed Date From dropdown list in estimate enquiry insurance page



  @TC_Estimate_Enquiry_Details_View_status_insurance_041  @View_EstimateInsuranceOrder_basedOn_status @Sanity
  Scenario:TC_Estimate_Enquiry_Details_View_status_insurance_041 Verify if the user is able to view  list based on selection of status under Estimate enquiry page under Insurance.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User click on Insurance Tab Option
    Then User view line item based on selection of status



  @TC_Estimate_Enquiry_Details_View_Order_enquiryNo_040  @View_EstimateInsuranceOrder_basedOn_enquiryNo @Sanity
  Scenario:TC_Estimate_Enquiry_Details_View_Order_enquiryNo_040 Verify if the user is able to view line item based on enquiry no list using  search by attribute under Estimate enquiry page under Insurance.
    Given Log In to DMS
    When User clicks submit button
    Then User click on PartsOrder option
    Then User click on Estimate Enquiry Details option
    Then User click on Insurance Tab Option
    Then User enter enquiry no in the estimate enquiry page







