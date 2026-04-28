@Priyanka @test @PartsOrderp
Feature: Bulk Data Upload
@TC_Bulk_upload_Create_estimate_order_042   @Create_EstimateOrder_Using_BulkDataUpload  @Smoke  @Sanity
  Scenario:TC_Bulk_upload_Create_estimate_order_042 Verify if the user is able to create estimate order using Bulk Data Upload under parts order
    Given Log In to DMS
    When User clicks submit button
    Then User lands in Bulk Order Upload Page and verifies the title of the page
    Then User enters the customers name and uploads the Excel file
    Then User verifies the part code and part name in a page
    Then User clicks on save button and verify the success message
    Then User lands in Estimate Search order page and verifies the order in page

