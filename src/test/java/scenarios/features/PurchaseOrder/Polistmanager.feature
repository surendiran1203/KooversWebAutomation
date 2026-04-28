@test  @PurchaseOrder @Teja @Polistmanager

Feature: Polistmanager

  @createPurchaseOrderbymaxquantityMorethafivedigits   @Regression
  Scenario Outline: TC_PurchaseOrder_0024 Verify if the user is able to create purchase order by adding invalid quantity or more than 5 digits in add purchase order screen in purchase order.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User click on material tab
    And User click on Add material
    And User selects commonitems radio button in Addpurchaseorder page
    And User clicks add item from the list
    And User enters more than five digits in the "<quantity>" field
    Then verify the entered "<quantity>" is more than five digits
    Examples:
      | quantity     |
      | 123456       |
      | @#$%^&*(     |
      | 12345.67     |
      | WERTYUIOPKJH |

  @createPurchaseOrderByInvalidPartNumber  @Regression
  Scenario Outline: TC_PurchaseOrder_004 Verify if the user is able to create Purchase order  by selecting invalid Part Number   in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters invalid "<partnumber>" in the pop up
    Then  verify if the invalid "<partnumber>" text exists

    Examples:
      | partnumber       |
      | price$100        |
      | @#$%^&*^&*(  ./) |
      | AWK871019$%^[ok] |
      | curly{bad}><     |


  @createPurchaseOrderByCarSparesUsingInvalidVehicleNumberAndPartname  @Regression
  Scenario Outline: TC_PurchaseOrder_003 Verify if the user is able to create Purchase order by selecting   car spares and Using invalid Vehicle Number in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User enter  invalid "<vehicle  number>" in the pop up
    And User enter invalid "<partname>" in  pop up
    Then  verify if the invalid "<vehicle  number>" and invalid "<partname>"  exists
    Examples:
      | vehicle  number | partname      |
      | 1234@5678       | part#name     |
      | 12345#$%^&*()   | 12343         |
      | 12ABCD!@#$%^    | part%!@#$%^&  |
      | 12ABCD!@#$%^    | )(*&^%$#@#$%^ |
      | 1HGCM82633A00   | .__-()        |


  @TC_PurchaseOrder_0035  @saveDetailsWithoutPDRackNumberAndReceivedQuantity  @Regression
  Scenario: TC_PurchaseOrder_0035 Verify if the user is able to save stock without entering received quantity and PD and rack number in stock entry screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User selects procured by from dropdown
    And User click on save button in add Stock entry page
    And User clicks on save button in polistmanager page
    Then User should see please Update purchase discount error message
    Then User enters purchase discount
    And User click on save button in add Stock entry page
    Then User should see please Update rack number error message


  @TC_PurchaseOrder_0033  @updatedTheReceivedQuantityMoreThanOrderQuantity  @Regression
  Scenario: TC_PurchaseOrder_0032 Verify if the user is able to edit received quantity of a particular line item in stock entry inquiry screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User enters more than  the ordered Quantity
    And User clicks on save button in polistmanager page
    Then User should see error message Received qty should not be more than order qty

  @TC_PurchaseOrder_0031  @viewSameReceivedOrderedQuantity
  Scenario: TC_PurchaseOrder_0031 Verify if the user is able to view same received quantity and order quantity of a particular line item in stock entry inquiry screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    Then Ordered quantity and received quantity should be same


  @TC_PurchaseOrder_0032  @updatedTheReceivedQuantity
  Scenario: TC_PurchaseOrder_0032 Verify if the user is able to edit received quantity of a particular line item in stock entry inquiry screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User updates the Received Quantity
    And User clicks on save button in polistmanager page
    Then User should see stock entry details success message in polistmanager page


  @TC_PurchaseOrder_0025
  Scenario: TC_PurchaseOrder_0025 Verify if the user is able to view billing branch is set based on vendor region in po list manager in purchase order.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    Then  User Should see the billing branch dropdown auto selected


  @TC_PurchaseOrder_0024
  Scenario: TC_PurchaseOrder_0024 Verify if the user is able to create purchase order by adding material details only in add purchase order screen in purchase order.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User click on material tab
    And User click on Add material
    And User selects commonitems radio button in Addpurchaseorder page
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see the Please select the vendor error message


  @TC_PurchaseOrder_0023
  Scenario: TC_PurchaseOrder_0023 Verify if the user is able to save purchase order by entering only basic details in add purchase order screen in purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User enters vendor name
    And User click on save in Addpurchaseorder page
    Then User should see the Please add atleast one item to create a Purchase Order error message


  @TC_PurchaseOrder_0022  @increaseQuantityofparticularlineitem
  Scenario: TC_PurchaseOrder_0022 Verify if the user is able to increase quantity of particular line item in edit purchase order under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on edit button  in polistmanager page
    And User click on material tab
    And User edit the quantity in material page
    And User clicks on Update button
    Then User should see the  purchase item details successfully updated




  @TC_PurchaseOrder_0019  @deletePurchaseOrderInEditPurchaseOrder
  Scenario: TC_PurchaseOrder_0019 Verify if the user is able to delete purchase order item  in Edit purchase order  page under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on edit button  in polistmanager page
    And User click on material tab
    And User clicks on delete button  in edit purchaseOrder  page
    And User should see the Are you sure you want to delete the item?
    Then User should see the purchase item details successfully deleted


  @TC_PurchaseOrder_0018  @changeAlternateBrandAndMrp
  Scenario: TC_PurchaseOrder_0018 Verify if the user is able to view and change the alternate brand and alternate MRP if available for a part code in the stock entry create screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User changes the alternateBrand and alternateMRP
    And User clicks on save button in polistmanager page
    Then User should see stock entry details success message in polistmanager page
    And User clicks on GRNPrint button
    Then Verify all the details are displayed on print screen


  @TC_PurchaseOrder_0017  @viewStockEntryCreationDetailUsingGRNPrint
  Scenario: TC_PurchaseOrder_0017 Verify if the user is able to view stock entry creation details using the GRN print in the stock entry creation screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User clicks on save button in polistmanager page
    Then User should see stock entry details success message in polistmanager page
    And User clicks on GRNPrint button
    Then Verify all the details are displayed on print screen


  @TC_PurchaseOrder_0016  @UpdateRackNumberForAllLineItems
  Scenario: TC_PurchaseOrder_0016 Verify if the user is able to update the rack number for all line items at once using the rack number dropdown in the stock entry create screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User clicks on save button in polistmanager page
    Then User should see stock entry details success message in polistmanager page


  @TC_PurchaseOrder_0011  @deletePurchaseOrderDetailsInEditPage
  Scenario: TC_PurchaseOrder_0011 Verify if the user is able to delete purchase order item  in Edit purchase order  page under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message
    And User selects company from dropdown in polistmanager page
    And User enters vendor name in polistmanager page
    And User click on search button in polistmanager page
    And  User clicks on edit button  in polistmanager page
    And User clicks on material tab
    And  User clicks on delete button  in edit purchaseOrder  page
    Then User should see the Are you sure you want to delete the item?
    Then User should see the purchase item details successfully deleted


  @TC_PurchaseOrder_0010  @deletePurchaseOrderDetails @Smoke  @Sanity
  Scenario: TC_PurchaseOrder_0010 Verify if the user is able to delete purchase order details in purchase order inquiry page under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message
    And User selects company from dropdown in polistmanager page
    And User enters vendor name in polistmanager page
    And User click on search button in polistmanager page
    And  User clicks on delete button  in polistmanager page
    Then User should see the Are you sure you want to delete the Order?
    Then User should see the purchase order details successfully deleted


  @TC_PurchaseOrder_009  @editPurchaseOrderDetails  @Sanity
  Scenario: TC_PurchaseOrder_009 Verify if the user is able to edit purchase order details in purchase order inquiry page under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message
    And User selects company from dropdown in polistmanager page
    And User enters vendor name in polistmanager page
    And User click on search button in polistmanager page
    And  User clicks on edit button  in polistmanager page
    And User clicks on material tab
    And User enters Order quantity
    And User clicks on Update button
    Then User should see the purchase order details successfully updated


  @TC_PurchaseOrder_008  @viewPurchaseOrderDetails  @Sanity
  Scenario: TC_PurchaseOrder_008 Verify if the user is able to view purchase order details in purchase order inquiry page under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message
    And User selects company from dropdown in polistmanager page
    And User enters vendor name in polistmanager page
    And User click on search button in polistmanager page
    And  User clicks on view in polistmanager page
    And User clicks on DownloadCsv button
    And User clicks on Print button
    Then verify the url of purchaseorder window


  @TC_PurchaseOrder_007  @addStockDetailsUsingPurchaseOrder @Sanity
  Scenario: TC_PurchaseOrder_007 Verify if the user is able to add stock details using created purchase order under purchase order inquiry page.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message
    And  User clicks on add stock
    And User selects procured by from dropdown
    And User enters purchase discount
    And User enters rack number in AddStock page
    And User enters received quantity in polistmanager page
    And User enters invoiceNo in polistmanager page
    And User clicks on save button in polistmanager page
    Then User should see stock entry details success message in polistmanager page

  @TC_PurchaseOrder_006  @verifyErrorMessageSubmitEmptyForm
  Scenario: TC_PurchaseOrder_006 Verify if the user is able to submit empty form in basic section under add purchase order page.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User click on save in Addpurchaseorder page
    Then User should see Please select the billing branch message


  @TC_PurchaseOrder_005 @viewErrorMessageBasicDetails
  Scenario: TC_PurchaseOrder_005 Verify if the user is able to view error message while entering Only Basic Details under Add purchase Order page.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on save in Addpurchaseorder page
    Then User should see Please add atleast one item to create a Purchase Order. error message


  @TC_PurchaseOrder_003 @createPurchaseOrderByCarSparesUsingVechicleNumber  @Smoke
  Scenario: TC_PurchaseOrder_003 Verify if the user is able to create Purchase order by selecting   car spares and Using  Vehicle Number in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User enter vehicle number in the pop up
    And user click on search button in the pop up
    Then User enter Part name and click search button
    Then User click on add button in  add material popup
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message


  @TC_PurchaseOrder_002 @createPurchaseOrderByCarSparesUsingVehicleDetails  @Smoke  @Sanity
  Scenario: TC_addPurchaseOrder_002 Verify if the user is able to create Purchase order  by selecting  car spares and Using select vehicle  in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    Then User click on Select Vehicle button in add material popup
    Then User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup
    Then User enter Part name and click search button
    Then User click on add button in  add material popup
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message


  @TC_PurchaseOrder_004 @createPurchaseOrderByPartNumber
  Scenario: TC_PurchaseOrder_004 Verify if the user is able to create Purchase order  by selecting Part Number   in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User select Partnumber radio button
    And User enters partnumber in the pop up
    And User clicks on search button in the pop up
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message

  @TC_PurchaseOrder_001 @createPurchaseOrderByCommonitems @Smoke  @Sanity
  Scenario: TC_PurchaseOrder_001 Verify if the user is able to create Purchase order  by selecting Common items in add material using PO List manager.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on AddpurchaseOrder Button
    Then User should navigate to Addpurchaseorder page
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User enters vendor name
    And User click on material tab
    And User click on Add material
    And User selects commonitems radio button in Addpurchaseorder page
    And User clicks add item from the list
    And User enters the quantity
    And User clicks on save button from the pop up
    And User Should see the partname under material tab
    And User click on save in Addpurchaseorder page
    Then User should see alert pop up and verify  success message


  @TC_PurchaseOrder_0034  @alreadyUsedVendorInvoiceNumber
  Scenario: TC_PurchaseOrder_0032 Verify if the user is able to enter used vendor invoice number while saving stock in stock entry screen.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Polistmanager under purchased order
    And User clicks on add stock
    And User enters purchase discount in Stock entry page
    And User selects procured by from dropdown
    And User enters rack number in AddStock page
    And User enters the already used invoiced number and click on save button in polistmanager page
    Then User should see error message Stock has been already taken for this invoice
