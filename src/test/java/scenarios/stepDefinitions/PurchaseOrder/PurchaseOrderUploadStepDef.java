package scenarios.stepDefinitions.PurchaseOrder;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.DamagedStockPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import pages.PurchaseOrder.PolistManagerPage;
import pages.PurchaseOrder.PurchaseOrderUploadPage;
import utilities.ConfigLoader;

public class PurchaseOrderUploadStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;

    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;
    public DamagedStockPage damagedStockPage;
    public PolistManagerPage polistManagerPage;
    public PurchaseOrderUploadPage purchaseOrderUploadPage;

    public PurchaseOrderUploadStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;

        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;
        this.damagedStockPage = testContext.damagedStockPage;
        this.polistManagerPage = testContext.polistManagerPage;
        this.purchaseOrderUploadPage = testContext.purchaseOrderUploadPage;

    }

    @And("User clicks on PurchaseOrderUpload  under Purchased order")
    public void userClicksOnPurchaseOrderUploadUnderPurchasedOrder() {
        purchaseOrderUploadPage.clickPurchaseOrderUpload();
    }

    @And("User clicks on Download template in Purchased Order Upload Button")
    public void userClicksOnDownloadTemplateInPurchasedOrderUploadButton() {
        purchaseOrderUploadPage.clickDownloadTemplateButton();
    }

    @And("User clicks on Upload Button in Purchased Order Upload page")
    public void userClicksOnUploadButtonInPurchasedOrderUploadPage() {
        purchaseOrderUploadPage.clickUploadButton();
    }

    @And("User clicks on Save Button in Purchased Order Upload page")
    public void userClicksOnSaveButtonInPurchasedOrderUploadPage() {
        purchaseOrderUploadPage.clickSaveButton();
    }

    @Then("User should see Purchase order Items successfully uploaded alert")
    public void userShouldSeePurchaseOrderItemsSuccessfullyUploadedAlert() throws InterruptedException {
        Assert.assertTrue(purchaseOrderUploadPage
                .verifyAlertMessage(new ConfigLoader().getProperty("purchaseOrder.uploadsuccess")));
    }

    @Then("User should see Purchase order successfully created")
    public void userShouldSeePurchaseOrderSuccessfullyCreated() throws InterruptedException {
        Assert.assertTrue(purchaseOrderUploadPage
                .verifyAlertMessage(new ConfigLoader().getProperty("purchaseOrderUpload.createsuccess")));
    }

    @Then("User should see the purchase order  successfully deleted")
    public void userShouldSeeThePurchaseOrderSuccessfullyDeleted() throws InterruptedException {
        Assert.assertTrue(purchaseOrderUploadPage
                .verifyAlertMessage(new ConfigLoader().getProperty("purchaseOrderUpload.deletesuccess")));
    }

    @And("User enter invalid {string} and {string} in Purchased Order Upload page")
    public void userEnterInvalidAndInPurchasedOrderUploadPage(String mrp, String quantity)
    {
        purchaseOrderUploadPage.enterMrp(mrp);
        purchaseOrderUploadPage.enterQuantity(quantity);

    }

    @And("Verify if the invalid text is accepted in {string} and {string} fields in Purchased Order Upload page")
    public void verifyIfTheInvalidTextIsAcceptedInAndFieldsInPurchasedOrderUploadPage(String mrp, String quantity) {
        Assert.assertNotEquals(purchaseOrderUploadPage.verifyInvalidMrp(),mrp);
        Assert.assertNotEquals(purchaseOrderUploadPage.verifyInvalidQuantity(),quantity);
    }

    @And("User clicks on material tab in Purchased Order Upload page")
    public void userClicksOnMaterialTabInPurchasedOrderUploadPage()
    {
        purchaseOrderUploadPage.clickMaterialTab();
    }
}
