@test @PurchaseOrder @Teja @Vendorstockupload

Feature: Vendor stock upload


  @TC_PurchaseOrder_00130  @uploadVendorStockUsingVendorStockUploadWithInvalidMRPandPDandQuantity @Regression
  Scenario Outline: TC_PurchaseOrder_0013 Verify if the user is able delete uploaded part details using vendor stock upload under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Vendor Stock Upload  under Purchased order
    And User enters vendor name in Vendor Stock Upload page
    And User clicks on Download template in Vendor Stock Upload Button
    And User clicks on Upload Button in Vendor Stock Upload page
    And User should see Vendor Stock Items successfully uploaded alert
    And User clicks on material tab in vendor stock upload  page
    And User enters invalid "<mrp>", "<purchaseDiscount>" and "<quantity>" in Vendor Stock Upload page
    And User verify if the invalid text is accepted in "<mrp>", "<purchaseDiscount>" and "<quantity>" fields in Vendor Stock Upload page
    And User clicks on Save Button in Vendor stock Upload page

    Examples:
      | mrp | purchaseDiscount | quantity |
        | 123456.23456777 | 99.99999 | 10.233444 |
       | 12345678900 | 12345678900 | 12345678900 |
        | #$%^$%^& | @#$%#$%^ | @#$%#$%^ |
        | qwerty | xyzqwerty | xyzqwerty |
        | --111 | -111 | -111 |


  @TC_PurchaseOrder_0013  @uploadVendorStockUsingVendorStockUpload @Sanity
  Scenario: TC_PurchaseOrder_0013 Verify if the user is able delete uploaded part details using vendor stock upload under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Vendor Stock Upload  under Purchased order
    And User enters vendor name in Vendor Stock Upload page
    And User clicks on Download template in Vendor Stock Upload Button
    And User clicks on Upload Button in Vendor Stock Upload page
    And User should see Vendor Stock Items successfully uploaded alert
    And User clicks on Save Button in Vendor stock Upload page
    Then User should see Vendor stock  order successfully created


  @TC_PurchaseOrder_0015  @deleteUploadedPartDetailsUsingVendorOrderUpload @Sanity
  Scenario: TC_PurchaseOrder_0015 Verify if the user is able delete uploaded part details using vendor stock upload under purchase order.
    Given Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Vendor Stock Upload  under Purchased order
    And User enters vendor name in Vendor Stock Upload page
    And User clicks on Download template in Vendor Stock Upload Button
    And User clicks on Upload Button in Vendor Stock Upload page
    And User should see Vendor Stock Items successfully uploaded alert
    And User clicks on material tab in vendor stock upload  page
    And  User clicks on delete button  in edit vendor stock upload  page
    Then User should see the purchase order  successfully deleted

