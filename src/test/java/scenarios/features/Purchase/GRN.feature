#@test
#@purchase
#@TC_PurchaseGRN
#Feature: Create Debit Note functionality
#
#
#  @TC_PurchaseGRN_025   @ExistingVendorDetailsUsingCompanyBranch
#    #TC_PurchaseGRN_025
#  Scenario: TC_PurchaseGRN_025 Verify whether the User is able to find the existing Vendor Details in GRN Inquiry
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    Then User click GRN Inquiry under purchase
#    Then User enter from date and to date and company branch and clicks search button
#    Then User verifies the existing Vendor Details
#
#
#  @TC_PurchaseGRN_026   @ExistingVendorDetailsUsingVendorDetails
#    #TC_PurchaseGRN_026
#  Scenario: TC_PurchaseGRN_026 Verify whether the User is able to find the existing Vendor Details with GRN number in GRN Inquiry
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    And User click GRN Inquiry under purchase
#    And  User enter from date and to date and company branch and GRN number and clicks search button
#    Then User Should see the invoice text
#
#
#  @TC_PurchaseGRN_027  @ExistingVendorDetailsUsingVendorName
#    #TC_PurchaseGRN_027
#  Scenario: TC_PurchaseGRN_027 Verify whether the User is able to find the existing Vendor Details with Vendor Name in GRN Inquiry
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    Then User click GRN Inquiry under purchase
#    Then User enter from date and to date and company branch and Vendor name and clicks search button
#    Then User verifies the existing Vendor Details
#
#
#  @TC_PurchaseGRN_028  @ExistingVendorDetailsUsingSearchTextField
#    #TC_PurchaseGRN_028
#  Scenario: TC_PurchaseGRN_028 Verify whether the User is able to find the existing Vendor Details in GRN Inquiry using search text field
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    Then User click GRN Inquiry under purchase
#    Then User enter from date and to date and company branch and clicks search button
#    Then user enter data in search text field
#    Then User verifies the existing Vendor Details
#
#
#  @TC_PurchaseGRN_029    @SaveVendorDetails @Smoke  @Sanity
#    #TC_PurchaseGRN_029
#  Scenario: TC_PurchaseGRN_029  Verify whether the User is able to save the Vendor Details in GRN Inquiry
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    Then User click GRN Inquiry under purchase
#    Then User enter from date and to date and company branch and clicks search button
#    Then user clicks on save button
#    Then user verify the alert message
#
#
#  @TC_PurchaseGRN_031   @PrintTheVendorList
#    #TC_PurchaseGRN_031
#  Scenario: TC_PurchaseGRN_031 Verify whether the User is able to print the Vendor list  in GRN Inquiry
#    Given Log In to DMS
#    When User clicks submit button
#    When User clicks on the Purchase option
#    Then User click GRN Inquiry under purchase
#    Then User enter from date and to date and company branch and clicks search button
#    Then user click on print icon
#    Then user should verify the print
#

