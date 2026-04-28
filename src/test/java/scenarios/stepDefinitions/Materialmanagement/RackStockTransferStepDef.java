package scenarios.stepDefinitions.Materialmanagement;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.*;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;

import java.awt.*;

public class RackStockTransferStepDef {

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
    public RackStockTransferPage rackStockTransferPage;

    public RackStockTransferStepDef(TestContext testContext) {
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
        this.rackStockTransferPage = testContext.rackStockTransferPage;

    }

    @And("User clicks on Rack Stock transfer   under Material Management")
    public void userClicksOnRackStockTransferUnderMaterialManagement() {
        rackStockTransferPage.clickRackStockTransfer();
    }

    @And("User clicks on transfer button")
    public void userClickOnTransferButton() {
        rackStockTransferPage.clickTransferButton();
    }

    @And("User enters {string} in Rack stock transfer  stock page")
    public void userEntersInRackstocktransferStockPage() {
        rackStockTransferPage.enterPartNumber(new ConfigLoader().getProperty("partcode"));
    }

    @And("User clicks on searchByPart button in Rack stock transfer page")
    public void userClickOnSearchByPartButtonInRackstocktrasnferPage() {
        rackStockTransferPage.clickSearchByPart();
    }

    @And("User enters RackNumber in the pop up")
    public void userEnterRackNumberInThePopUp() throws InterruptedException, AWTException {
        rackStockTransferPage.enterRackNumber(new ConfigLoader().getProperty("rackstocktransferpage.racknumber"));
    }

    @And("User enters transfer quantity")
    public void userEnterTransferQuantityAs() {
        rackStockTransferPage.enterTransferQuantity("1");
    }

    @And("user clicks on save button")
    public void userClickOnSaveButton() {

        rackStockTransferPage.clickSaveButton();
    }

    @Then("User should see the stock transfer successfull message")
    public void userShouldSeeTheStockTransferSuccessfullMessage() throws InterruptedException {
        Assert.assertTrue(rackStockTransferPage
                .verifyAlertMessage(new ConfigLoader().getProperty("rackStockTransferPage.transfersuccessmessage")));
    }

    @Then("User should see the  mandatory fields error messages")
    public void userShouldSeeTheMandatoryFieldsErrorMessages() {
        Assert.assertTrue(rackStockTransferPage.iserrorMessageDisplayed());
        Assert.assertTrue(rackStockTransferPage.istransferQuantityErrorMessageDisplayed());
    }

    @Then("User enters partcode {string} in Stock Transfer - Rack Number")
    public void userEntersPartcodeInStockTransferRackNumber(String partcode) {
        rackStockTransferPage.prtcode(partcode);
    }

    @And("Verify Partcode by validating invalid details")
    public void verifyPartcodeByValidatingInvalidDetails() {
        String actlval1 = rackStockTransferPage.getprtcd();
        System.out.println("the accepted value of input field" + actlval1);
        Assert.assertTrue(actlval1 == null || actlval1.isEmpty(), "Expected field not allowing invalid data");
    }

    @Then("User enters Transfer_Rack_Number {string} and Transfer_Qty {string} in Transfer to Material Details")
    public void userEntersTransfer_Rack_NumberAndTransfer_QtyInTransferToMaterialDetails(String Transfer_Rack_Number, String Transfer_Qty) {
        rackStockTransferPage.TrasRacknumandQty(Transfer_Rack_Number, Transfer_Qty);
    }

    @And("Verify Transfer_Rack_Number and Transfer_Qty by validating invalid details")
    public void verifyTransfer_Rack_NumberAndTransfer_QtyByValidatingInvalidDetails() {
        String actevalue1 = rackStockTransferPage.gettransracknum();
        System.out.println("the accepted value of input field" + actevalue1);
        Assert.assertTrue(actevalue1 == null || actevalue1.isEmpty(), "Expected field not allowing invalid data");
        String actevalue2 = rackStockTransferPage.gettransqty();
        Assert.assertTrue(actevalue2 == null || actevalue2.isEmpty(), "Expected field not allowing invalid data");
    }
}