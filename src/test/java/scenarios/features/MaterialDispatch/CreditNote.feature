

@test
@CreditNote
@Suhas
@MaterialDispatch
Feature:CreditNote

  @TC_Credit_Note_New_045  @CreateCreditNote_With_Existing_Items  @Smoke  @Sanity
  Scenario:TC_Credit_Note_New_045 Verify whether user is able to create credit note by existing line item.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
    Then User click on Create Note button
    Then User click on save button


  @TC_Credit_Note_New_0451  @CreateCreditNote_With_Existing_Items  @Smoke  @Sanity
  Scenario:TC_Credit_Note_New_045 Verify whether user is able to Approve the Credit Note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User creates invoice for and clicks creditnote button
    Then User click on Create Note button
    Then User click on save button
    When User clicks on Material Dispatch
    Then User return 2nd item
    Then User click on Create Note button
    Then User click on save button
    Then User approves the credit note


  @TC_Credit_Note_New_0452  @CreateCreditNote_With_Existing_Items  @Smoke  @Sanity
  Scenario:TC_Credit_Note_New_045 Verify whether user is able to rejects the Credit Note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User creates invoice for and clicks creditnote button
    Then User click on Create Note button
    Then User click on save button
    When User clicks on Material Dispatch
    Then User return 2nd item
    Then User click on Create Note button
    Then User click on save button
    Then User rejects credit note

  @TC_Credit_Note_New_0452344123424
  Scenario Outline:TC_Credit_Note_New_045 Verify the mrp difference textbox in  return item Credit Note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    And User create invoice
    Then User navigate to Create Note button for CN
    And User click on Create Note CN button and click on CGST
    And User click enters the invoice number and chooses the items from popup
    Then User enters the Credit invoice number, comments, Updated the amount  "<Amount>"
    Examples:
      | Amount |
    |!@#$^&*(_+/-|
    |\uD83D\uDE00|
    |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerwjahsdhlDJSLhdA|


  @TC_Credit_Note_New_04523
  Scenario:TC_Credit_Note_New_045 Verify whether user is able to create mrp difference return item Credit Note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    And User create invoice
    Then User navigate to Create Note button for CN
    And User click on Create Note CN button and click on CGST
    And User click enters the invoice number and chooses the items from popup
    Then User enters the Credit invoice number, comments, Updated the amount for 2 items and click save button
#    When User clicks on Material Dispatch
#    Then User creates invoice for and clicks creditnote button
#    Then User click on Create Note button
#    Then User click on save button
#    When User clicks on Material Dispatch
#    Then User return 2nd item
#    Then User click on Create Note button
#    Then User click on save button
#    Then User rejects credit note







  @TC_Credit_Note_New_044   @ViewCreditNote
  Scenario:TC_Credit_Note_New_044 Verify whether user is able to see existing credit note item.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
    Then User verifies the invoice by entering the date

    @TC_Credit_Note_New_046 @View_Newly_created_CreditNote  @Sanity
  Scenario:TC_Credit_Note_New_046 Verify whether user is able to view the newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
    Then User click on Create Note button
    Then User click on save button
    Then User click on Consolidated Credit note
    And User click on view Credit Note
    Then User verify the Credit Note


  @TC_Credit_Note_New_0046 @View_Newly_created_CreditNote  @Sanity
  Scenario:TC_Credit_Note_New_046 Verify whether user is able to view and value print the newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
#    Then User click on Create Note button
#    Then User click on save button
#    And User click on view Credit Note item
#    Then User click on print button and verify the Credit note



    @TC_Credit_Note_New_047  @ViewAndPrintCreditNOte  @Sanity
  Scenario:TC_Credit_Note_New_047 Verify whether user is able to view and print the newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
    Then User click on Create Note button
    Then User click on save button
    And User click on view Credit Note item
    Then User click on print button and verify the value note

  @TC_Credit_Note_New_050  @CancelCreditNOte  @Sanity
  Scenario:TC_Credit_Note_New_050 Verify whether user is able to Cancel Invoice for newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on credit note button
    Then User click on Create Note button
    Then User click on save button
    Then User click on Consolidated Credit note

    And User click on view Credit Note
    Then User verify the Credit Note
    Then User click on cancel invoice button in credit note

  @TC_Credit_Note_New_051   @EditCreditNote
  Scenario:TC_Credit_Note_New_051 Verify whether user is able to edit newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note
    And User click edits Credit Note

  @TC_Credit_Note_New_053  @CreateCreditNote_MRP
  Scenario:TC_Credit_Note_New_053 Verify whether user is able to create credit note(MRP).
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Create Note button for CN
    And User click on Create Note CN button and click on CGST
    And User click enters the invoice number and chooses the items from popup
    Then User enters the Credit invoice number, comments, Updated the amount and click save button

  @TC_Credit_Note_New_0053
  Scenario:TC_Credit_Note_New_0053 Verify whether user is able to create credit note(MRP) with multiple qty
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock with multiple qty
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    Then User enters the multiple Qty ,Additional Discount and verifies the amount
    Then User click chooses save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User navigate to Create Note button for CN
    And User click on Create Note CN button and click on CGST
    And User click enters the invoice number and chooses the items from popup
    Then User enters the Credit invoice number, comments, Updated the amount and click save button

  @TC_Credit_Note_New_052 @CreateCreditNote_MRP_NOData
  Scenario:TC_Credit_Note_New_052 Verify whether user is able to create credit note(MRP) without any data.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Create Note button for CN
    And User click on Create Note CN button and click on CGST
    Then User click on save button in CreateCN
    Then User verifies the popup message

  @TC_Consolidate_Credit_Note_054 @view_existing_creditNote
  Scenario:TC_Consolidate_Credit_Note_054 Verify whether the user is able to view existing credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note Button
    Then User enters the fromDate, toDate, companyBranch, creditNote and click search button
    Then User verifies the Creditnote data

  @TC_Consolidate_Credit_Note_055  @SearchCreditNote_Name_CreditNote
  Scenario:TC_Consolidate_Credit_Note_055 Verify whether the user is able to view existing credit note using search text field.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note Button
    And User enters the CustomerName in ConsolidatedCredit sheet
    Then Verifies the customer name
    And User enters the InvoiceStatus in ConsolidatedCredit sheet
    Then Verifies the result  for Invoice Status in ConsolidatedCredit sheet

  @TC_Consolidate_Credit_Note_056  @SearchCreditNoteWithCreditNoteNumber  @Smoke
  Scenario:TC_Consolidate_Credit_Note_056 Verify whether the user is able to view existing credit note with credit note number.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note Button
    And User search for Credit number
    Then User verifies the Creditnote data

  @TC_Return_Details_Verify_057  @VerifyAllFilter @Sanity
  Scenario:TC_Return_Details_Verify_057 Verify whether the user is able to view return details with status as ALL.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User click on status drop down and selects ALL
    Then User verifies the All status in Return item

  @TC_Return_Details_Verify_058   @VerifyAPPROVAL_PENDING_Filter
  Scenario:TC_Return_Details_Verify_058 Verify whether the user is able to view return details with status as APPROVAL PENDING Pending.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User click on status drop down and selects APPROVAL PENDING
    Then User verifies the APPROVAL PENDING status in Return item

  @TC_Return_Details_Verify_059  @VerifyApprove_Filter  @Sanity
  Scenario:TC_Return_Details_Verify_059 Verify whether the user is able to view return details with status as APPROVED Pending.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User click on status drop down and selects APPROVED
    Then User verifies the APPROVED status in Return item

  @TC_Return_Details_Verify_060  @VerifyREJECTED_Filter
  Scenario:TC_Return_Details_Verify_060 Verify whether the user is able to view return details with status as REJECTED Pending.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User click on status drop down and selects REJECTED
    Then User verifies the REJECTED status in Return item

  @TC_Return_Details_Verify_061  @VerifyReturn_Details_InvoiceNumber
  Scenario:TC_Return_Details_Verify_061 Verify whether the user is able to view return details with invoice number.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User enters the Invoice Number in Item return
    Then User verifies the Invoice Number in Return item

@TC_Return_Details_Verify_062  @VerifySearchTextField
  Scenario:TC_Return_Details_Verify_062 Verify whether the user is able to view return details using search text field.
    Given Log In to DMS
  When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Return Item
    And User searches the customer name
    Then User verifies the customer name in Return item

  @TC_Credit_Note_New_048   @VerifyE-Invoice_Details  @Sanity
  Scenario:TC_Credit_Note_New_048 Verify whether user is able to issue E Invoice Details for newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note Button
    And User enters the Credit Note Invoice Number in Item return

    Then User click on View button and verify the E Invoice DropDown
    And User click on E-invoice Drop-Down button and chooses E Invoice Issue Details
    Then User verifies the Error Inquiry

  @TC_Credit_Note_New_049  @GenerateE-Invoice_For_NewCreditNoteNumber @Sanity
  Scenario:TC_Credit_Note_New_049 Verify whether user is able to Generate E Invoice for newly create credit note.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Consolidated Credit note Button
    And User enters the Credit Note Invoice Number in Item return
    Then User click on View button and verify the E Invoice DropDown
    And User click on E-invoice Drop-Down button and chooses E Invoice Generate


  @TC_Credit_Note_New_05311  @CreateCreditNote_MRP @TC_Credit_Note_New_0531133
  Scenario:TC_Credit_Note_New_053 Verify whether user is able to create credit(MRP) note for 6 months old invoice.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Create Note button for CN to verifyFinancialYear validation
    And User click on Create Note CN button and click on CGST
    And User click enters the invoice number and verifies the Time Limit Exceed for invoice for creditnote creation













