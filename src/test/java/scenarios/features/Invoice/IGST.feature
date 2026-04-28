
#@Invoice
  @IGSTInvoice
  Feature:IGST Invoice

#    @TC_INVOICE_009  @IGST-Invoice_Margin_Lock
#    Scenario:TC_INVOICE_009 Verify if the user is able to create IGST invoice with margin lock approve using IGST Invoice List(Manager) under invoice section.
#      Given Log In to DMS
#      When User clicks submit button
#      When User click on Invoice- button
#      Then User click on IGST button with Margin Lock
#      And User enters the customer name and click search button > Margin Lock > IGST invoice
#      Then User verify the invoice product code and deleting the order
#      Then User enters the Quantity for IGST
#      And User click on Get Approval
#      Then User verifies the details for IGST HOLD Invoice
#      Then User navigate to CreditLock page and Approves the Credit Lock
#      Then User verifies the Profit margin for one or more items (highlighted) is negative error message.




   # @TC_INVOICE_008  @IGST-Invoice_Credit_Lock @Smoke @Sanity
    Scenario:TC_INVOICE_008 Verify if the user is able to create IGST invoice with credit lock approve using IGST Invoice List(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on IGST button
      And User enters the customer name and click search button > Credit Lock > IGST invoice
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity for IGST
      And User click on Get Approval
      Then User verifies the Invoice details > IGST
      Then User click chooses save link form Action Drop Down
      Then User verifies the Invoice successfully creation



    #@TC_INVOICE_010  @IGST-Invoice_without_Credit_Lock  @Smoke  @Sanity
    Scenario:TC_INVOICE_010 Verify if the user is able to create IGST invoice with out credit lock approve using IGST Invoice List(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on IGST button with no Credit Lock
      And User enters the customer name and click search button > No Credit Lock > IGST invoice
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity in No Credit
      Then User verifies the Invoice creation



    @TC_INVOICE_011  @ModifyInvoice(IGST) @Sanity
    Scenario:TC_INVOICE_011 Verify if the user is able to modify invoice details using IGST Invoice List(Manager) under invoice secion.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on IGST button
      And User enters the customer name and click search button > Credit Lock > IGST invoice
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity for IGST
      And User click on Get Approval
      Then User verifies the Invoice details > IGST
      Then User click chooses save link form Action Drop Down
      Then User verifies the Invoice successfully creation
      When User click on Invoice- button
      Then User click on IGST
      Then User enters searches the IGST invoice
      Then User edit the Item amount in IGST
      Then User verifies the subTotal in IGST
      Then User verifies the Grand Total in IGST



    @TC_INVOICE_012  @View_invoice_details_and_Update_item_status_updated_OPEN-DELIVERED(IGST-invoice)  @Sanity
    Scenario:TC_INVOICE_012 Verify if the user is able to view specific invoice details and item status updated OPEN  to DELIVERED using IGST Invoice List(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on IGST button
      And User enters the customer name and click search button > Credit Lock > IGST invoice
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity for IGST
      And User click on Get Approval
      Then User verifies the Invoice details > IGST
      Then User click chooses save link form Action Drop Down
      Then User verifies the Invoice successfully creation
#      When User click on Invoice- button
#
#      Then User enters searches the IGST invoice
#      Then User edit the Item amount in IGST
      Then User changes the status to Delivered
      Then User verifies the status



    @TC_INVOICE_013  @View_invoice_details_and_Update_item_status_updatedDELIVERED-RETURN(IGST-invoice) @Sanity
    Scenario:TC_INVOICE_013 Verify if the user is able to view specific invoice details and item status updated DELIVERED  to RETURN using IGST Invoice List(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on IGST button
      And User enters the customer name and click search button > Credit Lock > IGST invoice
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity for IGST
      And User click on Get Approval
      Then User verifies the Invoice details > IGST
      Then User click chooses save link form Action Drop Down
      Then User verifies the Invoice successfully creation
#      When User click on Invoice- button
#
#      Then User enters searches the IGST invoice
#      Then User edit the Item amount in IGST
#      Then User changes the status to Delivered
#      Then User verifies the status
      Then User changes the status to Return
      Then User verifies the return status


#    Scenario:Verify if the user is able to generate IRN number for created invoice in IGST Invoice list(Manager) under invoice section.
#      Given Log In to DMS
#      When User clicks submit button
#      When User click on Invoice- button
#      Then User click on IGST button
#      Then User enters searches the invoice
#      Then User click on view button
#      Then User click on E-invoice Drop-Down button and chooses E Invoice Generate





