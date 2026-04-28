@test @PurchaseOrder @Teja @PurchaseOrderUpload

Feature: Purchase order upload

  @TC_PurchaseOrder_0018  @createPurchaseOrderUsingPurchaseOrderUploadWithInvalidQuantityandMrp  @Regression
  Scenario Outline: TC_PurchaseOrder_0012 Verify if the user is able to  create purchase order with invalid quantity and mrp in purchase order upload under purchase order .
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on PurchaseOrderUpload  under Purchased order
    And User enters vendor name
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User clicks on Download template in Purchased Order Upload Button
    And User clicks on Upload Button in Purchased Order Upload page
    And User should see Purchase order Items successfully uploaded alert
    And User clicks on material tab in Purchased Order Upload page
    And User enter invalid "<mrp>" and "<quantity>" in Purchased Order Upload page
    And Verify if the invalid text is accepted in "<mrp>" and "<quantity>" fields in Purchased Order Upload page
    And User clicks on Save Button in Purchased Order Upload page
    Then User should see Purchase order successfully created

    Examples:
      | mrp      | quantity  |
      | 1.23456  | 10.233444 |
      | #$%^$%^& | @#$%#$%^  |
      | qwerty   | xyzqwerty |
      | --111   | -111 |

  @TC_PurchaseOrder_0012  @createPurchaseOrderUsingPurchaseOrderUpload  @Sanity
  Scenario: TC_PurchaseOrder_0012 Verify if the user is able to  create purchase order using purchase order upload under purchase order .
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on PurchaseOrderUpload  under Purchased order
    And User enters vendor name
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User clicks on Download template in Purchased Order Upload Button
    And User clicks on Upload Button in Purchased Order Upload page
    And User should see Purchase order Items successfully uploaded alert
    And User clicks on Save Button in Purchased Order Upload page
    Then User should see Purchase order successfully created


  @TC_PurchaseOrder_0014  @deleteUploadedPartDetailsUsingPurchaseOrderUpload  @Sanity
  Scenario: TC_PurchaseOrder_0014 Verify if the user is able delete uploaded part details using Purchase order upload under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on PurchaseOrderUpload  under Purchased order
    And User enters vendor name
    And User selects Billing branch from dropdown in Addpurchaseorder page
    And User selects shipped to  branch from dropdown in Addpurchaseorder page
    And User clicks on Download template in Purchased Order Upload Button
    And User clicks on Upload Button in Purchased Order Upload page
    And User should see Purchase order Items successfully uploaded alert
    And User clicks on material tab
    And  User clicks on delete button  in edit purchaseOrder  page
    Then User should see the purchase order  successfully deleted



