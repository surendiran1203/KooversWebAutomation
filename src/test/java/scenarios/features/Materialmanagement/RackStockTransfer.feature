@test @Materialmanagement @Teja
@Teja
Feature: Rackstocktransfer

  @StockTransferFromOneRacktoAnother_validatingpartcode_001 @validation_issues
  Scenario Outline: TC_Material_management_001 Verify if the partcode is validating for invalid details

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Rack Stock transfer   under Material Management
    Then User enters partcode "<partcode>" in Stock Transfer - Rack Number
    And Verify Partcode by validating invalid details
    Examples:
    |partcode|
    |*&^%$$$$|
    |________|

  @StockTransferFromOneRacktoAnother_TC_Material_management_012 @Validation_Issues
  Scenario Outline: TC_Material_management_012 Verify if the Transfer_Rack_Number and Transfer_Qty with invalid details
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Rack Stock transfer   under Material Management
    And User selects company from dropdown
    And User enters partcode in Damaged stock page
    And User clicks on searchByPart button in Rack stock transfer page
    And User clicks on transfer button
    Then User enters Transfer_Rack_Number "<Transfer_Rack_Number>" and Transfer_Qty "<Transfer_Qty>" in Transfer to Material Details
    And Verify Transfer_Rack_Number and Transfer_Qty by validating invalid details
    Examples:
    |Transfer_Rack_Number|Transfer_Qty|
    |*&%&^%^^$^$^$%$^%^&%|*&%^%^&%^%^ |







#
#  @StockTransferFromOneRacktoAnotherWithoutEnteringMandatoryFields @TC_Material_management_021
#  Scenario: TC_Material_management_021 Verify if the user is able to save rack transfer with out entering mandatory fields in Transfer to material details popup.
#
#    Given Log In to DMS
#    When User clicks submit button
#    Then User clicks on hamburger icon in Homepage
#    And User clicks on Rack Stock transfer   under Material Management
#    And User selects company from dropdown
#    And User enters partcode in Damaged stock page
#    And User clicks on searchByPart button in Rack stock transfer page
#    And User clicks on transfer button
#    And user clicks on save button
#    Then User should see the  mandatory fields error messages


  @StockTransferFromOneRacktoAnother @TC_Material_management_012  @Smoke  @Sanity
  Scenario: TC_Material_management_012 Verify if the user is able to transfer stock from one rack to another rack using Rack stock transfer

    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Rack Stock transfer   under Material Management
    And User selects company from dropdown
    And User enters partcode in Damaged stock page
    And User clicks on searchByPart button in Rack stock transfer page
    And User clicks on transfer button
    And User enters RackNumber in the pop up
    And User enters transfer quantity
    And user clicks on save button
    Then User should see the stock transfer successfull message

