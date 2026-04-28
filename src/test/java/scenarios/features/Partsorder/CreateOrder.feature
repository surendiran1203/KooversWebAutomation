@P12 @test @createorder @PartsOrderp
Feature: Create Order

  @TC_Create_order_common_items_001   @Using_CommonItems_Create_order @Smoke  @Sanity
  Scenario:TC_Create_order_common_items_001 Verify if the user is able to create order using common items under parts order section using create order option.
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    Then User click on add item button with out entering mandatory details
    Then User verify  error-messages of mandatory fields
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
#    Then User enter quantity for selected parts in the add material popup
    Then User click on save button in add material popup
    Then User click on save order button in the order page
    Then User verifies the alert message and click ok button




  @TC_Create_order_car_spares_002   @Using_Car_spares_Create_order @Smoke @Sanity
  Scenario:TC_Create_order_car_spares_002 Verify if the user is able to create order using car spares and Using select vehicle under parts order section using create order option.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    Then User click on Select Vehicle button in add material popup in page
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup in page
    Then User enter Part name and click search button in page
    Then User click on add button in  add material popup in page
    Then User click on save button in the add material popup
    Then User select brand from dropdown list
    Then User click on save order button in the order page
    Then User verify the alert message and click ok button


  @TC_Create_order_vehicle_Number_003   @Using_Car_spares_VehicleNumber_CreateOrder @Sanity
  Scenario:TC_Create_order_vehicle_Number_003 Verify if the user is able to create order using car spares and Using  Vehicle Number under parts order section using create order option.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User clicks on Add item button in the order page for creating order using vehicle number
    Then User enter vehicle number in the add material popup
    Then User click on Search icon in popup
    Then User enter Part name and click search button in page
    Then User clicks on add button in the add material popup
    Then User click on save button in the add material popup
    Then User click on save order button in the order page
    Then User verify alert message and click Ok button


  @TC_Create_order_part_Number_004    @Using_PartNumber_createOrder
  Scenario:TC_Create_order_part_Number_004 Verify if the user is able to create order using Part Number under parts order section using Create order option.
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User clicks on Add item button in the order page for creating order using part number
    Then User click on part number option in add material popup
    Then User enters part number and click search button
    Then User click on save button in the add material
    Then User click on save order button in the order page
    Then User verify an alert message and Click ok button


#  @TC_Order_Search_Create_customer_015    @Create_Customer
#  Scenario:TC_Order_Search_Create_customer_015 Verify if the user is able to create customer under create order page of under parts order section.
#    Given Log In to DMS
#    When User clicks submit button
#    Then User lands in Create Order Page and verifies the title of the page
#    Then User click on Plus icon in Create Order page
#    Then User enters Name and Koovers Category and Contact Number and New koovers Category and City
#    Then User enter Address and state and pin code and phone number and vehicleSegment and status
#    Then User clicks on same as billing address checkbox
#    And  User clicks on Contacts Tab
#    And  User clicks on Contacts plus icon
#    Then User enters first_name and mobile number
#    And  User clicks on Ok button
#    Then User click on save button in a page
#    Then User verify the alert message of customer creation and click ok button in order page
#



  @TC_Create_order_common_items_invalid_cases_001 @Regressions
  Scenario Outline: verify if the user is entered invalid data while created a order using common items
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    And  User enter invalid "<Customercategory>" and "<vehiclenumber>" and "<enquirynumber>" and "<ordercomments>"
    Then verify if the invalid text exists

    Examples:
      |Customercategory|vehiclenumber|enquirynumber|ordercomments|
      |*&^%$$##$$$%%   |*&^%$$##$$$%%| *&^%$$$$%%  |  *&^%$$$$%%  |
      |99999122333     |.....//     | RTREEEWWWW  |  99999122333|
      |7373$$%%%       |*&^%$$>>>&&  | ..///..    |  *&^%$$$$....|

  @TC_Create_order_Invalidquantity_002  @Regressions
  Scenario Outline:TC_Create_order_Invalidquantity_002 Verify if the user is able to create order by providing invalid quantity in material popup using common items
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
    And User enter invalid "<quantity>" in the material popup page
    Then Verify if the invalid quantity text exists
    Examples:
      |quantity|
      |****&&^^|
      |#$%%Sddd|
      |ERRTTTT |

  @TC_Create_Invalidquantity_003  @Regressions
  Scenario Outline:TC_Create_Invalidquantity_003 Verify if the user is able to create order while providing invalid quantity and partcode in create order page.
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And User clicks Common Items Radio Button
    Then User clicks  add button in add material popup
    Then User click on save button in the add material popup
    And User enter invalid "<partcode>" and "<quan>" in the create order page
    Then user Verify if the invalid quantity and partcode text exists in create order page

    Examples:
      |partcode|quan|
      |****&&^^|*&^%%^^ |
      |#$%%Sddd|//////  |
      |ERRTTTT |________|

  @TC_Create_Invalidvnum_pname_004  @Regressions
  Scenario Outline:TC_Create_Invalidvnum_pname_004 Verify if the user is able to create order while providing invalid vehicle number and partname using car spares in material popup.
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And user enter invalid "<vnumber>" and "<partname>" in material popup
    Then user verify if the invalid vnumber and partname text exists in the fields

    Examples:
      |vnumber|partname|
      |*&^%$$##$$$%%|89934344434|
      |.....//      |%%&&&&&&*  |
      |*&^%$$>>>&&  |.........  |

  @TC_Create_Invalid_pnum_005  @Regressions
  Scenario Outline:TC_Create_Invalid_pnum_005 Verify if the user is able to create order while providing invalid partnumber using partnumber in material popup.
    Given Log In to DMS
    Then User clicks submit button
    When User lands in Create Order Page and verifies the title of the page
    Then User selects customer name from the auto suggestions
    Then User selects assign To from dropdown field
    Then User enter enquiryNo and click search icon
    Then User click on Add item button in the order page
    And User click on part number option in add material popup
    Then User enter invalid "<partnumber>" in the material popup
    Then User verify if the invalid partnumber text exists in field
    Examples:
      |partnumber|
      |$%%##$$$$$|
      |/////////|
      |++++++++***|


  




