
#  @Invoice
@CGST-IGSTInvoice
  Feature: CGST_IGST

   # @TC_INVOICE_001   @Invoice(CGST-IGST)_credit_Lock @Smoke  @Sanity

    Scenario:TC_INVOICE_001 Verify if the user is able to create CGST-SGST invoice with credit lock approve using CGST-SGST(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on CGST-IGST button for Credit Lock Invoice
      And User enters the customer name and click search button for > Credit Lock > CGST-IGST
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity
      And User click on Get Approval
      Then User verifies the Consolidated Invoice details
      Then User click chooses save > override save link form Action Drop Down
      Then User verifies the Invoice successfully creation





#    @TC_INVOICE_002   @Invoice(CGST-IGST)_margin_Lock
#    Scenario:TC_INVOICE_002 Verify if the user is able to create CGST-SGST invoice with margin lock approve using CGST-SGST(Manager) under invoice section.
#      Given Log In to DMS
#      When User clicks submit button
#      When User click on Invoice- button
#      Then User click on CGST-IGST button for Margin Lock
#      And User enters the customer name and click search button for > No Credit Lock > in CGST-IGST
#      Then User searches for margin lock prat code > CGST and IGST
#      Then User verify the invoice product code and deleting the order
#      Then User enters the Quantity for Margin Lock
#      And User click on Get Approval for Margin Lock
#      Then User verifies the details
#      Then User navigate to CreditLock page and Approves the Credit Lock
#      Then User verifies the Profit margin for one or more items (highlighted) is negative error message for Consolidated Invoice





    #@TC_INVOICE_003   @Invoice(CGST-IGST)_without_margin_Lock @Smoke  @Sanity
    Scenario:TC_INVOICE_003 Verify if the user is able to create CGST-SGST invoice with out credit lock approve using CGST-SGST(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on CGST-IGST button without Credit Lock
      And User enters the customer name and click search button for > No Credit Lock > in CGST-IGST
      Then User verify the invoice product code and deleting the order
      Then User enters the Quantity
      Then User verifies the Invoice creation







    @TC_INVOICE_005   @ModifyInvoice_details_CGST-SGST(Manager) @Sanity
      Scenario:TC_INVOICE_005 Verify if the user is able to modify invoice details using CGST-SGST(Manager) under invoice secion.

        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on CGST-IGST button
        Then User enters searches the invoice
        Then User edit the Item amount
        Then User verifies the subTotal
        Then User verifies the Grand Total



    @TC_INVOICE_006  @View_invoice_details_and_Update_item_status_updated_OPEN-DELIVERED  @Sanity
    Scenario:TC_INVOICE_006 Verify if the user is able to view specific invoice details and item status updated OPEN  to DELIVERED using CGST-SGST(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on CGST-IGST button
      Then User enters searches the invoice
      Then User click on view button
      Then User changes the status to Delivered
      Then User verifies the status





    @TC_INVOICE_007  @View_invoice_details_and_Update_item_status_updated_DELIVERED_RETURNED  @Sanity
    Scenario:TC_INVOICE_007 Verify if the user is able to view specific invoice details and item status updated DELIVERED to RETURNED using CGST-SGST(Manager) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on CGST-IGST button
      Then User enters searches the delivered invoice
      Then User click on view button
      Then User changes the status to Return
      Then User verifies the return status





    #@TC_INVOICE_026  @View_Specific_Hold_Invoice_FromDate-ToDate  @Smoke  @Sanity
    Scenario:TC_INVOICE_026 Verify if the user is able to view Specific Hold Invoice Under Hold invoice Inq(admin) based on selection of From Date and To Date under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on Hold Invoice
      And User enters the date
      Then User verifies the data






#    @TC_INVOICE_008  @Generate_IRN(CGST-IGST)
#    Scenario:TC_INVOICE_008 Verify if the user is able to generate IRN number for created invoice in CGST-SGST(Manager) under invoice section.
#      Given Log In to DMS
#      When User clicks submit button
#      When User click on Invoice- button
#      Then User click on CGST-IGST button
#      Then User enters searches the invoice
#      Then User click on view button
#      Then User click on E-invoice Drop-Down button and chooses E Invoice Generate







