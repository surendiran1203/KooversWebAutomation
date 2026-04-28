@test
#@MaterialDispatch
@TellerDispatch
@Suhas
@MaterialDispatch
Feature: Telecaller Dispatch


  Scenario: Verify whether the User is able to find existing TeleCaller DISPATCH details with Invoice Status as All.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the fromdate, todate and chooses invoice status as All
    Then User verifies the Invoice Status


  Scenario: Verify whether the User is able to find existing TeleCaller DISPATCH details with Invoice Status as READY TO DISPATCH.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the fromdate, todate and chooses invoice status as READY TO DISPATCH
    Then User verifies the READY TO DISPATCH Invoice Status



  Scenario: Verify whether the User is able to find existing TeleCaller DISPATCH details with Invoice Status as DISPATCHED.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the fromdate, todate and chooses invoice status as DISPATCHED
    Then User verifies the DISPATCHED Invoice Status



  Scenario: Verify whether the User is able to find existing TeleCaller DISPATCH details with Invoice Status as DELIVERED.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the fromdate, todate and chooses invoice status as DELIVERED
    Then User verifies the DELIVERED Invoice Status


  Scenario: Verify whether the User is able to find existing TeleCaller DISPATCH details with Invoice Status as CANCELLED.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the fromdate, todate and chooses invoice status as CANCELLED
    Then User verifies the CANCELLED Invoice Status


    @Test2379812734
  Scenario: Verify whether the User is able to find existing DISPATCH details with Invoice number.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters Date ,Invoice number and click on search button
    Then User verifies the invoice number in TeleCaller


  Scenario: Verify whether the User is able to find existing DISPATCH details with search text field.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search




  Scenario: Verify whether the User is able to view and print(Regular) existing DISPATCH invoice details
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search
    Then User view the Dispatch Material
    Then User clicks on Print Drop Down and chooses the Regular Option
    Then User verifies the Sales Order invoice Details

#  @Tc_TeleCaller_01
#  Scenario: Verify whether the User is able to view and print(Proforma Invoice) existing DISPATCH invoice details.
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on Material Dispatch
#    Then User click on Telecaller
#    And User enters the invoice in Text search text box
#    Then User verifies the invoice number in TeleCaller > Text Search
#    Then User view the Dispatch Material
#    Then User clicks on Print Drop Down and chooses the Proforma Invoice Option
#    Then User verifies the Sales Order Performa invoice Details



  Scenario: Verify whether the User is able to view and print(Pick List) existing DISPATCH invoice details.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search
    Then User view the Dispatch Material
    Then User clicks on Print Drop Down and chooses the Pick Invoice Option
    Then User verifies the Sales Order Pick List invoice Details




  @Test427934872
  Scenario:Verify whether the User is able to Print the invoice details.
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search
    And User click on Print from Select DropDown
    Then User verifies the sales invoice


  Scenario: Verify whether the User is able to Update the status of Existing dispatch invoice  list.(Received info) with Delivery status Open
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search
    Then User Update Delivery status to Open

  @Tele_001
  Scenario: Verify whether the User is able to Update the status of Existing dispatch invoice  list.(Received info) with Delivery status Close
    Given Log In to DMS
    When User clicks submit button
    When User clicks on Material Dispatch
    Then User click on Telecaller
    And User enters the invoice in Text search text box
    Then User verifies the invoice number in TeleCaller > Text Search
    Then User Update Delivery status to Open
    Then User Updates Delivery status to Close