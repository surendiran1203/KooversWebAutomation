@test @Materialmanagement @Teja

Feature: DamagedStock
  @TC_Material_management_updateDamageStockDetails_001 @Validation_Issues
  Scenario Outline: TC_Material_management_011 Verify if Damage_Qty and Comments is accepting for invalid details
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Damaged stock   under Material Management
    And User selects company from dropdown in Damaged stock page
    And User enters partcode in Damaged stock page
    And User clicks on searchByPart button in Damaged stock page
    Then User enters Damage_Qty "<Damange_Qty>" and Comments "<Comments>"
    And Verify Damage_Qty and Comments by entering invalid details
    Examples:
    |Damange_Qty|Comments|
    |^&^&&%&^&^^|*&^$^%&*|
    |-----------|________|

  @TC_Material_management_011 @updateDamageStockDetails
    Scenario: TC_Material_management_011 Verify if the user is able to update Damage stock details using Damaged stock.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Damaged stock   under Material Management
    And User selects company from dropdown in Damaged stock page
    And User enters partcode in Damaged stock page
    And User clicks on searchByPart button in Damaged stock page
    And User enter damaged quantity
    And User enter comments
    And user clicks on update button
    Then User should see the update success message

