package scenarios.stepDefinitions.Materialmanagement;

import api.applicationApi.DeliveryChallanAPI;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;

public class IntraBranchStockEntryDCPageStepDef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;

    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;

    public IntraBranchStockEntryDCPageStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;

        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;

    }

    @And("User clicks on Intra branch stock entry DC under Material Management")
    public void userClicksOnIntraBranchStockEntryUnderMaterialManagement() {
        intraBranchStockEntryDCPage.clickIntraBranchStockEntryDC();

    }

    @And("User enters invoiceNo in Intra branch stock entry DC  page")
    public void userEntersInvoiveNoInIntrabranchstockentryDCPage() {
        intraBranchStockEntryDCPage.enterInvoiceNumber(new DeliveryChallanAPI().deliveryChallan().get("invoicenum"));
    }

    @Then("User should see the stock entry details updated success message")
    public void userShouldSeeThe() throws InterruptedException {
        Assert.assertTrue(intraBranchStockEntryDCPage
                .verifyAlertMessage(new ConfigLoader().getProperty("intrabranchstockentrydc.updatesuccessmessage")));
    }

    @And("User selects procured by from dropdown")
    public void userSelectsProcuredByFromDropdown() {
        intraBranchStockEntryDCPage.selectProcuredByFromDropdown();
    }
}
