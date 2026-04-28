@test @Materialmanagement @StockEntry @Teja

Feature: Stock Entry

  @TC_Material_management_ViewStockentrydetailsUsingInvoiceNumber_001  @Validation_Testcase
  Scenario Outline: TC_Material_management_001 Verify if the user is able to enter invalid details in Inventory Management_stock inquiry validating by passing invalid data

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    And user enter invalid data into GNR.No "<GNR_Num>",Vendor "<Vendor>" and Vendor_Invoice_No "<Vendor_Invoice_No>"
    Then Verify GRN_Num,Vendor and Vendor_Invoice_Num by providing different invalid data
  Examples:
    |GNR_Num|Vendor|Vendor_Invoice_No|
    |%$%%$^%|------|*^&%^$%^%^&^^%^%%|
    |-------|      |-----------------|


  @TC_Material_management_007 @ViewStockentrydetailsUsingInvoiceNumber  @Sanity
  Scenario: TC_Material_management_007 Verify if the user is able to view stock entry details using Invoice Number under stock inquiry under stock entry.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    And user enters vendor invoice number
    And User clicks on search button
    Then Verify if the vendor invoice exists


  @TC_Material_management_006 @viewStockEntryDetailsUsingGRN  @Sanity
  Scenario: TC_Material_management_006 Verify if the user is able to view stock entry details using GRN Number under Stock Inquiry under Stock entry

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    And user enters GRN Number
    And User clicks on search button
    Then Verify if the GRN exists


  @TC_Material_Management_0013 @viewStockEntryDetailsVendorNameOrGRNOrVendorInvoice  @Sanity
  Scenario: TC_Material_Management_0011 Verify if the user is able to view stock details using GRN,Invoice number and vendor name under stock inquiry page.

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    And user enters vendor invoice number
    And user enters GRN Number
    And User enters vendor name in stock entry page
    And User clicks on search button
    Then Verify if the GRN exists

