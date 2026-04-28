 @Materialmanagement @IntraBranchStockEntry&DC @Teja @test

Feature: IntraBranchStockEntry

  @TC_InventoryManagement_VerifyingByentEringInvaliddata_001 @Validation_issues
  Scenario Outline:TC_InventoryManagement_00
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    Then User enters Invoice_Number "<Invoice_Number>", Vendor "<Vendor>" and  racknum"<Rack_Number>"
    And Verify Invoice_Number,Vendor and Rack_Number
  Examples:
    |Invoice_Number|Vendor|Rack_Number|
    |*(&*^^&^*^(**(|      |           |

    @SaveStockWithoutInvoiceNumberOrDeliveryChallanNumberandCompanyBranch
  Scenario:TC_InventoryManagement_0011 Verify if the user is able to save to remove invoice number or Delivery challan number and company branch in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User clicks on search button in Intra branch stock entry page
    Then User should see error message Please select Billed Branch and Respective Invoice Num




  @TC_InventoryManagement_0010 @AlreadyStockTakenErrormessageForDeliveryChallan
  Scenario:TC_InventoryManagement_0010 Verify if the user is able to use Delivery challan number which is already stock taken in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User selects company from dropdown
    And User enters already used invoiceNo in Intra branch stock entry page
    And User clicks on search button in Intra branch stock entry page
    Then User should see error message Stock has been already taken for this invoice



  @TC_InventoryManagement_009 @AlreadyStockTakenErrormessageForInvoiceNumber
  Scenario:TC_InventoryManagement_009 Verify if the user is able to use invoice number which is already stock taken in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User selects company from dropdown
    And User enters Already used DeliveryChallanNo in Intra branch stock entry & DC  page
    And User clicks on search button in Intra branch stock entry page
    Then User should see error message Stock has been already taken for this invoice


  @TC_InventoryManagement_008 @verifyDifferentCompanyErrorMessageOfDeliveryChallan
  Scenario:TC_InventoryManagement_008 verify if the user is able to save stock by selecting different company branch which is not related to Delivery challan number in inventory management.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User enters DeliveryChallanNo in Intra branch stock entry & DC  page
    And User selects differentcompany from dropdown otherthan the invoice created company branch
    And User clicks on search button in Intra branch stock entry page
    Then User should see the There is no invoice for the below number  alert  message

  @TC_InventoryManagement_007 @verifyDifferentCompanyErrorMessageOfInvoice
  Scenario:TC_InventoryManagement_007 verify if the user is able to save stock by selecting different company branch which is not related to invoice number in inventory management.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User enters invoiceNo in Intra branch stock entry page
    And User selects differentcompany from dropdown otherthan the invoice created company branch
    And User clicks on search button in Intra branch stock entry page
    Then User should see the There is no invoice for the below number  alert  message

  @TC_InventoryManagement_006 @verifyCompanyErrorMessageOfDeliveryChallan
  Scenario:TC_InventoryManagement_006 verify if the user is able to save stock to unselect company branch and Delivery challan number in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User enters invoiceNo in Intra branch stock entry page
    And User clicks on search button in Intra branch stock entry page
    Then User should see the Please select billing branch and Respective invoicenum alert  message



  @TC_InventoryManagement_005 @verifyCompanyErrorMessageOfInvoice
  Scenario:TC_InventoryManagement_005 verify if the user is able to save stock to unselect company branch and Invoice in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User enters DeliveryChallanNo in Intra branch stock entry & DC  page
    And User clicks on search button in Intra branch stock entry page
    Then User should see the Please select billing branch and Respective invoicenum alert  message



  @TC_InventoryManagement_002 @verifyDelivaryChallanTotalPriceisSame
  Scenario:TC_InventoryManagement_002 verify if the user is able to  view  all details same as invoice view while enter invoice number and save intrabranch stock in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User selects company from dropdown
    And User enters DeliveryChallanNo in Intra branch stock entry & DC  page
    And User clicks on search button in Intra branch stock entry page
    And User selects procured by from dropdown
    And User enters rack number from dropdown
    Then Verify the totalPrice is same as in Invoice creation
    And user clicks on save
    Then User should see the stock entry details saved success message



  @TC_InventoryManagement_001 @verifyInvoiceTotalPriceisSame
  Scenario:TC_InventoryManagement_001 verify if the user is able to  view  all details same as invoice view while enter invoice number and save intrabranch stock in inventory management page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Intra branch stock entry  under Material Management
    And User selects company from dropdown
    And User enters invoiceNo in Intra branch stock entry page
    And User clicks on search button in Intra branch stock entry page
    And User selects procured by from dropdown
    And User enters rack number from dropdown
    Then Verify the totalPrice is same as in Invoice creation
    And user clicks on save
    Then User should see the stock entry details saved success message


