@test
@ConsolidateInvoice
@Invoice
@Suhas
Feature: Consolidate Invoice


  @TC_INVOICE_002533   @View_invoice_details_and_Update_item_status_updated_OPEN-DELIVERED(Consolidated-invoice)  @TC_INVOICE_00253344442
  Scenario:TC_INVOICE_025 Verify if the user is able to view specific invoice details and item status updated OPEN  to DELIVERED using Consolidated Invoice under invoice section.
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on New Invoice and selects the Customer > Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details
    Then User click chooses save > override save link form Action Drop Down
    Then User verifies the Invoice creation
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on view button > consolidate invoice
    Then User verifies the stock deduction
    Then User changes the status to Delivered
    Then User verifies the status


  @Consolidated_Invoice_without_credit_lock  @TC_INVOICE_01234 @TC_INVOICE_111023  @TC_INVOICE_002533
  Scenario:TC_INVOICE_023 Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > CGST
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button
    Then User click on New Invoice and selects the Customer > Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details
    Then User click chooses save > override save link form Action Drop Down
#    Then User verifies the Invoice successfully creation
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > creditLock


  @TC_INVOICE_0123  @TC_INVOICE_01234 @TC_INVOICE_0123444  @TC_INVOICE_002533
  Scenario:  Verify if the user is able to create Consolidated Invoice with out credit lock approve using Consolidated Invoice under invoice section > CGST.
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User click on  > Invoice > ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock


  @TC_INVOICE_0023 @TC_INVOICE_0123466 @TC_INVOICE_002533
  Scenario:  Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > IGST.
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > IGST
    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User click on  > Invoice > ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock IGST


  @Consolidated_Invoice_without_credit_lock @TC_INVOICE_0000076423  @TC_INVOICE_01234  @TC_INVOICE_002533
  Scenario:TC_INVOICE_023 Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > IGST.
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > IGST
    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details > IGST
    Then User selects the CRM
    Then User click chooses save > override save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > creditLock IGST

  @TC_INVOICE_000006423  @TC_INVOICE_01234  @TC_INVOICE_002533
  Scenario: Verify if the user is able to view and change the alternate brand and alternate MRP if available for a part code in the create invoice screen.
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > IGST
    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
    Then User select another brand and amount from DropDown and verifies the amount
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details > IGST
    Then User selects the CRM
    Then User click chooses save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > creditLock IGST

  @TC_INVOICE_000005423  @TC_INVOICE_002533
  Scenario: Verify if the user is able to delete a single or multiple line items in the create invoice screen.
    Given Log In to KDMS with Koover Branch user type >No CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    And User creates a new order
    Then User click on New Invoice and selects the Customer > No Credit Lock
    Then User verify the invoice product code and deleting the order
    Then User enters the Qty ,Additional Discount and verifies the amount

  @TC_INVOICE_0000015423  @TC_INVOICE_002533
  Scenario: Verify if the user is able to delete line items without selecting any item in the create invoice screen.
    Given Log In to KDMS with Koover Branch user type >No CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    And User creates a new order
    Then User click on New Invoice and selects the Customer > No Credit Lock
    Then User deletes the Line item


  @TC_INVOICE_002533
  Scenario: Verify if the user is able to view empty calculations while entering an invalid part code in the create invoice screen.
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > IGST
    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
    Then User wrong part code and verifies the message


  @TC_INVOICE_002533
  Scenario: Verify if the user is able to change the default discount to more than the preferred value of a particular part code in the create invoice screen.
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    Then User click on New Invoice and selects the Customer > No Credit Lock
    Then User modifies the default discount and verifies the alert message

  @TC_INVOICE_000004423
  Scenario: Verify if the user is able to view additional discounts applied to all line items while mentioning a discount in the create invoice screen.
    Given Log In to KDMS with Koover Branch user type >No CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > Koovers Branch Type user
    And User creates a new order
    Then User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock
    And User updates and verifies the default discount


  Scenario: Verify if the user is able to view the set default branch of the customer while clicking the new invoice button in the invoice inquiry screen.
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    Then User click on New Invoice and selects the Customer > No Credit Lock and verifies the branch

#  @TC_INVOICE_00011231  @TC_INVOICE_00011231444
#  Scenario: Verify if the user is able to create a Consolidated Invoice with margin lock approval using Consolidated Invoice under the invoice section > IGST
#    Given Log In to KDMS
#    When User clicks submit button
#    When User click on Invoice- button
#    Then User click on ConsolidatedInvoice Button for no credit Lock > IGST
#    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
#    And User selected the chosen item from the list
#    And User select credit as payment
#    Then User searches for margin lock part code
#    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
#    Then User click chooses save link form Action Drop Down
#    And User click on Get Approval
#    Then User navigate to CreditLock page and Approves the Margin Lock IGST
#    Then User clicks on Create Invoice button and view the invoice in IGST
#    Then User verifies the Invoice creation
#    Then User verifies the stock deduction
#    When User click on Invoice- button
#    Then User click on ConsolidatedInvoice
#    Then User click on edit button and verifies the Amount > no creditLock IGST

  @TC_INVOICE_00025 @TC_INVOICE_00025234
  Scenario:  Verify if the user is able to create a Consolidated Invoice with margin lock approval using Consolidated Invoice under the invoice section > CGST
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    And User places an Purchase Order
    Then User click on ConsolidatedInvoice
    Then User click on New Invoice and selects the Customer > Credit Lock
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount for Stock Entry ref
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details
    Then User selects the CRM
    Then User click chooses save > override save link form Action Drop Down
    And User click on Get Approval
    Then User navigate to CreditLock page and Approves the Margin Lock CGST for No Credit Lock Customer
    Then User clicks on Create Invoice button and view the invoice in CGST with credit lock


  @TC_INVOICE_000236  @TC_INVOICE_000236444422
  Scenario: Verify if the user is able to create Consolidated Invoice with out credit lock approve using Consolidated Invoice under invoice section > IGST
    Given Log In to KDMS with Koover Branch user type > Without CreditLock > IGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > IGST
    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
    Then User updates and verifies the default discount
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST > Koovers branch user type
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User click on  > Invoice > ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock IGST

  @TC_INVOICE_000236
  Scenario:  Verify if the user is able to create Consolidated Invoice with out credit lock approve using Consolidated Invoice under invoice section > CGST.
    Given Log In to KDMS with Koover Branch user type >No CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > Koovers Branch Type user
    Then User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock
    Then User updates and verifies the default discount
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User click on  > Invoice > ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock > for Koovers Branch Type User


  @TC_INVOICE_000236
  Scenario: Verify if the user is able to create a Consolidated Invoice with margin lock approval using Consolidated Invoice under the invoice section > IGST > Koovers Branch Type User
    Given Log In to KDMS with Koover Branch user type > Without CreditLock > IGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > IGST
    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
    Then User updates and verifies the default discount
    And User selected the chosen item from the list
    Then User searches for margin lock part code
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST > Koovers branch user type
    Then User click chooses save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock IGST

  @TC_INVOICE_0003236 @TC_INVOICE_0002365555
  Scenario:  Verify if the user is able to create a Consolidated Invoice with margin lock approval using Consolidated Invoice under the invoice section > CGST
    Given Log In to KDMS with Koover Branch user type >No CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > Koovers Branch Type user
    Then User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock
    Then User updates and verifies the default discount
    Then User searches for margin lock part code
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User click on  > Invoice > ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > no creditLock > for Koovers Branch Type User

  @TC_INVOICE_0002236 @TC_INVOICE_0001236
  Scenario:  Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > CGST
    Given Log In to KDMS with Koover Branch user type >With CreditLock > CGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > Koovers Branch Type user
    Then User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock > CGST
    Then User updates and verifies the default discount
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction


  @TC_INVOICE_00012361
  Scenario: Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > IGST > Koovers Branch Type User
    Given Log In to KDMS with Koover Branch user type > With CreditLock > IGST
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > IGST
    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user
    Then User updates and verifies the default discount
    Then User click chooses save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User verifies the stock deduction

#  @TC_INVOICE_000123116  @TC_INVOICE_0023
#  Scenario: Verify if the Add Stock Material pop quantity is able to pre populate automatically.
#    Given Log In to KDMS with Koover Branch user type >With CreditLock > CGST
#    When User clicks submit button
#    When User click on Invoice- button
#    Then User click on ConsolidatedInvoice Button for credit Lock
#    Then User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock > CGST
#    Then User pre populated Qty in Add Stock popup


  @Consolidated_Invoice_without_credit_lock @TC_INVOICE_00000764236  @TC_INVOICE_0123466  @TC_INVOICE_0023
  Scenario:TC_INVOICE_023 Verify if credit note created automatically while price list is added for toyota and order is created for mahindra for > IGST.
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for credit Lock > TOD-TOYOTA > IGST
    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details > IGST
    Then User selects the CRM
    Then User click chooses save > override save link form Action Drop Down
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on edit button and verifies the Amount > creditLock IGST


#  @Consolidated_Invoice_without_credit_lock  @TC_INVOICE_00000764237644 @TC_INVOICE_000007642376  @TC_INVOICE_0123466  @TC_INVOICE_0023  @TC_INVOICE_00000764237655
#  Scenario:TC_INVOICE_023 Verify if TOD credit note created automatically for credit lock customer > IGST.
#    Given Log In to KDMS
#    When User clicks submit button
#    When User click on Invoice- button
#    Then User click on ConsolidatedInvoice Button for credit Lock > TOD-MAHINDRA > IGST
#    Then User click on New Invoice and selects the Customer > Credit Lock >IGST
#    And User selected the chosen item from the list
#    And User select credit as payment
#    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
#    Then User click chooses save link form Action Drop Down
#    And User click on Get Approval
#    Then User verifies the Consolidated Invoice details > IGST
#    Then User selects the CRM
#    Then User click chooses save > override save link form Action Drop Down
#    Then User verifies the Invoice creation
#    Then User verifies the stock deduction
#    When User clicks on Material Dispatch
#    Then User click on Consolidated Credit note
#    Then User searches the Invoice Number
#    And User click on view Credit Note icon
#    Then User verify the Credit Note and TOD amount
#
#
#  @TC_INVOICE_0023 @TC_INVOICE_0123467678  @TC_INVOICE_000007642376
#  Scenario:  Verify if the user is able to create Consolidated Invoice with  credit lock approve using Consolidated Invoice under invoice section > IGST.
#    Given Log In to KDMS
#    When User clicks submit button
#    When User click on Invoice- button
#    Then User click on ConsolidatedInvoice Button for no credit Lock > TOD-MAHINDRA > IGST
#    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
#    And User selected the chosen item from the list
#    And User select credit as payment
#    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
#    Then User click chooses save link form Action Drop Down
#    Then User verifies the Invoice creation
#    Then User verifies the stock deduction
#    When User clicks on Material Dispatch
#    Then User click on Consolidated Credit note
#    Then User searches the Invoice Number
#    And User click on view Credit Note icon
#    Then User verify the Credit Note and TOD amount


  @TC_INVOICE_0023 @TC_INVOICE_012346767811  @TC_INVOICE_000007642376
  Scenario:  Verify if TOD credit note created  for SALES ADMIN for credit lock customer > IGST
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock > TOD-MAHINDRA > IGST
    Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
    And User selected the chosen item from the list
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount > IGST
    Then User click chooses save link
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User log into Sales Admin and searches the invoice
    And User verify the CreditNote-TOD option in Printdropdown
    And User create a new creditnote-TOD
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on view button > consolidate invoice
    Then User verifies the newly created CreditNoteTOD number


  @Test2493879380247
  Scenario:  Verify stock_entry_ref_id for credit lock customer > CGST
    Given Log In to KDMS
    When User clicks submit button
    When User click on Invoice- button
    And User places an Purchase Order
    Then User click on ConsolidatedInvoice
    Then User click on New Invoice and selects the Customer > Credit Lock
    And User select credit as payment
    Then User enters the Qty ,Additional Discount and verifies the amount for Stock Entry ref
    Then User click chooses save link form Action Drop Down
    And User click on Get Approval
    Then User verifies the Consolidated Invoice details
    Then User selects the CRM
    Then User click chooses save > override save link form Action Drop Down
    And User click on Get Approval
    Then User navigate to CreditLock page and Approves the Margin Lock CGST for No Credit Lock Customer
    Then User clicks on Create Invoice button and view the invoice in CGST with credit lock
#    Then User verifies the Invoice successfully creation
    Then User verifies the Invoice creation
    Then User verifies the stock deduction
    Then User returns the Material and verifies the data in MatInventory table


  @NegativeScenarios1
  Scenario Outline: Verify the mandatory fields of Consolidate invoice new create page
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice Button for no credit Lock
    Then User click on New Invoice and selects the Customer > No Credit Lock
    And User selected the chosen item from the list
    Then User enters the Qty ,Additional Discount and verifies the amount
    And User chooses "<PaymentType>" in Payment Type
    And User chooses "<AssignTo>" in Assign To
    And User chooses "<ShippingAddress>" in Shipping Address
    Then User verifies the error message in hold and create invoice "<page>"

    Examples:
    |PaymentType|AssignTo|ShippingAddress|page|
    |Select     |Select  |Select         |CREATE_INVOICE|
    |Select     |Select  |-         |HOLD_INVOICE|


    @FieldValidationCreateInvoice
    Scenario Outline: Verify the fields for long and special characters in create invoice page
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on ConsolidatedInvoice Button for no credit Lock
      Then User click on New Invoice and selects the Customer > No Credit Lock
      And User verifies the "<CustomerPO>" "<InvoiceNumber>" "<VehicleNumber>" for special character


      Examples:
        | CustomerPO |InvoiceNumber|VehicleNumber|
        |!@#$^&*(_+/-|!@#$^&*(_+/- |!@#$^&*(_+/- |
        |\uD83D\uDE00          |\uD83D\uDE00           |\uD83D\uDE00           |
        |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|


  @FieldValidationHoldInvoice
      Scenario Outline:Verify the fields for long and special characters in HOLD invoice page
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on ConsolidatedInvoice
        Then User click on New Invoice and selects the Customer > Credit Lock
        And User selected the chosen item from the list
        And User select credit as payment
        Then User enters the Qty ,Additional Discount and verifies the amount
        Then User click chooses save link form Action Drop Down
        And User click on Get Approval
        Then User verifies the Consolidated Invoice details
        And User verifies the "<CustomerPO>" "<InvoiceNumber>" "<VehicleNumber>" for special character

        Examples:
          | CustomerPO |InvoiceNumber|VehicleNumber|
          |!@#$^&*(_+/-|!@#$^&*(_+/- |!@#$^&*(_+/- |
          |\uD83D\uDE00          |\uD83D\uDE00           |\uD83D\uDE00           |
          |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|

      @DeleteHoldInvoice
      Scenario: Verify user is able to delete hold invoice and again create a new invocie for same order
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on ConsolidatedInvoice
        Then User click on New Invoice and selects the Customer > Credit Lock
        And User selected the chosen item from the list
        And User select credit as payment
        Then User enters the Qty ,Additional Discount and verifies the amount
        Then User click chooses save link form Action Drop Down
        And User click on Get Approval
        And User deletes the Hold Invoice
        Then User click on New Invoice and selects the Customer > Credit Lock
        And User selected the chosen item from the list
        And User select credit as payment
        Then User enters the Qty ,Additional Discount and verifies the amount
        Then User click chooses save link form Action Drop Down
        And User click on Get Approval
        Then User verifies the Consolidated Invoice details
        Then User click chooses save > override save link form Action Drop Down
        Then User verifies the Invoice creation
        When User click on Invoice- button
        Then User click on ConsolidatedInvoice
        Then User click on view button > consolidate invoice
        Then User verifies the stock deduction
        Then User changes the status to Delivered
        Then User verifies the status


      @VerifyItemLineItems
      Scenario Outline: Verify the fields for long and special characters in create invoice page
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on ConsolidatedInvoice
        Then User click on New Invoice and selects the Customer > Credit Lock
        And User selected the chosen item from the list
        And User select credit as payment
        Then User verifies the "<Qty>", "<Discount>" and "<Discount>"

        Examples:
        |Qty|Discount|Discount|
        |!@#$^&*(_+/-|!@#$^&*(_+/- |!@#$^&*(_+/- |
        |\uD83D\uDE00          |\uD83D\uDE00           |\uD83D\uDE00           |
        |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|

  @VerifyQtyField
  Scenario Outline: Verify the Qty fields for long and special characters in create invoice page
    Given Log In to DMS
    When User clicks submit button
    When User click on Invoice- button
    Then User click on ConsolidatedInvoice
    Then User click on New Invoice and selects the Customer > Credit Lock
    And User selected the chosen item from the list
    And User select credit as payment
    Then User verifies the "<Qty>"

    Examples:
      |Qty|Discount|Discount|
      |!@#$^&*(_+/-|!@#$^&*(_+/- |!@#$^&*(_+/- |
      |\uD83D\uDE00          |\uD83D\uDE00           |\uD83D\uDE00           |
      |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerwjahsdhlDJSLhdA|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerw231231231312353453444444444444444|


























































