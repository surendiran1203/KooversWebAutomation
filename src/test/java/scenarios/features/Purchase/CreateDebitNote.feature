
@test
  @Surendiran @Jagadish
@purchase
@TC_PurchaseCreateDebit
Feature: Create Debit Note functionality



  @TC_PurchaseCreateDebit_011   @FindExistingDebitNoteUsingCompanyBranch
    #TC_PurchaseCreateDebit_011
  Scenario: TC_PurchaseCreateDebit_011  Verify whether the User is able to find the existing Debit note item list using company branch.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters from date and to date and Company Branch and click search button
    Then User verifies the existing debit note list


  @TC_PurchaseCreateDebit_012    @FindExistingDebitNoteUsingSearchTextField
    #TC_PurchaseCreateDebit_012
  Scenario: TC_PurchaseCreateDebit_012 Verify whether the User is able to find the existing Debit note item list using search textfield
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters from date and to date and Company Branch and click search button
    Then User enter data in search field
    Then User verifies the existing debit note list



  @TC_PurchaseCreateDebit_013   @FindExistingDebitNoteUsingDifferentCompanyBranch
    #TC_PurchaseCreateDebit_013
  Scenario: TC_PurchaseCreateDebit_013  Verify whether the User is able to find the existing Debit note item list using different company branch.
    Given Log In to DMS
    When User clicks submit button
    When User click on PO list manager under Purchase Order for Different Company Branch
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enters Different Company Branch and click search button
    Then User click on View Icon different barnch
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button different branch
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters Different Company Branch and click search button
    Then User verifies the existing debit note list diff branch



  @TC_PurchaseCreateDebit_014    @CreateDebitNote @Smoke  @Sanity
    #TC_PurchaseCreateDebit_014
  Scenario: TC_PurchaseCreateDebit_014 Verify whether the User is able to create Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters from date and to date and Company Branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button



#  @TC_PurchaseCreateDebit_015    @DeleteDebitNoteBeforeCreation
#    #TC_PurchaseCreateDebit_015
#  Scenario: TC_PurchaseCreateDebit_015 Verify whether the User is able to delete Debit Note before creation
#    Given Log In to DMS
#      When User clicks submit button
#    When User will grn enquiry
#    Then User click on Purchase option
#    Then user click on Invoice List
#    Then User enter from date and to date and company branch and click search button
#    Then User click on View Icon
#    Then User click on Update Icon
#    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
#    Then User click on Return item Save button
#    Then User verify the Alert Message and click ok button
#    Then User click on the Purchase option
#    Then user click on Create Debit Note
#    Then User enters from date and to date and Company Branch and click search button
#    Then  User click on debit note button
#    Then User click on delete icon on line item
#    Then User see the Alert Message and click ok button


  @TC_PurchaseCreateDebit_016   @FindVendorWithCompanyBranchAfterCreatingDebitNote  @Smoke  @Sanity
    #TC_PurchaseCreateDebit_016
  Scenario:TC_PurchaseCreateDebit_016  Verify whether the User is able to find the Vendor with from date, to date and company branch after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters from date and to date and Company Branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then verify user is able to see the line item


  @TC_PurchaseCreateDebit_017    @FindVendorWithCompanyBranchAndVendorNameAfterCreatingDebitNote
    #TC_PurchaseCreateDebit_017
  Scenario: TC_PurchaseCreateDebit_017 Verify whether the User is able to find the Vendor with from date, to date, company branch and Vendor Name after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enters from date and to date and Company Branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters From Date and To Date and Company Branch and Vendor and click search button
    Then verify user is able to see the line item





  @TC_PurchaseCreateDebit_018     @FindVendorWithCompanyBranchAndVendorInvoiceNumberAfterCreatingDebitNote
    #TC_PurchaseCreateDebit_018
  Scenario: TC_PurchaseCreateDebit_018 Verify whether the User is able to find the Vendor with from date, to date, company branch and Vendor Invoice Number after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters From Date and To Date and Company Branch and Vendor Invoice Number and click search button
    Then verify user is able to see the line item


  @TC_PurchaseCreateDebit_019     @FindVendorWithCompanyBranchAndDebitNoteNumberAfterCreatingDebitNote
    #TC_PurchaseCreateDebit_019
  Scenario: TC_PurchaseCreateDebit_019 Verify whether the User is able to find the Vendor with from date, to date, company branch and Debit Note Number after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters From Date and To Date and Company Branch and Debit note Number and click search button
    Then verify user is able to see the line item


  @TC_PurchaseCreateDebit_020      @ViewDetailsAfterCreatingDebitNote @retest
    #TC_PurchaseCreateDebit_020
  Scenario: TC_PurchaseCreateDebit_020 Verify whether the User is able to view the details of vendor after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on view button in page
    Then user verify the Debit Note header text



  @TC_PurchaseCreateDebit_022    @CancelInvoiceAfterCreatingDebitNote @retest
    #TC_PurchaseCreateDebit_022
  Scenario: TC_PurchaseCreateDebit_022 Verify whether the User is able to Cancel the invoice of vendor after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on view button in page
    Then User click on Cancel invoice button
    Then User see Cancel Remark popup and click on save
    Then user see alert message and click on Ok button


  @TC_PurchaseCreateDebit_023    @EditInvoiceAfterCreatingDebitNote  @retest
    #TC_PurchaseCreateDebit_023
  Scenario: TC_PurchaseCreateDebit_023 Verify whether the User is able to Edit the invoice of vendor after creating Debit Note.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on edit button
#    Then User edit the payment type
    Then user verify the Alert Message


  @TC_PurchaseCreateDebit_024       @FindNewlyCreatedDebitNoteUsingSearchTextField
  Scenario: TC_PurchaseCreateDebit_024 Verify whether the User is able to find the newly create Vendor Debit Note using search text field.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then user enter invoice number in search text field
    Then User verifies the debit note list


  @TC_PurchaseCreateDebit_025  @FieldValidationCreateDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with less than or equal to max limit.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then  User click on debit note button
    Then User verify the max limit of "<CreditNumber>"and "<DebitNumber>" fields


    Examples:
      |CreditNumber|DebitNumber|
      |32222222222222222222|32222222222222222244|
      |erdr2222222222222222|32222222eye222222244|
      |uywyuewuyyewyweyuewy|ewiewiweiwieiweiewie|
      |837333636|3333333|

  @TC_PurchaseCreateDebit_026  @FieldValidationCreateDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with more than max limit and special characters.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then  User click on debit note button
    Then User verify the max limit of "<CreditNumber>"and "<DebitNumber>" fields with invalid inputs


    Examples:
      |CreditNumber|DebitNumber|
      |32222222222222222323232222|32222222223323222222222244|
      |#^#^@&@**@#|#@&*#@**#@*@#**@#*(@#*(@#(*|

  @TC_PurchaseCreateDebit_027  @FieldValidationCreateDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with less than or equal to max limit.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then  User click on debit note button
    Then User verify the max limit of taxable "<taxable>" and pd "<pd>" fields


    Examples:
      |taxable|pd|
      |32932932|45|
      |8373|4|

  @TC_PurchaseCreateDebit_028  @FieldValidationCreateDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with more than max limit and special character.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then  User click on debit note button
    Then User verify the max limit of taxable "<taxable>" and pd "<pd>" fields with invalid inputs


    Examples:
      |taxable|pd|
      |3293333332932|432235|
      |#*(#*WIWI|#(#QKWK|

  @TC_PurchaseCreateDebit_029  @FieldValidationEditDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number field with more than max limit and special characters in edit page.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on edit button
    Then User verify the max limit of "<CreditNumber>" field with invalid inputs

    Examples:
      |CreditNumber|
      |322222222222222223232322522|
      |#^#^@&@**@#|

  @TC_PurchaseCreateDebit_030  @FieldValidationEditDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number field with less than or equal to max limit and alphanumeric.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on edit button
    Then User verify the max limit of "<CreditNumber>" field with valid data


    Examples:
      |CreditNumber|
      |32222222222222222222|
      |erdr2222222222222222|
      |uywyuewuyyewyweyuewy|
      |837333636|

  @TC_PurchaseCreateDebit_031  @FieldValidationEditDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with less than or equal to max limit in edit page.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on edit button
    Then User verify the max limit of taxable "<taxable>" and pd "<pd>" fields


    Examples:
      |taxable|pd|
      |32932932|45|
      |8373|4|

  @TC_PurchaseCreateDebit_032  @FieldValidationEditDebitNote @Regression
  Scenario Outline: User will verify the vendor credit number and debit number fields with more than max limit and special character in edit page.
    Given Log In to DMS
    When User clicks submit button
    When User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Create Debit Note
    Then User enter from date and to date and company branch and click search button
    Then  User click on debit note button
    Then User clicks on save button in debit note page
    Then  User verify the alert Message and click ok button
    Then User click on the Purchase option
    Then user click on Debit Note Enquiry
    Then User enters from date and to date and Company Branch and click search button
    Then User click on edit button
    Then User verify the max limit of taxable "<taxable>" and pd "<pd>" fields with invalid inputs


    Examples:
      |taxable|pd|
      |3293333332932|432235|
      |#*(#*WIWI|#(#QKWK|