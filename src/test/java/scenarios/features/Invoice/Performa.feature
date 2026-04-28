@test
@Invoice
@Suhas
  @Proforma
  Feature: Proforma

      @TC_INVOICE_018  @Create_CGST-IGST_Invoice(Proforma_Invoice) @Smoke @Sanity
      Scenario:TC_INVOICE_018 Verify if the user is able to create CGST-SGST Invoice using Proforma Invoice Under Invoice section.
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on ConsolidatedInvoice Button for no credit Lock
        When User click on Invoice- button
        Then User click on ProformaInvoice Button
        And User selects CGST-IGST from Drop Down and search the customer name
        Then User click Save Button and verify invoice number




      @TC_INVOICE_019  @View_And_Create_IGST_Invoice(Proforma_Invoice)  @Sanity
      Scenario:TC_INVOICE_019 Verify if the user is able to view the created invoice details using Proforma invoices IGST under invoice section.
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on ProformaInvoice Button
        Then User enters the invoice number and verifies the invoice



#      @TC_INVOICE_020  @View_IGST_Invoice(Proforma_invoices)
#      Scenario:TC_INVOICE_020 Verify if the user is able to view the created invoice details using Proforma invoices IGST under invoice section.
#        Given Log In to KDMS
#        When User clicks submit button
#        When User click on Invoice- button
#        Then User click on ConsolidatedInvoice Button for no credit Lock > IGST
#        Then User click on New Invoice and selects the Customer > No Credit Lock >IGST
#        When User click on Invoice- button
#        Then User click on ProformaInvoice Button
#        And User selects IGST from Drop Down and search the customer name
#        Then User click Save Button and verify invoice number > IGST





