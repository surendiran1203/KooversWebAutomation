#@test
@Invoice
@Suhas
@SalesAnalyst
Feature:Invoice Sales Analyst

  @TC8943809572349875
  Scenario: Verify if the user is able to update CRM in TOD & CRM Column In Invoice inquiry page in different login(sales analyst admin) under consolidated invoice list option in Invoice.
    Given Log In to Invoice Sales Analyst
    When User clicks submit button
    Then User click on Invoice and CreditNote
    And User click on ConsolidatedInvoice List
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link form Action Drop Down
#    Then User enters the Quantity
    Then User verifies the Invoice creation
    And User verifies the invoice number
    Then User click on Invoice CreditNote > Credit Invoice list
    Then User click action and updates CRM


  @TC8943849572349875
  Scenario: Verify if the user is able to add CreditNote Tod of Purchase discount in TOD & CRM Column In Invoice inquiry page in different login(sales analyst admin) under consolidated invoice list option in Invoice.
    Given Log In to Invoice Sales Analyst
    When User clicks submit button
    Then User click on Invoice and CreditNote
    And User click on ConsolidatedInvoice List
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link
    Then User verifies the Invoice creation
    And User verifies the invoice number
    Then User click on Invoice CreditNote > Credit Invoice list
    Then User click action and updates CreditNote
    Then User saves the credit note


  @TC8943849572779875
  Scenario: Verify if the user is able to view Action dropdown in TOD & CRM Column In Invoice inquiry page in different login(sales analyst admin) under consolidated invoice list option in Invoice.
    Given Log In to Invoice Sales Analyst
    When User clicks submit button
    Then User click on Invoice and CreditNote
    And User click on ConsolidatedInvoice List
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link form Action Drop Down
    Then User verifies the Invoice creation
    And User verifies the invoice number
    Then User click on Invoice CreditNote > Credit Invoice list
    Then User verifies Update CRM and CreditNote TOD






