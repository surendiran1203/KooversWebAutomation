
@test  @StockEntryModification @Teja
#@Materialmanagement


Feature: Stock Entry Modification

  @TC_StockEntry_Modification_001 @View_allBranches_stockEntry_details
  Scenario:TC_StockEntry_Modification_001   Verify whether the User is able to find the items using Company branch and material code.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User enter material code and click search button
    Then User verifies the Material code in the list of Stockentry edit page







  @TC_StockEntry_Modification_002 @view_specific_branch_stockEntry_details
  Scenario:TC_StockEntry_Modification_002   Verify whether the User is able to find the items using specific Company branch and material code.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User select company branch from the dropdown list in stock entry edit page
    Then User enter material code and click search button
    Then User verifies the Material code in the list of Stockentry edit page




  @TC_StockEntry_Modification_003 @enter_searchtext_in_textfield
  Scenario:TC_StockEntry_Modification_003   Verify whether the User is able to find the items using Search Textfield.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User enter material code and click search button
    Then User enter GRN Number in the search Textfield in stock entry edit page
    Then User verifies the Material code in the list of Stockentry edit page




  @TC_StockEntry_Modification_004 @View_material_details_popup_clicking_Edit_icon
  Scenario:TC_StockEntry_Modification_004   Verify whether the User is able to click on edit and see Material Details pop-up screen

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User enter material code and click search button
    Then User click on Edit icon in stock entry edit page
    Then User verifies the Material Details pop up in stock entry edit page





  @TC_StockEntry_Modification_005 @Clicking_cancel_In_material_details_popup
  Scenario:TC_StockEntry_Modification_005   Verify whether the User is able to click on Cancel in Material Details pop-up screen.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User enter material code and click search button
    Then User click on Edit icon in stock entry edit page
    Then User verifies the Material Details pop up in stock entry edit page
    Then User click on cancel button in stock entry edit popup




  @TC_StockEntry_Modification_006 @Modifying_stock_entry_details_in_material_details_popup
  Scenario:TC_StockEntry_Modification_006   Verify whether the User is able to change the MRP and add new Purchase Discount and also change CGST in Material Details pop-up screen

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on  Stock entry by partcode under Material Management
    And User clicks on add item button
    And User clicks on common items radio button in stock entry popup
    And User clicks on save button from pop up
    And User enters purchase discount
    And User enters rack number
    And User selects procured by from dropdown
    And User selects warehouse from dropdown
    And User enters vendor name
    And User enters invoiceNo
    And User clicks on save button
    Then User should see alert pop up and click ok
    Then User clicks on hamburger icon in Homepage
    Then User click on stock entry modification page
    Then User enter material code and click search button
    Then User click on Edit icon in stock entry edit page
    Then User verifies the Material Details pop up in stock entry edit page
    Then User enter MRP and Purchase Discount and CGST and click save button
    Then User verifies the alert message of stock modification details

