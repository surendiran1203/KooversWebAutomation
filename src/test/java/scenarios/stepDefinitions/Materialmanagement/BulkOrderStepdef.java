package scenarios.stepDefinitions.Materialmanagement;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Materialmanagement.BulkOrderPage;
import utilities.ConfigLoader;

import java.util.Map;

public class BulkOrderStepdef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public BulkOrderPage bulkOrderPage;
    public static String orderNumber;
    public DbExecutor dbExecutor;
    public static String customerName = null;

    public BulkOrderStepdef(TestContext testContext) {
        this.dbExecutor = testContext.dbExecutor;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.bulkOrderPage = testContext.bulkOrderPage;
    }

    @When("User lands in Bulk Order Upload Page and verifies the title {string}")
    public void userLandsInBulkOrderUploadPageAndVerifiesTheTitle(String title) {
        bulkOrderPage.parts_orderTab();
        bulkOrderPage.waitFor();
        bulkOrderPage.parts_order_option();
        bulkOrderPage.waitFor();
        bulkOrderPage.verifyTitle(title);
        bulkOrderPage.waitFor();
    }

    @Then("User enters the customers name {string} and uploads the Excel file")
    public void userEntersTheCustomersNameAndUploadsTheExcelFile(String name) {
        customerName = name;

        bulkOrderPage.clickUploadButton();

    }

    @Then("User verifies the part code and part name")
    public void userVerifiesThePartCodeAndPartName() {
        Assert.assertTrue(bulkOrderPage.verifyData());

    }

    @Then("User clicks on save button and verify the success message {string}")
    public void userClicksOnSaveButtonAndVerifyTheSuccessMessage(String message) throws InterruptedException {
        bulkOrderPage.clickSaveButton();
        bulkOrderPage.verifyAlertMessage(message);

        Map<String, String> salesorderresult = dbExecutor.getsalesOrderDetails(customerName);

        Assert.assertNotNull(salesorderresult.get("CUSTOMER_NAME"));
        Assert.assertNotNull(salesorderresult.get("ORDER_NUM"));
        orderNumber = salesorderresult.get("ORDER_NUM");

    }

    @Then("User lands in Estimate Search order page and verifies the order")
    public void userLandsInEstimateSearchOrderPageAndVerifiesTheOrder() {
        bulkOrderPage.goTo(configLoader.getProperty("Estimate_enquiry_url"));
        bulkOrderPage.clickSearchButton();
        bulkOrderPage.waitFor();
        Assert.assertEquals(bulkOrderPage.getOrderNumber(), BulkOrderStepdef.orderNumber);

    }
}