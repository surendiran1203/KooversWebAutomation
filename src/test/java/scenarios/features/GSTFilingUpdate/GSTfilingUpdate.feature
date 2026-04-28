@test @GSTFilingUpdate @Jagadish
Feature: Gst filing update
   @TC_GSTFilling_027
  Scenario: Verify whether the user able edit Stock entry after locking the grn before grn enquiry.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will create the stock order
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will verify that edit button is displaying

  @TC_GSTFilling_028
  Scenario: Verify whether the user able edit Stock entry after unlocking the grn before grn enquiry.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will create the stock order
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will verify that edit button is displaying
    Then User clicks on hamburger icon in Homepage
    Then User will click on GST filing update and update GST filing status module
    Then User will go gst unlock page
    Then User will Select branch and type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will verify that edit button for the unlock

  @TC_GSTFilling_029
  Scenario: Verify whether the user able edit Stock entry after the immediate grn enquiry.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will grn enquiry
    And User clicks on Stock entry under Material Management
    Then User will search grnNumber and will click on search button
    Then User will verify that edit button is displaying

  @TC_GSTFilling_013 @TC_GSTFilling_021
  Scenario: Verify whether the user able edit Stock entry after lock and unlock using particular grn number.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will create the stock order
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and type
    Then User enter grn number
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will search grnNumber and will click on search button
    Then User will verify that edit button is displaying
    Then User clicks on hamburger icon in Homepage
    Then User will click on GST filing update and update GST filing status module
    Then User will go gst unlock page
    Then User will Select branch and type
    Then User enter grn number
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will search grnNumber and will click on search button
    Then User will verify that edit button for the unlock

  @TC_GSTFilling_012 @TC_GSTFilling_20
  Scenario: Verify whether the user able edit Stock entry after lock and unlock using particular vendor invoice number.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will create the stock order
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and type
    Then User enter vendor invoice number
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will search vendor invoice number and will click on search button
    Then User will verify that edit button is displaying
    Then User clicks on hamburger icon in Homepage
    Then User will click on GST filing update and update GST filing status module
    Then User will go gst unlock page
    Then User will Select branch and type
    Then User enter vendor invoice number
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    And User clicks on Stock entry under Material Management
    Then User will search vendor invoice number and will click on search button
    Then User will verify that edit button for the unlock


@TC_GSTFilling_002 @TC_GSTFilling_003 @TestNewIn
  Scenario: Verify whether the User is able to edit and delete purchase invoice after gst filing lock.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will grn enquiry
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and purchase type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will select company branch and click search button
    Then User will verify the edit and delete Button when gst filing is locked

@TC_GSTFilling_022 @TestNewIn
  Scenario: Verify whether the User is able to edit and delete purchase invoice after gst filing unlock.
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will grn enquiry
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and purchase type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will select company branch and click search button
    Then User will verify the edit and delete Button when gst filing is locked
    Then User will go gst unlock page
    Then User will Select branch and purchase type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will select company branch and click search button
    Then User will verify the edit and delete Button when gst filing is unlocked

  @TC_GSTFilling_030 @TC_GSTFilling_031 @tests1223
  Scenario: Verify whether the User is able to edit and cancel the debit note after locking and unlocking purchase
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will grn enquiry
    Then User click on Purchase option
    Then user click on Invoice List
    Then User will search vendor invoice and click on view button
    Then User will click on update and will return it
    Then User will do vendor Approval
    Then User will create debit note
#    Then Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and purchase type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then User click on Purchase option
    Then User will click on Debit Note Enquiry
    Then User will vendor invoice number and verify the edit button
    Then User will click on view and verifies the cancel button
    Then User will go gst unlock page
    Then User will Select branch and purchase type
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then User click on Purchase option
    Then User will click on Debit Note Enquiry
    Then User will vendor invoice number and verify the edit button after unlocking
    Then User will click on view and verifies the cancel button after unlocking

  @TC_GSTFilling_004 @TC_GSTFilling_005
  Scenario: Verify whether user able edit and cancel the sales invoice after locking and unlocking the gst filing
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will create sale invoice
    Then User will click on GST filing update and update GST filing status module
    Then User will Select branch and type as sales
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then Log out from DMS account
    Then User opens new window
    Then Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    Then User click on Invoice option
    Then User will click on consolidate invoice
    Then User will enter invoice number and click on search
    Then User will verify the edit button in Invoice Inquiry page
    Then User will click on view button and verify the cancel button
    Then User clicks on hamburger icon in Homepage
    Then Log out from DMS account
    Then User opens new window
    Given Log In to DMS account
    Then User clicks on hamburger icon in Homepage
    Then User will click on GST filing update and update GST filing status module
    Then User will go gst unlock page
    Then User will Select branch and type as sales
    Then User will click on update filing status button
    Then User clicks on hamburger icon in Homepage
    Then Log out from DMS account
    Then User opens new window
    Then Log In to DMS
    When User clicks submit button
    Then User clicks on hamburger icon in Homepage
    Then User click on Invoice option
    Then User will click on consolidate invoice
    Then User will enter invoice number and click on search
    Then User will verify the edit button in Invoice Inquiry page after unlocking
    Then User will click on view button and verify the cancel button after unlocking

  @TC_GSTFilling_006 @TC_GSTFilling_007 @tests1223
Scenario: Verify whether user is able to cancel the invoice in enter dispatch details module after locking and unlocking sales in gst filing

  Given Log In to DMS account
  Then User clicks on hamburger icon in Homepage
  Then User will create sale invoice
  Then User will click on GST filing update and update GST filing status module
  Then User will Select branch and type as sales
  Then User will click on update filing status button
  Then User clicks on hamburger icon in Homepage
  Then Log out from DMS account
  Then User opens new window
  Then Log In to DMS
  When User clicks submit button
  Then User clicks on hamburger icon in Homepage
  Then User clicks on Material Dispatch option
  Then User will click on enter dispatch details
  Then User will enter invoice number and click on search
  Then User will click on view button and verify the cancel button
  Then User clicks on hamburger icon in Homepage
  Then Log out from DMS account
  Then User opens new window
  Given Log In to DMS account
  Then User clicks on hamburger icon in Homepage
  Then User will click on GST filing update and update GST filing status module
  Then User will go gst unlock page
  Then User will Select branch and type as sales
  Then User will click on update filing status button
  Then User clicks on hamburger icon in Homepage
  Then Log out from DMS account
  Then User opens new window
  Then Log In to DMS
  When User clicks submit button
  Then User clicks on hamburger icon in Homepage
  Then User clicks on Material Dispatch option
  Then User will click on enter dispatch details
  Then User will enter invoice number and click on search
  Then User will click on view button and verify the cancel button after unlocking

@TC_GSTFilling_008 @TC_GSTFilling_009 @TC_GSTFilling_010 @TC_GSTFilling_011
Scenario: Verify whether user is able to edit and cancel the credit note after locking and unlocking the sale in gst filing
  Given Log In to DMS account
  Then User clicks on hamburger icon in Homepage
  Then User will create sale invoice
  Then User will create the credit note
#  Then User will click on GST filing update and update GST filing status module
#  Then User will Select branch and type as sales
#  Then User will click on update filing status button
#  Then User clicks on hamburger icon in Homepage
#  Then User clicks on Material Dispatch option
#  Then User will click on  consolidate credit note
#  Then User will enter invoice number in search field
#  Then User will verify the edit button in Credit Note Inquiry page
#  Then User will click on view button and verify the cancel button in credit note page
#  Then User clicks on hamburger icon in Homepage
#  Then User will click on GST filing update and update GST filing status module
#  Then User will go gst unlock page
#  Then User will Select branch and type as sales
#  Then User will click on update filing status button
#  Then User clicks on hamburger icon in Homepage
#  Then User clicks on Material Dispatch option
#  Then User will click on  consolidate credit note
#  Then User will enter invoice number in search field
#  Then User will verify the edit button in Credit Note Inquiry page after unlocking
#  Then User will click on view button and verify the cancel button after unlocking in credit note page