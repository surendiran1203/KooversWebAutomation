@test
@Invoice
@Suhas
  @InsuranceInvoice
  Feature: Insurance Invoice List

    @TC_INVOICE_015  @Create_customer_invoice_using_customer_search(Insurance_invoice)
    Scenario:TC_INVOICE_015 Verify if the user is able to create customer invoice list using selecting customer search in Insurance invoice list(admin) under invoice section.
      Given Log In to DMS
      When User clicks submit button
      When User click on Invoice- button
      Then User click on Insurance invoice button
      And User enters the Insurance customer name and click search button
      Then User selects the Insurance order from billing branch popUp
      Then User enters the Quantity for Insurance Order
      Then User verifies the Invoice creation



      @TC_INVOICE_016  @View_modifyCreate_invoice_details_using_specific_invoice_no(insurance_invoice)  @Sanity
      Scenario:TC_INVOICE_016 Verify if the user is able to view and modify the created invoice details using specific invoice no in insurance invoice list(admin) under invoice secion.
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on Insurance invoice button
        And User searches the Insurance Invoice Number
        Then User click on view button
        And User edits the dispatch remark
        Then User verifies the Remark Update



      @TC_INVOICE_017   @View_modifyCreate_invoice_details_using_FromDate-ToDate_(insurance_invoice) @Smoke @Sanity
      Scenario:TC_INVOICE_017 Verify if the user is able to view and modify the created invoice details using from and to date search in Insurance invoice List(admin) under invoice section.
        Given Log In to DMS
        When User clicks submit button
        When User click on Invoice- button
        Then User click on Insurance invoice button
        And User enters the Insurance customer name and click search button
        Then User selects the Insurance order from billing branch popUp
        Then User enters the Quantity for Insurance Order
        Then User verifies the Invoice creation
        When User click on Invoice- button
        Then User click on Insurance invoice button and enters from and to date
        Then User click on view button
        And User click on print drop down and click on Regular option







