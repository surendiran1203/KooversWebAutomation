package scenarios.stepDefinitions.Materialmanagement;

import api.applicationApi.DeliveryChallanAPI;
import api.applicationApi.InvoiceApi;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.IntraBranchStockEntryPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;

import java.awt.*;
import java.io.IOException;
import java.util.Map;

public class IntraBranchStockEntryPageStepDef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;

    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;
    public IntraBranchStockEntryPage intraBranchStockEntryPage;
    private String totalPrice;

    public IntraBranchStockEntryPageStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;
        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;
        this.intraBranchStockEntryPage = testContext.intraBranchStockEntryPage;
    }

    @And("User clicks on Intra branch stock entry  under Material Management")
    public void userClicksOnIntraBranchStockEntryUnderMaterialManagement() {
        intraBranchStockEntryPage.clickIntraBranchStockEntry();
    }

    @And("User selects company from dropdown")
    public void userSelectsCompanyFromDropdown() {
        intraBranchStockEntryPage.selectCompanyBranchFromDropdown(1);
    }

    @And("User enters invoiceNo in Intra branch stock entry page")
    public void userEntersInvoiveNoInIntraBranchStockEntryPage() throws IOException {
        Map<String, String> orderNo = new InvoiceApi().noCreditLock();
        String orderId = orderNo.get("orderId");
        String orderNumber = orderNo.get("orderNo");
        Assert.assertNotNull(orderId);
        scenario.log("the orderId is " + orderId + " and orderNo is " + orderNumber);

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, orderNumber);

        ConfigLoader cd = new ConfigLoader();

        totalPrice = invoiceData.get("totalPrice");
        intraBranchStockEntryPage.enterInvoiceNumber(invoiceData.get("invoiceNumber"));
         cd.setProperty("IntraBranchStockEntryPage.usedVendorInvoiceNumber",invoiceData.get("invoiceNumber"));



    }

    @And("User enters vendor name")
    public void userEntersVendorName() throws InterruptedException, AWTException {
        intraBranchStockEntryPage.enterVendor(new ConfigLoader().getProperty("vendorName"));
    }

    @And("User enters received quantity")
    public void userEnterReceivedQuantityAs() throws InterruptedException {
        intraBranchStockEntryPage.enterReceivedQuantity("1");
    }

    @And("User enters Rack number in Intra branch stock entry")
    public void userEntersRackNumberInIntraBrancStockEntry() throws InterruptedException, AWTException {
        intraBranchStockEntryPage.enterRackNum(new ConfigLoader().getProperty("intraBranchstockentrypage.racknumber"));
    }

    @And("user clicks on save")
    public void userClickOnSave() {
        intraBranchStockEntryPage.clickSaveButton();
    }

    @And("User enters purchase discount in Intra branch stock entry")
    public void userEnterPurchaseDiscountInIntraBranchStockEntry() {
        intraBranchStockEntryPage.enterPdNumber("10");
    }

    @And("User clicks on search button in Intra branch stock entry page")
    public void  userClickOnSearchButtonInIntraBranchStockEntryPage() throws InterruptedException {

        intraBranchStockEntryPage.clickSearchButton();

    }

    @Then("User should see the stock entry details saved success message")
    public void userShouldSeeThe() throws InterruptedException, IOException {
        ConfigLoader cd = new ConfigLoader();
        if (intraBranchStockEntryPage.getInvoiceNumberValue().contains("IF")) {
            cd.setProperty("intrabranchstockentry.usedInvoiceNumber",
                    intraBranchStockEntryPage.getInvoiceNumberValue());
        } else {
            cd.setProperty("intrabranchstockentry.usedInvoiceDeliverychallanNumber",
                    intraBranchStockEntryPage.getInvoiceNumberValue());
        }
        Assert.assertTrue(intraBranchStockEntryPage
                .verifyAlertMessage(new ConfigLoader().getProperty("intrabranchstockentry.updatesuccessmessage")));
    }

    @And("User enters rack number from dropdown")
    public void userEntersRackNumberFromDropdown() throws InterruptedException, AWTException {
        intraBranchStockEntryPage.enterRackNum("R");
    }

    @Then("User should see the please select billed companybranch")
    public void userShouldSeeThePleaseSelectBilledCompanybranch() throws InterruptedException {

        Assert.assertTrue(intraBranchStockEntryPage
                .verifyAlertMessage(new ConfigLoader().getProperty("intrabranchstockentry.withoutCompanyBranch")));
    }

    @Then("User should see the Please select the warehouse")
    public void userShouldSeeThePleaseSelectTheWarehouse() {
        Assert.assertTrue(intraBranchStockEntryPage.iserrorMessageDisplayed());
    }

    @Then("User should see the Please update the Vendor Name")
    public void userShouldSeeThePleaseUpdateTheVendorName() {
        Assert.assertTrue(intraBranchStockEntryPage.iserrorMessageDisplayed());
    }

    @Then("User should see the Please update produced by")
    public void userShouldSeeThePleaseUpdateProducedBy() {
        Assert.assertTrue(intraBranchStockEntryPage.iserrorMessageDisplayed());
    }

    @Then("User should see the Please enter the invoice number")
    public void userShouldSeeThePleaseEnterTheInvoiceNumber() {
        Assert.assertTrue(intraBranchStockEntryPage.iserrorMessageDisplayed());
    }

    @And("User enters already used invoiceNo in Intra branch stock entry page")
    public void userEntersAlreadyUsedInvoiceNoInIntraBranchStockEntryPage() throws IOException {
        intraBranchStockEntryPage.enterAlreadyUsedInvoiceNumber(
                new ConfigLoader().getProperty("intrabranchstockentry.usedInvoiceNumber"));
    }

    @Then("Verify the totalPrice is same as in Invoice creation")
    public void verifyTheTotalPriceIsSameAsInInvoiceCreation() {

        Assert.assertEquals(intraBranchStockEntryPage.getTotalprice(), totalPrice);
    }

    @And("User enters DeliveryChallanNo in Intra branch stock entry & DC  page")
    public void userEntersDeliveryChallanNoInIntraBranchStockEntryDCPage() {
        Map<String, String> dcnumber = new DeliveryChallanAPI().deliveryChallan();

        totalPrice = dcnumber.get("totalprice");

        intraBranchStockEntryDCPage.enterInvoiceNumber(dcnumber.get("invoicenum"));

    }

    @Then("User should see the Please select billing branch and Respective invoicenum alert  message")
    public void userShouldSeeThePleaseSelectBillingBranchAndRespectiveInvoicenumAlertMessage() {
        Assert.assertTrue(intraBranchStockEntryPage
                .verifyAlertMessage(new ConfigLoader().getProperty("intabranchstockentry.companyerrormessage")));
    }

    @And("User selects differentcompany from dropdown otherthan the invoice created company branch")
    public void userSelectsDifferentcompanyFromDropdownOtherthanTheInvoiceCreatedCompanyBranch() {
        intraBranchStockEntryPage.selectCompanyBranchFromDropdown(3);
    }

    @Then("User should see the There is no invoice for the below number  alert  message")
    public void userShouldSeeTheThereIsNoInvoiceForTheBelowNumberAlertMessage() {
        Assert.assertTrue(intraBranchStockEntryPage
                .verifyAlertMessage(new ConfigLoader().getProperty("intrabranchstockentry.noinvoiceforbelownumber")));

    }

    @And("User enters Already used DeliveryChallanNo in Intra branch stock entry & DC  page")
    public void userEntersAlreadyUsedDeliveryChallanNoInIntraBranchStockEntryDCPage() throws IOException {
        intraBranchStockEntryPage.enterInvoiceNumber(
                new ConfigLoader().getProperty("intrabranchstockentry.usedInvoiceDeliverychallanNumber"));
    }

    @Then("User should see error message Please select Billed Branch and Respective Invoice Num")
    public void userShouldSeeErrorMessagePleaseSelectBilledBranchAndRespectiveInvoiceNum() {
        Assert.assertTrue(intraBranchStockEntryPage.verifyAlertMessage(new ConfigLoader()
                .getProperty("intrabranchstockentry.PleaseSelectbillingBranchandRespectiveInvoiceNum")));

    }
    @Then("User enters Invoice_Number {string}, Vendor {string} and  racknum{string}")
    public void userEntersInvoice_NumberVendorAndRacknum(String Invoice_Number, String Vendor, String Rack_Number) {
        intraBranchStockEntryPage.invdt(Invoice_Number,Vendor,Rack_Number);
    }

    @And("Verify Invoice_Number,Vendor and Rack_Number")
    public void verifyInvoice_NumberVendorAndRack_Number() {
        String acvalue1 = intraBranchStockEntryPage.getinvnumber();
        System.out.println("the accepted value of input field" + acvalue1);
        Assert.assertTrue(acvalue1 == null || acvalue1.isEmpty(), "Expected field not allowing invalid data");
        String acvalue2 = intraBranchStockEntryPage.getvend();
        Assert.assertTrue(acvalue2 == null || acvalue2.isEmpty(), "Expected field not allowing invalid data");
        String acvalue3 = intraBranchStockEntryPage.getrecnum();
        Assert.assertTrue(acvalue3 == null || acvalue3.isEmpty(), "Expected field not allowing invalid data");
    }


}