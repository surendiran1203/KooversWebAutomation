
@test
@NinetyMinDispatch
@Suhas
@MaterialDispatch
Feature:NinetyMin Dispatch

When User clicks submit button
    @TC_90_Mins_Invoice_Dispatch_022  @VerifyAllStatus  @Sanity
    Scenario:TC_90_Mins_Invoice_Dispatch_022 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice Status as All.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User searches for All Invoice Status
      Then User verifies the result for All Status in ninety minutes dispatch


    @TC_90_Mins_Invoice_Dispatch_023  @Invoice_Status_Ready_to_dispatch @Smoke
    Scenario:TC_90_Mins_Invoice_Dispatch_023 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice Status as Ready to dispatch.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User searches for READY TO DISPATCH Invoice Status
      Then User verifies the result for READY TO DISPATCH Status in ninety minutes dispatch


    @TC_90_Mins_Invoice_Dispatch_024  @Invoice_Status_Dispatched  @Smoke
    Scenario:TC_90_Mins_Invoice_Dispatch_024 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice Status as Dispatched.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User searches for DISPATCH Invoice Status
      Then User verifies the result for DISPATCH Status in ninety minutes dispatch






  @TC_90_Mins_Invoice_Dispatch_025  @Invoice_Status_Delivered
    Scenario:TC_90_Mins_Invoice_Dispatch_025 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice Status as Delivered.
      Given Log In to DMS
    When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User searches for Delivered Invoice Status
      Then User verifies the result for DELIVERED Status in ninety minutes dispatch




    @TC_90_Mins_Invoice_Dispatch_026    @Invoice_Status_Cancelled
    Scenario:TC_90_Mins_Invoice_Dispatch_026 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice Status as Cancelled.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User searches for Cancelled Invoice Status
      Then User verifies the result for Cancelled Status in ninety minutes dispatch



    @TC_90_Mins_Invoice_Dispatch_027  @Search_Invoice_number
    Scenario:TC_90_Mins_Invoice_Dispatch_027 Verify whether the User is able to find existing 90 mins  DISPATCH details with Invoice number.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User search for 90 min Invoice number
      Then User verifies the 90 min invoice result



    @TC_90_Mins_Invoice_Dispatch_028  @SearchTextField
    Scenario:Verify whether the User is able to find existing 90 mins  DISPATCH details with search text field.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      And User enters the 90 min CustomerName
      Then Verifies the result  for 90 min Customer name





    @TC_90_Mins_Invoice_Dispatch_029  @View_Dispatch_Details
    Scenario:TC_90_Mins_Invoice_Dispatch_030 Verify whether the User is able to view existing 90 mins DISPATCH details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      Then User view the Dispatch Material



    @TC_90_Mins_Invoice_Dispatch_031  @View_print(Proforma_Invoice)
    Scenario:TC_90_Mins_Invoice_Dispatch_031 Verify whether the User is able to view and print(Proforma Invoice) existing 90 mins  DISPATCH invoice details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      Then User view the Dispatch Material
      Then User clicks on Print Drop Down and chooses the Regular Option
      Then User verifies the Sales Order invoice Details




      @TC_90_Mins_Invoice_Dispatch_030  @View_print(Regular)
    Scenario:TC_90_Mins_Invoice_Dispatch_030 Verify whether the User is able to view and print(Regular) existing 90 mins  DISPATCH invoice details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      Then User view the Dispatch Material
      Then User clicks on Print Drop Down and chooses the Pick Invoice Option
      Then User verifies the Sales Order Pick List invoice Details


    @TC_90_Mins_Invoice_Dispatch_035  @Verify_Cancel_Invoice  @Sanity
    Scenario:TC_90_Mins_Invoice_Dispatch_035 Verify whether the User is able to Cancel Invoice for existing 90 mins  DISPATCH invoice details.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      Then User view the Dispatch Material
      Then User click on cancel invoice button



    @TC_90_Mins_Invoice_Dispatch_036   @Update_Dispatch_details
    Scenario:TC_90_Mins_Invoice_Dispatch_036 Verify whether the User is able to update the Dispatch details with empty fields in 90 mins Dispatch Invoice.
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      Then User click on Dispatch button
      Then User verifies the mandatory field






    @TC_90_Mins_Invoice_Dispatch_041  @Update_Status(Received_info)
    Scenario:TC_90_Mins_Invoice_Dispatch_041 Verify whether the User is able to Update the status of Existing 90 mins dispatch invoice  list.(Received info)
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      And User click on Update Status
      And User enters the Name , Date, Remark and click ok button


    @TC_90_Mins_Invoice_Dispatch_042  @Update_Status(Packing_info)
    Scenario:TC_90_Mins_Invoice_Dispatch_042 Verify whether the User is able to Update the status of Existing 90 mins dispatch invoice  list.(Packing info)
      Given Log In to DMS
      When User clicks submit button
      When User clicks on Material Dispatch
      Then User click on NinetyMin Dispatch Button
      Then User enters the 90 min Invoice Number
      And User click on Update Status
      Then User changes the status to package info and enters the packed by and click ok button > Ninety min


  @TC_90_Mins_Invoice_Dispatch_043  @Update_remark
  Scenario:TC_90_Mins_Invoice_Dispatch_043 Verify whether the User is able to Update the Remarks of Existing 90 mins dispatch invoice  list.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on NinetyMin Dispatch Button
    And User searches for All Invoice Status
    And User click on Update remark from Status Drop Down
    Then User Updates the remark and click on ok button




  @TC_90_Mins_Invoice_Dispatch_037   @Dispatch_Rescheduled_item_tobe_Dispatched_mandatory_fields  @Sanity
  Scenario:TC_90_Mins_Invoice_Dispatch_037 Verify whether the User is able to dispatch the rescheduled item to be Dispatched with mandatory fields in 90 mins Dispatch Invoice.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on NinetyMin Dispatch Button
    Then User enters the 90 min Invoice Number
    Then User search for open status invoice and click on dispatch button
    Then User enters All the details like Driver name , Date, Driver number and click on Ok button in Ninety min
    Then User verifies the updated reschedule status to Dispatch in Ninety min



  @TC_90_Mins_Invoice_Dispatch_038  @Reschedule_item_tobe_Dispatched_mandatory_fields @Sanity
  Scenario:TC_90_Mins_Invoice_Dispatch_038 Verify whether the User is able to reschedule the item to be Dispatched with mandatory fields in 90 mins Dispatch Invoice.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on NinetyMin Dispatch Button
    And User searches for DISPATCH Invoice Status
    Then User enters the Name , Date, Driver number and click on Ok button for Reschedule Dispatch
    Then User verifies the updated reschedule status to OPEN in Ninety min


  @TC_90_Mins_Invoice_Dispatch_039   @Reschedule_item_tobe_Dispatched_necessary_fields  @Sanity
  Scenario:TC_90_Mins_Invoice_Dispatch_039 Verify whether the User is able to reschedule the item to be Dispatched with necessary fields in 90 mins Dispatch Invoice.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on NinetyMin Dispatch Button
    Then User search for open status invoice and click on dispatch button
    Then User enters the name , Date, Driver number and click on Ok button in Ninety min
    Then User verifies the updated reschedule status to Dispatch in Ninety min


  @TC_90_Mins_Invoice_Dispatch_040  @Dispatch_Rescheduled_item_necessary_fields
  Scenario:TC_90_Mins_Invoice_Dispatch_040 Verify whether the User is able to dispatch the rescheduled item with necessary  fields in 90 mins Dispatch Invoice.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on NinetyMin Dispatch Button
    And User searches for DISPATCH Invoice Status
    Then User enters the Name , Date, Driver number and click on Ok button for Reschedule Dispatch
    Then User verifies the updated reschedule status to OPEN in Ninety min

























