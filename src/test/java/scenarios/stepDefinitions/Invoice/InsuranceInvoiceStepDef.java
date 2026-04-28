package scenarios.stepDefinitions.Invoice;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;
import pages.Invoice.CGST_SGST;
import pages.Invoice.IGSTPage;
import pages.Invoice.InsuranceInvoicepage;
import pages.Invoice.InvoiceSalesAnalystPage;
import utilities.ConfigLoader;

public class InsuranceInvoiceStepDef {

    public InsuranceInvoicepage insuranceInvoicepage;
    public static String orderNumber;
    public CGST_SGST cgstSgst;
    public Scenario scenario;
    public static String insuranceInvoiceNumber;
    public IGSTPage igstPage;
    public ConfigLoader configLoader;
    public ScenarioContext scenarioContext;
    public InvoiceSalesAnalystPage invoiceSalesAnalystPage;

    public InsuranceInvoiceStepDef(TestContext context) {
        this.insuranceInvoicepage = context.insuranceInvoicepage;
        cgstSgst = context.cgst;
        this.scenario = context.scenario;
        this.igstPage = context.igstPage;
        this.configLoader = context.configLoader;
        this.scenarioContext = context.scenarioContext;
        this.invoiceSalesAnalystPage = context.invoiceSalesAnalystPage;
    }

    @Then("User click on Insurance invoice button")
    public void userClickOnInsuranceInvoiceButton() {
        Response response = new InvoiceApi().addInsuranceOrderInventory();
        Assert.assertTrue(response.statusCode() == 200);
        String orderNo = new InvoiceApi().CreateInsuranceEstimateOrder().get("orderNumber");
        scenario.log("Creating the estimate insurance order");
        scenarioContext.setOrderId(new InvoiceApi().createInsuranceOrder(orderNo).get("orderNo"));
        scenario.log("Creating the insurance order");
        // invoiceSalesAnalystPage.goTo(configLoader.getProperty("DASHBOARD-URL"));
        insuranceInvoicepage.waitFor();
        Assert.assertTrue(insuranceInvoicepage.verifyInsuranceInvoice());
        insuranceInvoicepage.clickInsuranceInvoice();
        scenario.log("Clicking on Insurance Button");
        scenario.log("The order no is " + orderNo + " the orderId is " + scenarioContext.getOrderId());
    }

    @Then("User select the order from Billing branch popup")
    public void userSelectTheOrderFromBillingBranchPopup() {
        Assert.assertTrue(insuranceInvoicepage.selectOrder(scenarioContext.getOrderId()));
    }

    @And("User enters the customer name {string} and click search button in Insurance")
    public void userEntersTheCustomerNameAndClickSearchButtonInInsurance(String name) throws InterruptedException {
        cgstSgst.searchInsuranceCustomer(name);
    }

    @And("User click on Get Approval for insurance")
    public void userClickOnGetApprovalFroInsurance() throws InterruptedException {
        cgstSgst.getInsuranceApproval();
    }

    @Then("User selects the Insurance order from billing branch popUp")
    public void userSelectsTheInsuranceOrderFromBillingBranchPopUp() throws InterruptedException {
        Assert.assertTrue(insuranceInvoicepage.chooseInsuranceOrder(scenarioContext.getOrderId()));
        scenario.log("Selecting the insurance order from popup " + scenarioContext.getOrderId());
    }

    @And("User enters the Insurance customer name and click search button")
    public void userEntersTheInsuranceCustomerNameAndClickSearchButton() throws InterruptedException {

        insuranceInvoicepage.searchInsuranceCustomer(configLoader.getProperty("INSURANCE_INVOICE.CUSTOMER_NAME"));
        // cgstSgst.searchCustomer1(configLoader.getProperty("INSURANCE_INVOICE.CUSTOMER_NAME"));
        // cgstSgst.searchInsuranceCustomer1(configLoader.getProperty("INSURANCE_INVOICE.CUSTOMER_NAME"));
        // insuranceInvoicepage.searchInsuranceCustomer(new
        // DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name " + configLoader.getProperty("INSURANCE_INVOICE.CUSTOMER_NAME"));
    }

    @Then("User enters the Quantity for Insurance Order")
    public void userEntersTheQuantityForInsuranceOrder() throws InterruptedException {
        insuranceInvoicepage.enterQyt();
        scenario.log("entering the qty");
    }

    @And("User searches the Insurance Invoice Number")
    public void userSearchesTheInsuranceInvoiceNumber() {
        insuranceInvoiceNumber = new DbExecutor().fetchInsuranceNumber();
        insuranceInvoicepage.searchInvoiceNumber(insuranceInvoiceNumber);
        scenario.log("Searching for invoice number " + insuranceInvoiceNumber);
    }

    @And("User edits the dispatch remark")
    public void userEditsTheDispatchRemark() {
        insuranceInvoicepage.editDispatchRemark();
        scenario.log("editing the dispatch remark");
    }

    @Then("User verifies the Remark Update")
    public void userVerifiesTheRemarkUpdate() throws InterruptedException {
        Assert.assertTrue(insuranceInvoicepage.verifyDispatchUpdateDispatch("Dispatch remarks successfully updated.",
                insuranceInvoiceNumber));
        scenario.log("successfully verified the dispatch remark");
    }

    @And("User click on Create Invoice Button")
    public void userClickOnCreateInvoiceButton() throws InterruptedException {
        igstPage.selectConsolidatedCompanyBranch();
        scenario.log("clicking on create invoice button");
    }

    @Then("User click on Insurance invoice button and enters from and to date")
    public void userClickOnInsuranceInvoiceButtonAndEntersFromAdnToDate() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(insuranceInvoicepage.verifyInsuranceInvoice());
        insuranceInvoicepage.clickInsuranceInvoice();

        insuranceInvoicepage.enterDate();
        scenario.log("clicking on insurance invoice and entering the today's dates");

    }

    @And("User click on print drop down and click on Regular option")
    public void userClickOnPrintDropDownAndClickOnRegularOption() throws InterruptedException {
        insuranceInvoicepage.clickPrintAndChooseRegular();
        scenario.log("Clicking print drop down and choosing the Regular option");
        Assert.assertTrue(insuranceInvoicepage.clickPrintAndChooseRegular());

    }
}
