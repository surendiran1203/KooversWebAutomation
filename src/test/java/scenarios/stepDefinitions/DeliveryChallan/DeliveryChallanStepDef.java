package scenarios.stepDefinitions.DeliveryChallan;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.DeliveryChallan.DeliveryChallanPage;
import pages.Login.LoginPage;
import pages.Materialmanagement.DamagedStockPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;
import utilities.CredsLoader;
import utilities.Helper;

import java.awt.*;
import java.io.IOException;

public class DeliveryChallanStepDef {
    public TestContext testContext;
    public ScenarioContext scenarioContext;
    public ConfigLoader configLoader;
    public CredsLoader credsLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public String orderId;
    public HomePage homepage;
    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;
    public DamagedStockPage damagedStockPage;
    public DeliveryChallanPage deliveryChallanPage;

    public DeliveryChallanStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.credsLoader = testContext.credsLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenarioContext = testContext.scenarioContext;
        this.scenario = testContext.scenario;
        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;
        this.damagedStockPage = testContext.damagedStockPage;
        this.deliveryChallanPage = testContext.deliveryChallanPage;

    }

    @And("User clicks on Delivery challan")
    public void userClicksOnDeliveryChallan() {
        deliveryChallanPage.createDeliveryChallan();
        new InvoiceApi().addInventory();
        new InvoiceApi().addGearOil_Inventory();
        orderId = new InvoiceApi().orderForDeliveryChallan(scenarioContext.getCgstNoCreditLockCustomer())
                .get("orderId");
        deliveryChallanPage.clickDeliveryChallan();
    }

    @And("User click on NewDc Button")
    public void userClickOnNewDcButton() throws InterruptedException {

        deliveryChallanPage.clickNewDcButton();
        Thread.sleep(10000);
    }

    @And("User enters all necessary Details")
    public void userEntersAllNecessaryDetails() throws InterruptedException {
        deliveryChallanPage.selectDetails(new ConfigLoader().getProperty("vehiclenumber"), 1, 1,
                new ConfigLoader().getProperty("deliveryChallanCompanyBranch"), orderId);
    }

    @And("User click save Button in Delivery challan page")
    public void userClickSaveButtonInDeliveryChallanPage() throws InterruptedException {
        deliveryChallanPage.saveOrder(new ConfigLoader().getProperty("approvedby"));
    }

    @Then("user should see {string}")
    public void userShouldSee(String successMessage) throws InterruptedException {

        Assert.assertTrue(deliveryChallanPage.verifyAlertMessage(successMessage));

    }

    @And("User enter customer name")
    public void userEnterCustomerName() throws IOException {
        deliveryChallanPage
                .enterNameTextbox(scenarioContext.getCgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
    }

    @And("User enter challan number")
    public void userEnterDeliveryChallanNumber() {

        deliveryChallanPage.enterChallanNumber();
    }

    @And("User click on search button in delivery challan page")
    public void userClickOnSearchButtonInDeliveryChallanPage() {
        deliveryChallanPage.clickSearchButton();
    }

    @And("User click on Edit button in delivery challan page")
    public void userClickOnEditButtonInDeliveryChallanPage() {
        deliveryChallanPage.clickEditButton();
    }

    @And("User click on view button in delivery challan page")
    public void userClickOnViewButtonInDeliveryChallanPage() {
        deliveryChallanPage.clickViewButton();
    }

    @And("User click on print regular")
    public void userClickOnPrintRegular() throws InterruptedException {
        deliveryChallanPage.printRegular();
    }

    @And("verify the url of Regular print window")
    public void verifyTheUrlOfRegularPrintWindow() {
        Assert.assertTrue(deliveryChallanPage.verifyUrlPath(
                new ConfigLoader().getProperty("DeliveryChallanRegularPrintURl"), driver.getCurrentUrl()));
    }

    @And("verify the url of picklist print window")
    public void verifyTheUrlOfPicklistPrintWindow() {

        Assert.assertTrue(deliveryChallanPage.verifyUrlPath(new ConfigLoader().getProperty("DeliveryPickListPrintUrl"),
                driver.getCurrentUrl()));
    }

    @And("User click on print picklist")
    public void userClickOnPrintPicklist() throws InterruptedException {
        deliveryChallanPage.printPickList();
    }

    @And("User edit the details")
    public void userEditTheDetails() throws InterruptedException {
        deliveryChallanPage.editChallanDetails(new ConfigLoader().getProperty("vehiclenumber"), 2,
                new Helper().generateRandomDate(50), new Helper().generateRandomDate(0));
    }

    @And("verify if the created delivery challan number exists")
    public void verifyIfTheCreatedDeliveryChallanNumberExists() {

        Assert.assertTrue(deliveryChallanPage.isDeliveryChallanNumberExists());
    }

    @And("User click save Button")
    public void userClickSaveButton() throws InterruptedException {
        deliveryChallanPage.editSave();
    }

    @And("User enter comments and click save")
    public void userEnterCommentsAndClickSave() {
        deliveryChallanPage.saveComments("cancel invoice");
    }

    @And("User click on update in delivery challan page")
    public void userClickOnUpdateInDeliveryChallanPage() throws InterruptedException {

        deliveryChallanPage.clickUpdateButton();

    }

    @And("User click on return")
    public void userClickOnReturn() throws InterruptedException, AWTException {
        deliveryChallanPage.clickReturned(1, "1", new ConfigLoader().getProperty("deliverychallan.racknumber"),
                "Not good");
    }

    @And("User click on delivered")
    public void userClickOnDelivered() {
        deliveryChallanPage.clickDelivered();
    }

    @And("verify if the existing delivery challan number exists")
    public void verifyIfTheExistingDeliveryChallanNumberExists() throws InterruptedException {
        Assert.assertTrue(deliveryChallanPage.isExistingChallanExists());
    }

    @Then("user should see Invoice created successfully alert")
    public void userShouldSeeInvocieCreatedSuccessfullyAlert() throws InterruptedException {
        deliveryChallanPage.waitFor();
        Assert.assertTrue(deliveryChallanPage
                .verifyAlertMessage(new ConfigLoader().getProperty("deliverychallan.invoicecreatesuccessdmessage")));
    }

    @Then("user should see Item status updated successfully alert")
    public void userShouldSeeItemStatusUpdatedSuccessfullyAlert() throws InterruptedException {
        Assert.assertTrue(deliveryChallanPage
                .verifyAlertMessage(new ConfigLoader().getProperty("deliverychallan.itemstatusupdatedmessage")));
    }

    @Then("user should see Invoice updated successfully alert")
    public void userShouldSeeInvoiceUpdatedSuccessfullyAlert() throws InterruptedException {
        Assert.assertTrue(deliveryChallanPage
                .verifyAlertMessage(new ConfigLoader().getProperty("deliverychallan.invoiceupdatedmessage")));
    }

    @Then("user should see Invoice cancelled successfully alert")
    public void userShouldSeeInvoiceCancelledSuccessfullyAlert() throws InterruptedException {
        Assert.assertTrue(deliveryChallanPage
                .verifyAlertMessage(new ConfigLoader().getProperty("deliverychallan.cancelinvoicemessage")));
    }

    @And("Verify if the user can view the customer details")
    public void verifyIfTheUserCanViewTheCustomerDetails() {
        Assert.assertTrue(deliveryChallanPage.isDeliveryChallanLabelDisplayed());
        Assert.assertTrue(deliveryChallanPage.isDeliveryChallanNumberDisplayed());
        Assert.assertTrue(deliveryChallanPage.isCustomerNameLabelDisplayed());
        Assert.assertTrue(deliveryChallanPage.isCustomerNameValueDisplayed());
        Assert.assertTrue(deliveryChallanPage.isInvoicedByLabelDisplayed());
        Assert.assertTrue(deliveryChallanPage.isDcCreatedByDisplayed());

    }

    @Then("Verify if the user is able to see the challan")
    public void verifyIfTheUserIsAbleToSeeTheChallan() {
        Assert.assertTrue(deliveryChallanPage.isExistingChallanExists());
    }

    @And("User click on cancel invoice button in page")
    public void userClickOnCancelInvoiceButtonInPage() {
        deliveryChallanPage.clickCancelInvoiceButton();
    }

    @And("User select other company state branch")
    public void userSelectOtherCompanyStateBranch() {
        deliveryChallanPage.selectOtherStateCompanyBranch(
                new ConfigLoader().getProperty("deliverychallan.differentCompanyBranch"));
    }

    @Then("user should see customer  state and company branch does not match alert")
    public void userShouldSeeCustomerStateAndCompanyBranchDoesNotMatchAlert() {
        Assert.assertTrue(deliveryChallanPage.verifyAlertMessage(
                new ConfigLoader().getProperty("deliverychallan.CustomerstatenadcompnayStateDoesnotmatch")));

    }

    @Then("User clicks on hamburger icon in Homepage")

    public void userClicksOnHamburgerIconInHomepage() throws InterruptedException, AWTException {
        deliveryChallanPage.waitFor();
        deliveryChallanPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/home_nodashboard.html");
//        deliveryChallanPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/customer/searchcustomerbycode.html");  deliveryChallanPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/customer/searchcustomerbycode.html");
        deliveryChallanPage.Hamburger_icon();

    }
}
