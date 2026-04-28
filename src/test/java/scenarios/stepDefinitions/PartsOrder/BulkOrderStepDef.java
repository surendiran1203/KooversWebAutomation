package scenarios.stepDefinitions.PartsOrder;

import api.applicationApi.CreateCustomerApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;
import java.util.List;
import java.util.Map;

public class BulkOrderStepDef {
    public ConfigLoader configLoader;
    public BulkUploadPage bulkUploadPage;
    public static String orderNumber;
    public DbExecutor dbExecutor;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    public HomePage homePage;

    public BulkOrderStepDef(TestContext testContext) {
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.configLoader = testContext.configLoader;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.scenarioContext = testContext.scenarioContext;
        this.homePage = testContext.homepage;
    }

    @Then("User lands in Bulk Order Upload Page and verifies the title of the page")
    public void userLandsInBulkOrderUploadPageAndVerifiesTheTitleOfThePage() throws InterruptedException {
        scenario.log("User lands in Bulk Order Upload Page and verifies the title of the page");
        Map<String, String> result = new CreateCustomerApi().createCustomer();
        scenarioContext.setCustomerName(result.get("customername"));
        bulkUploadPage.waitFor();
        homePage.clickRefreshCustomerList();
        bulkUploadPage.HamburgerIcons();
        bulkUploadPage.waitFor();
        bulkUploadPage.clickBulkUploadButton();
        bulkUploadPage.clickBulkUpload();
        bulkUploadPage.waitFor();
        bulkUploadPage.TitlePage(new ConfigLoader().getProperty("bulkupload.title"));
    }

    @Then("User enters the customers name and uploads the Excel file")
    public void userEntersTheCustomersNameAndUploadsTheExcelFile() throws InterruptedException {
        scenario.log("User enters the customers name and uploads the Excel file");
        //CustomerName = new ConfigLoader().getProperty("bulkupload.customername");
        System.out.println("the customer name is" + scenarioContext.getCustomerName());
        bulkUploadPage.enterNameTextbox(scenarioContext.getCustomerName());
        bulkUploadPage.waitFor();
        bulkUploadPage.clickUploadButton();
    }

    @Then("User clicks on save button and verify the success message")
    public void userClicksOnSaveButtonAndVerifyTheSuccessMessage() {
        scenario.log("User clicks on save button and verify the success message");
        bulkUploadPage.clickSaveButton();
        bulkUploadPage.waitFor();
        boolean textmsg = bulkUploadPage
                .verifyAlertMessage(new ConfigLoader().getProperty("bulkupload.successmessage"));
        Assert.assertTrue(textmsg);
        System.out.println("verifies alert message");
        Map<String, String> salesOrderResult = dbExecutor.getsalesOrderDetails(scenarioContext.getCustomerName());
        System.out.println("verifies alert message salesOrderResult");
        Assert.assertNotNull(salesOrderResult.get("CUSTOMER_NAME"));
        Assert.assertNotNull(salesOrderResult.get("ORDER_NUM"));
        orderNumber = salesOrderResult.get("ORDER_NUM");
        System.out.println(salesOrderResult.get("ORDER_NUM"));
    }

    @Then("User verifies the part code and part name in a page")
    public void userVerifiesThePartCodeAndPartNameInAPage() {
        scenario.log("User verifies the part code and part name");
        Assert.assertTrue(bulkUploadPage.verifyData());
        bulkUploadPage.waitFor();
    }

    @Then("User lands in Estimate Search order page and verifies the order in page")
    public void userLandsInEstimateSearchOrderPageAndVerifiesTheOrderInPage() {
        scenario.log("User lands in Estimate Search order page and verifies the order");
        bulkUploadPage.goTo(configLoader.getProperty("Estimate_enquiry_url"));
        bulkUploadPage.clickSearchButton();
        bulkUploadPage.waitFor();
        List<String> border = bulkUploadPage.getOrderNumber(BulkOrderStepDef.orderNumber);
        boolean res = false;
        for (String data : border) {
            if (data.equals(BulkOrderStepDef.orderNumber) || data.isEmpty()) {
                res = true;
            } else {
                res = false;
                break;
            }
        }
        System.out.println("the order number is" + border);
        System.out.println("the bulk order number is" + BulkOrderStepDef.orderNumber);
        Assert.assertTrue(res);
    }
}
