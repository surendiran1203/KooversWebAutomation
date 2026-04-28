
@test
@Surendiran  @Jagadish
@purchase
@TC_PurchaseInvoiceList
Feature: Create Purchase Invoice List functionality


  @TC_PurchaseInvoiceList_001    @ExistingInvoiceListWithCompanyBranch
    #TC_PurchaseInvoiceList_001
  Scenario: TC_PurchaseInvoiceList_001 Verify whether the User is able to see existing Invoice list with Company branch under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User verify the existing invoice list


  @TC_PurchaseInvoiceList_002    @ExistingInvoiceListWithCompanyBranchAndVendor
    #TC_PurchaseInvoiceList_002
  Scenario: TC_PurchaseInvoiceList_002 Verify whether the User is able to see existing Invoice list with Company branch and Vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and vendor and click search button
    Then User verify the existing invoice list

  @TC_PurchaseInvoiceList_003    @ExistingInvoiceListWithCompanyBranchAndVendorInvoiceNumber
    #TC_PurchaseInvoiceList_003
  Scenario: TC_PurchaseInvoiceList_003 Verify whether the User is able to see existing Invoice list with Company branch and Vendor Invoice Number under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    When User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and invoice number and click search button
    Then User verify the existing invoice list


  @TC_PurchaseInvoiceList_004        @ViewExistingVendorInvoiceDetails  @Smoke  @Sanity
    #TC_PurchaseInvoiceList_004
  Scenario: TC_PurchaseInvoiceList_004 Verify whether the User is able to view  Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then user should land on purchase invoice page


  @TC_PurchaseInvoiceList_005        @ViewAndUpdateExistingVendorInvoiceDetails
    #TC_PurchaseInvoiceList_005
  Scenario: TC_PurchaseInvoiceList_005 Verify whether the User is able to view and Update Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alert Message and click ok button


  @TC_PurchaseInvoiceList_006      @ViewAndEditExistingVendorInvoiceDetails @Smoke  @Sanity
    #TC_PurchaseInvoiceList_006
  Scenario: TC_PurchaseInvoiceList_006 Verify whether the User is able to view and edit Updated Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alerts Message and click ok button
    Then User clicks on edit icon
    Then User edit Return type details in textbox
    Then User click on Return item Save button
    Then User verify the Alerts Message and click ok button


  @TC_PurchaseInvoiceList_007      @ViewAndDeleteExistingVendorInvoiceDetails
    #TC_PurchaseInvoiceList_007
  Scenario: TC_PurchaseInvoiceList_007 Verify whether the User is able to view and delete Updated Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User verify the Alerts Message and click ok button
    Then User click on Delete Button
    Then User verify the Delete Alert Message and click ok button
    Then User verify the Delete Message and click ok button



  @TC_PurchaseInvoiceList_008        @ApproveReturnItemInvoice  @Smoke  @Sanity
    #TC_PurchaseInvoiceList_008
  Scenario: TC_PurchaseInvoiceList_008 Verify whether the User is able to approve the  Updated Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User is able to approve the updated invoice



  @TC_PurchaseInvoiceList_009        @RejectReturnItemInvoice
    #TC_PurchaseInvoiceList_009
  Scenario: TC_PurchaseInvoiceList_009 Verify whether the User is able to approve the  Updated Invoice details of existing vendor under Purchase Invoice List
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on View Icon
    Then User click on Update Icon
    Then User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments
    Then User click on Return item Save button
    Then User is able to reject the updated invoice


  @TC_PurchaseInvoiceList_010     @editpurchaseinvoice @Smoke  @Sanity
  Scenario: TC_PurchaseInvoiceList_006 Verify whether the calculation is correct in the edit purchase invoice.
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User enter from date and to date and company branch and click search button
    Then User click on edit Icon in admin login
    Then verify the calculation
    Then User will change the mrp,taxable amount,pd and tax and verify the calculation

  @TC_PurchaseInvoiceList_011 @FieldValidationPurchase @Regression
  Scenario Outline: User will verify the Vendor Invoice No field with special character.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will check "<invoicefield>" validations

    Examples:
      |invoicefield|
      |%$!$$!$!$!|
      |@(((11233))|
      |@lluue@17172|

  @TC_PurchaseInvoiceList_012 @FieldValidationPurchase @Regression
  Scenario Outline:User will verify the Vendor Invoice No field with more than max limit
    Given Log In to DMS
    When User clicks submit button
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will validate "<maxlength>" of the field
    Examples:
      |maxlength|
      |83838383883932993338388838333|
      |838wjwjw383s8388393299338333|

  @TC_PurchaseInvoiceList_013 @FieldValidationPurchase @Regression
  Scenario Outline: User will verify the  Vendor Invoice No field with less than or equal to max limit.
    Given Log In to DMS
    When User clicks submit button
    Then User click on Purchase option
    Then user click on Invoice List
    Then User check the maxlength of field
    Then User will validate "<maxlength>" of the field with valid data
    Examples:
      |maxlength|
      |8383838388393299329333394|
      |28288TQTQTYYTQYT|

  @TC_PurchaseInvoiceList_014 @FieldValidationPurchase @Regression
  Scenario Outline: User will verify the mrp,taxable and pd fields with less than or equal to max limit.
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User click on edit Icon in admin login
    Then User verify the max limit of "<mrp>","<taxable>" and "<pd>" field


    Examples:
      |mrp|taxable|pd|
      |8373636366|8373636383|33|
      |8373636|8373633|4|

  @TC_PurchaseInvoiceList_015 @FieldValidationPurchase @Regression
  Scenario Outline: User will verify the mrp,taxable and pd fields with more than max limit and special character.
    Given Log In to DMS
    When User clicks submit button
    When  User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User click on edit Icon in admin login
    Then User verify the max limit of "<mrp>","<taxable>" and "<pd>" field more than the limit


    Examples:
      |mrp|taxable|pd|
      |837363636603733|837363446383|34553|
      |tt@#&#&&#|##%%#%#%|#&#& |