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
import pages.PurchaseOrder.VendorStockUploadPage;
import utilities.ConfigLoader;

import java.awt.*;

public class VendorStockUploadStepDef {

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
    public VendorStockUploadPage vendorStockUploadPage;

    public VendorStockUploadStepDef(TestContext testContext) {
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
        this.vendorStockUploadPage = testContext.vendorStockUploadPage;

    }

    @And("User clicks on Vendor Stock Upload  under Purchased order")
    public void userClicksOnVendorStockUploadUnderPurchasedOrder() {
        vendorStockUploadPage.clickVendorStockUpload();
    }

    @And("User clicks on Download template in Vendor Stock Upload Button")
    public void userClicksOnDownloadTemplateInVendorStockUploadButton() {
        vendorStockUploadPage.clickDownloadTemplateButton();
    }

    @And("User clicks on Upload Button in Vendor Stock Upload page")
    public void userClicksOnUploadButtonInVendorStockUploadPage() {
        vendorStockUploadPage.clickUploadButton();
    }

    @And("User should see Vendor Stock Items successfully uploaded alert")
    public void userShouldSeeVendorStockItemsSuccessfullyUploadedAlert() throws InterruptedException {
        vendorStockUploadPage.verifyAlertMessage(new ConfigLoader().getProperty("vendorStockUpload.uploadsuccess"));
    }

    @Then("User should see Vendor stock  order successfully created")
    public void userShouldSeeVendorStockOrderSuccessfullyCreated() throws InterruptedException {
        Assert.assertTrue(vendorStockUploadPage
                .verifyAlertMessage(new ConfigLoader().getProperty("vendorStockUpload.createsuccess")));
    }

    @And("User clicks on Save Button in Vendor stock Upload page")
    public void userClicksOnSaveButtonInVendorStockUploadPage() {
        vendorStockUploadPage.clickSaveButton();
    }

    @And("User enters vendor name in Vendor Stock Upload page")
    public void userEntersVendorNameInVendorStockUploadPage() throws InterruptedException, AWTException {
        vendorStockUploadPage.enterVendor(new ConfigLoader().getProperty("vendorName"));
    }

    @And("User clicks on delete button  in edit vendor stock upload  page")
    public void userClicksOnDeleteButtonInEditVendorStockUploadPage() {
        vendorStockUploadPage.clickDeleteButtonInEditPage();
    }

    @And("User clicks on material tab in vendor stock upload  page")
    public void userClicksOnMaterialTabInVendorStockUploadPage() {
        vendorStockUploadPage.clickMaterialTab();
    }

    @And("User enters invalid {string}, {string} and {string} in Vendor Stock Upload page")
    public void userEntersInvalidAndInVendorStockUploadPage(String mrp, String quantity, String pd)
    {
        vendorStockUploadPage.enterMrp(mrp);
        vendorStockUploadPage.enterQuantity(quantity);
        vendorStockUploadPage.enterPd(pd);

    }

    @And("User verify if the invalid text is accepted in {string}, {string} and {string} fields in Vendor Stock Upload page")
    public void userVerifyIfTheInvalidTextIsAcceptedInAndFieldsInVendorStockUploadPage(String mrp, String quantity, String pd) {
        Assert.assertNotEquals(vendorStockUploadPage.verifyInvalidMrp(),mrp);
        Assert.assertNotEquals(vendorStockUploadPage.verifyInvalidQuantity(),quantity);
        Assert.assertNotEquals(vendorStockUploadPage.verifyInvalidPD(),pd);
    }
}
