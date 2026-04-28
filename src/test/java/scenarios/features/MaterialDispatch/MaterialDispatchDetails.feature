

@test
@MaterialDispatch1
@Suhas
@MaterialDispatch
  Feature: Material Dispatch

  @TC_Enter_Dispatch_Detail_001  @VerifyAllStatus @Sanity
    Scenario:TC_Enter_Dispatch_Detail_001 Verify whether the User is able to find existing DISPATCH details with Invoice Status as All.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      Then User verifies the result for All Status


  @TC_Enter_Dispatch_Detail_002  @VerifyReady_To_Dispatch_Status
    Scenario:TC_Enter_Dispatch_Detail_002 Verify whether the User is able to find existing DISPATCH details with Invoice status as Ready to Dispatch.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for READY TO DISPATCH Invoice Status
      Then User verifies the result for Ready To Dispatch Status



    @TC_Enter_Dispatch_Detail_003  @VerifyDispatchedStatus
    Scenario:TC_Enter_Dispatch_Detail_003 Verify whether the User is able to find existing DISPATCH details with Invoice status as Dispatched
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for DISPATCH Invoice Status
      Then User verifies the result for Dispatched Status



    @TC_Enter_Dispatch_Detail_004   @VerifyDeliveredStatus
    Scenario:TC_Enter_Dispatch_Detail_004 Verify whether the User is able to find existing DISPATCH details with Invoice status as Delivered.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for Delivered Invoice Status
      Then User verifies the result for Delivered Status



    @TC_Enter_Dispatch_Detail_005  @VerifyCancelledStatus
    Scenario:TC_Enter_Dispatch_Detail_005 Verify whether the User is able to find existing DISPATCH details with Invoice status as Cancelled.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for Cancelled Invoice Status
      Then User verifies the result for Cancelled Status



    @TC_Enter_Dispatch_Detail_006  @InvoiceNumberSearch
    Scenario:Verify whether the User is able to find existing DISPATCH details with Invoice number.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User search for Material Dispatch Invoice number
      Then User verifies the Material Dispatch invoice result

    @TC_Enter_Dispatch_Detail_00116  @InvoiceNumberSearch
    Scenario Outline:Verify  Invoice number textbox in Enter Material dispatch Page.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User search for Material Dispatch Invoice number
      Then User Verify the "<Number>" Invoice number textbox

      Examples:
        | Number |
        |!@#$^&*(_+/-|
        |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerwjahsdhlDJSLhdA|


    @TC_Enter_Dispatch_Detail_0006  @InvoiceNumberSearch
    Scenario:Verify whether the User is able to find existing OPEN details with Invoice number.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User enters the Material Dispatch Invoice Status OPEN
#      Then Verifies the result  for Invoice Status OPEN



  @TC_Enter_Dispatch_Detail_008   @VerifySearchTextField
    Scenario:TC_Enter_Dispatch_Detail_008 Verify whether the User is able to find existing DISPATCH details with search text field.
      Given Log In to DMS
    When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
#      And User enters the Invoice Number in search text field in Material Dispatch
#      Then Verifies the result  for Material Dispatch Invoice number text search result
      And User enters the Material Dispatch CustomerName
      Then Verifies the result  for Material Dispatch Customer name





    @TC_Enter_Dispatch_Detail_009   @ViewDISPATCH_details @Sanity
    Scenario:TC_Enter_Dispatch_Detail_009 Verify whether the User is able to view existing DISPATCH details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      Then User view the Dispatch Material







    @TC_Enter_Dispatch_Detail_010  @Print_invoice_DISPATCH_REGULAR_invoice_details
    Scenario:TC_Enter_Dispatch_Detail_010 Verify whether the User is able to view and print(Regular) existing DISPATCH invoice details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      Then User view the Dispatch Material
      Then User clicks on Print Drop Down and chooses the Regular Option
      Then User verifies the Sales Order invoice Details



#    @TC_Enter_Dispatch_Detail_011  @Print_invoice_DISPATCH_PROFORMA_invoice_details
#    Scenario:TC_Enter_Dispatch_Detail_011 Verify whether the User is able to view and print(Proforma Invoice) existing DISPATCH invoice details.
#      Given Log In to DMS
#      When User clicks submit button
#      When User clicks on Material Dispatch
#      Then User click on Enter Dispatch Details
#      Then User view the Dispatch Material
#      Then User clicks on Print Drop Down and chooses the Proforma Invoice Option
#      Then User verifies the Sales Order Performa invoice Details



    @TC_Enter_Dispatch_Detail_012  @Print_Pick_list
    Scenario:Verify whether the User is able to view and print(Pick List) existing DISPATCH invoice details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      Then User view the Dispatch Material
      Then User clicks on Print Drop Down and chooses the Pick Invoice Option
      Then User verifies the Sales Order Pick List invoice Details




      @TC_Enter_Dispatch_Detail_013  @UpdateDispatchDetails @Sanity @TC_Enter_Dispatch_Detail_014
      Scenario:TC_Enter_Dispatch_Detail_013 Verify whether the User is able to update the Dispatch details with empty fields.
        Given Log In to DMS
        When User clicks submit button
        When User clicks on Material Dispatch
        Then User click on Enter Dispatch Details
        And User search for Open status invoice > Dispatch
#        Then User click on Dispatch button
        Then User verifies the mandatory field



      @TC_Enter_Dispatch_Detail_014  @Reschedule_Item_tobe_Dispatched_MandatoryFiled  @Sanity
      Scenario:TC_Enter_Dispatch_Detail_014 Verify whether the User is able to reschedule the item to be Dispatched with mandatory fields.
        Given Log In to DMS
        When User clicks submit button
        When User clicks on Material Dispatch
        Then User click on Enter Dispatch Details
        And User search for Open status invoice > Dispatch
        Then User enters the name , Date, Driver number and click on Ok button in Ninety min
        Then User verifies the updated reschedule





    @TC_Enter_Dispatch_Detail_015  @TC_Enter_Dispatch_Detail_014 @Reschedule_DispatchItem-RescheduleItem_MandatoryFiled @Smoke
    Scenario:TC_Enter_Dispatch_Detail_015 Verify whether the User is able to dispatch the rescheduled item with mandatory fields.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for DISPATCH Invoice Status
      Then User enters the Name , Date, Driver number and click on Ok button for Reschedule Dispatch
      Then User verifies the updated reschedule status to OPEN in Ninety min







    @TC_Enter_Dispatch_Detail_018   @UpdateStatusExisting_dispatch_invoice_(Received_info)  @Sanity
    Scenario:TC_Enter_Dispatch_Detail_018 Verify whether the User is able to Update the status of Existing dispatch invoice  list.(Received info)
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      And User click on Update Status
      And User enters the Name , Date, Remark and click ok button


    @TC_Enter_Dispatch_Detail_018   @UpdateStatusExisting_dispatch_invoice_(Received_info)  @Sanity
    Scenario Outline:TC_Enter_Dispatch_Detail_018 Verify whether the User is able to verify the name textbox in Update the status of Existing dispatch invoice  list.(Received info)
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      And User click on Update Status
      Then User verifies the Name "<Name>" fields
      Examples:
        | Name |
        |!@#$^&*(_+/-|
        |rqwerrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrerwjahsdhlDJSLhdA|

    @TC_Enter_Dispatch_Detail_0146    @Dispatch_rescheduled_item_tobe_Dispatched_necessary_fields  @Smoke
    Scenario:TC_Enter_Dispatch_Detail_016 Verify whether the User is able to dispatch the rescheduled item to be Dispatched with necessary fields.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User search for Open status invoice
      Then User verifies the mandatory field in Dispatch Details

      @FieldValidation0167
    Scenario Outline:TC_Enter_Dispatch_Detail_016 Verify whether the User is able to dispatch the rescheduled item to be Dispatched with necessary fields.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User search for Open status invoice
      Then User verifies the field "<Driver Number>", "<vehicle Number>", "<Courier Docket No>", "<Transport Invoice Number>", "<Transport Invoice Amount>", "<Number of Boxes>", "<Weights>", "<Location>"  in Dispatch Details
      Examples:
        | Driver Number | vehicle Number | Courier Docket No | Transport Invoice Number | Transport Invoice Amount | Number of Boxes | Weights | Location |
        |!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|!@#$%^&*()|
        |QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|QWERTYUIOOIUOIP|
        |1234567890112  |1234567890112  |123456789011223424242423423423424239749823749723496666|23432423423432424234|3242342234234|24352379879|78997234239808|qweqeqw23424678e809809|
        |123werwr4567890112  |123werwr4567890112  |1234567890112werwer23424242423423423424239749823749723496666|2343werwer2423423432424234|32423ewrw42234234|24352ewrw379879|789qwe972ewrw34239808|qweqeqw23424678e809809|






    @TC_Enter_Dispatch_Detail_019  @UpdateStatusExisting_dispatch_invoice_(Packing_info)  @Sanity
    Scenario:Verify whether the User is able to Update the status of Existing dispatch invoice  list.(Packing info)
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      And User click on Update Status
      Then User changes the status to package info and enters the packed by and click ok button



    @TC_Enter_Dispatch_Detail_020  @UpdateRemark_Existing_dispatch_invoice_list
    Scenario:TC_Enter_Dispatch_Detail_020 Verify whether the User is able to Update the Remarks of Existing dispatch invoice  list.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      And User click on Update remark from Status Drop Down
      Then User Updates the remark and click on ok button



    @TC_Enter_Dispatch_Detail_021  @Update_E-WaybillNumber
    Scenario:TC_Enter_Dispatch_Detail_021 Verify whether the User is able to Update E-Way bill Number for existing dispatch invoice  list.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      And User click on Update E-way bill Number from Status Drop Down
      Then User enters the E-Way bill


    @TC_Enter_Dispatch_Detail_007  @verify_colour_existing_items  @Sanity
    Scenario:TC_Enter_Dispatch_Detail_007 Verify whether the User is able to verify the colour of existing line items.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on Enter Dispatch Details
      And User searches for All Invoice Status
      Then User verifies the OPEN status color
      Then User verifies the IRN check failure



    @TC_Enter_Dispatch_Detail_016    @Dispatch_rescheduled_item_tobe_Dispatched_necessary_fields  @Smoke
      Scenario:TC_Enter_Dispatch_Detail_016 Verify whether the User is able to dispatch the rescheduled item to be Dispatched with necessary fields.
        Given Log In to DMS
      When User clicks submit button
        When User clicks on Material Dispatch
        Then User click on Enter Dispatch Details
        And User searches for DISPATCH Invoice Status
        Then User enters All the details including  name , Date, Driver number and click on Ok button for Reschedule Dispatch
        Then User verifies the updated reschedule status to OPEN in Material Dispatch



      @TC_Enter_Dispatch_Detail_017  @Rescheduled_item_necessary_fields
      Scenario:TC_Enter_Dispatch_Detail_017 Verify whether the User is able to dispatch the item with necessary  fields.
        Given Log In to DMS
        When User clicks submit button
        When User clicks on Material Dispatch
        Then User click on Enter Dispatch Details
        And User search for Open status invoice
        Then User enters All the details like Driver name , Date, Driver number and click on Ok button in Ninety min
        Then User verifies the updated reschedule status to Dispatch in Material Dispatch





















