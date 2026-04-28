package scenarios.stepDefinitions.Invoice;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Invoice.CGST_SGST;
import pages.Invoice.ConsolidatedInvoice;
import pages.Invoice.InvoiceSalesAnalystPage;
import pages.Login.LoginPage;
import pages.Material_Dispatch.ConsolidatedCreditNotePage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.util.Map;

import static scenarios.stepDefinitions.Login.LoginStepDef.igstCreditLockCustomer;
import static scenarios.stepDefinitions.Login.LoginStepDef.igstNoCreditLockCustomer;

public class CGST_SGST_StepDef {
    public TestContext testContext;
    public CGST_SGST cgst;
    public ConsolidatedCreditNotePage consolidatedCreditNotePage;
    public Scenario scenario;
    public CustomerPage customerPage;

    public DataProvider dataProvider;
    public LoginPage loginPage;
    public CredsLoader credsLoader;
    public ScenarioContext scenarioContext;
    public ConsolidatedInvoice consolidatedInvoice;
    public InvoiceSalesAnalystPage invoiceSalesAnalystPage;
    public ConfigLoader configLoader;

    public CGST_SGST_StepDef(TestContext testContext) {
        this.testContext = testContext;
        this.consolidatedCreditNotePage = testContext.consolidatedCreditNotePage;
        this.customerPage = testContext.customerPage;
        this.cgst = testContext.cgst;
        this.loginPage = testContext.loginPage;
        this.credsLoader = testContext.credsLoader;
        this.scenario = testContext.scenario;
        this.dataProvider = testContext.dataProvider;
        this.scenarioContext = testContext.scenarioContext;
        this.consolidatedInvoice = testContext.consolidatedInvoice;
        this.configLoader = testContext.configLoader;
        this.invoiceSalesAnalystPage = testContext.invoiceSalesAnalystPage;
    }

    @When("User click on Invoice- button")
    public void userClickOnInvoiceButton() throws InterruptedException {
        customerPage.waitFor();
        invoiceSalesAnalystPage.goTo(configLoader.getProperty("DASHBOARD-URL"));
        customerPage.waitFor();
        customerPage.clickRefreshCustomerButton();
        cgst.Hamburger_icon();
        customerPage.waitFor();
        cgst.clickInvoiceButton();
        scenario.log("clicking invoice button");
    }

    @Then("User click on CGST-IGST button")
    public void userClickOnCGSTIGSTButton() throws InterruptedException {
        cgst.clickCGST();
        new InvoiceApi().addInventory();


        Map<String, String> result = new InvoiceApi().noCreditLock();
        System.out.println(result);
        scenarioContext.setOrderId(result.get("orderId"));

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(scenarioContext.getOrderId(),
                result.get("orderNo"));
        scenarioContext.setInvoiceNumberData(invoiceData.get("invoiceNumber"));
        System.out.println("The invoice number is " + scenarioContext.getInvoiceNumberData());

        scenario.log("click on cgst-sgst button");

    }

    @Then("User click on CGST-IGST button for Credit Lock Invoice")
    public void userClickOnCGSTIGSTButtonForCreditLockInvoice() throws InterruptedException {
        cgst.clickCGST();
        new InvoiceApi().addInventory();
        scenario.log("Adding the Oil Filter to the material inventory");

        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
        scenarioContext.setOrderId(result.get("orderId"));
        scenario.log("Created the Oil Filter Order and orderId is " + scenarioContext.getOrderId());

        scenario.log("click on cgst-sgst button");

    }

    @Then("User click on CGST-IGST button for Margin Lock Invoice")
    public void userClickOnCGSTIGSTButtonForMarginLockInvoice() throws InterruptedException {
        cgst.clickCGST();
        new InvoiceApi().addInventory();


        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
        scenarioContext.setOrderId(result.get("orderId"));
        System.out.println("The orderId  is " + scenarioContext.getOrderId());


        scenario.log("click on cgst-sgst button");

    }

    @Then("User click on CGST-IGST button without Credit Lock")
    public void userClickOnCGSTIGSTButtonWithOutCreditLockInvoice() throws InterruptedException {
        cgst.clickCGST();
        scenario.log("Clicking on CGST-IGST Button ");
        Response response = new InvoiceApi().addInventory();
        Assert.assertEquals(response.statusCode(), 200);
        scenario.log("Adding the Oil filter to Material Inventory ");
        Response response1 = new InvoiceApi().addGearOil_Inventory();
        Assert.assertEquals(response1.statusCode(), 200);

    }



    @And("User enters the customer name and click search button > Credit Lock > IGST invoice")
    public void userEntersTheCustomerNameAndClickSearchButton_CreditLock_IgstInvoice() throws InterruptedException {
        System.out.println("The Customer Name is " + new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));

        cgst.searchCustomer(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
    }

    @And("User enters the customer name and click search button > Margin Lock > IGST invoice")
    public void userEntersTheCustomerNameAndClickSearchButton_MarginLock_IGST_Invoice() throws InterruptedException {
        System.out.println("The Customer Name is " + new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        cgst.searchCustomer(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
    }

    @And("User enters the customer name and click search button for > Credit Lock > CGST-IGST")
    public void userEntersTheCustomerNameAndClickSearchButton_CreditLock_CGST_IGST() throws InterruptedException {
        System.out.println("The Customer Name is " + new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        cgst.searchCustomer(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
    }

    @Then("User verify the invoice product code and deleting the order")
    public void userVerifyTheInvoiceProductCode() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        scenario.log("verifying the product code and selecting the order " + scenarioContext.getOrderId());
    }

    @Then("User deletes the Line item")
    public void userDeletesLIneItems() throws InterruptedException {
        Assert.assertTrue(cgst.deleteLineItem());
        scenario.log("User deletes the line items");
    }

    @Then("User enters the Quantity")
    public void userEntersTheQuantity() throws InterruptedException {
        cgst.enterItemQty();
        scenario.log("Entering the qty 1");
    }

    @And("User click on Get Approval")
    public void userClickOnGetApproval() throws InterruptedException {
        cgst.getApproval();
        scenarioContext.setInvoiceID(new DbExecutor().fetchInvoiceId(scenarioContext.getOrderId()));
        Assert.assertNotNull(scenarioContext.getInvoiceID());
    }

    @Then("User verifies the Consolidated Invoice details and approved by Business Head and Credit Team User Approves the Invoice Credit Lock")
    public void userVerifiesTheConsolidatedInvoiceDetailsAndApproveBH_And_CreditTeamUser() throws Exception {
        consolidatedCreditNotePage.crmApprove(loginPage,
                scenarioContext.getCustomerWithStandingData().get("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext,
                ConsolidatedCreditNotePage.APPROVAL.L1, ConsolidatedCreditNotePage.APPROVAL_TYPE.BUSINESS_HEAD);
        consolidatedCreditNotePage.crmApprove(loginPage,
                scenarioContext.getCustomerWithStandingData().get("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext,
                ConsolidatedCreditNotePage.APPROVAL.L2, ConsolidatedCreditNotePage.APPROVAL_TYPE.CREDIT_TEAM_USER);
    }

    @Then("User verifies the details")
    public void userVerifiesTheDetails() {
        Assert.assertTrue(cgst.verifyDetailsInInvoiceHold());
        scenario.log("User verifies the Hold Status ");
    }

    @Then("User verifies the Consolidated Invoice details")
    public void userVerifiesTheConsolidatedInvoiceDetails() throws Exception {
        consolidatedCreditNotePage.crmApprove(loginPage, new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"),
                scenarioContext);
    }

    @Then("User click chooses save link")
    public void userClickChoosesSaveLink() throws InterruptedException {
        consolidatedCreditNotePage.clickSaveLinkFromActionDropDown();

    }

    @Then("User verifies the Consolidated Invoice details > IGST")
    public void userVerifiesTheConsolidatedInvoiceDetails_IGST() throws Exception {
        consolidatedCreditNotePage.crmApprove(loginPage,
                scenarioContext.getIgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext);
    }

    @Then("User selects the CRM")
    public void userSelectsCRM() throws Exception {
        consolidatedInvoice.selectCRM();
    }

    @Then("User verifies the Invoice details > IGST")
    public void userVerifiesTheInvoiceDetails_IGST() throws Exception {
        consolidatedCreditNotePage.crmApprove_IGST(loginPage,
                new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext);
    }

    @Then("User navigate to CreditLock page and Approves the Credit Lock")
    public void userNavigateToCreditLockPageAndApprovesTheCreditLock() {
        Assert.assertTrue(cgst.getInvoiceCreditApproval(scenarioContext));
        scenario.log("Opening the Credit Lock Approval Page and click on Approve CreditLock Button");
        Assert.assertTrue(cgst.confirmApproval());
        scenario.log("Confirm the Credit Lock Approve");

    }

    @Then("User navigate to CreditLock page and Approves the Margin Lock IGST")
    public void userNavigateToCreditLockPageAndApprovesTheMarginLock_IGST() throws InterruptedException {
        Assert.assertTrue(cgst.getInvoiceMarginLockApproval(
                scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext));
        scenario.log("Opening the Credit Lock Approval Page and click on Approve CreditLock Button");
        Assert.assertTrue(cgst.confirmApproval());
        scenario.log("Confirm the Credit Lock Approve");

    }

    @Then("User navigate to CreditLock page and Approves the Margin Lock CGST")
    public void userNavigateToCreditLockPageAndApprovesTheMarginLock_CGST() throws InterruptedException {
        Assert.assertTrue(cgst.getInvoiceMarginLockApproval(
                new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext));
        scenario.log("Opening the Credit Lock Approval Page and click on Approve CreditLock Button");
        Assert.assertTrue(cgst.confirmApproval());
        scenario.log("Confirm the Credit Lock Approve");

    }

    @Then("User navigate to CreditLock page and Approves the Margin Lock CGST for No Credit Lock Customer")
    public void userNavigateToCreditLockPageAndApprovesTheMarginLock_CGST_No_Credit_lock_Customer()
            throws InterruptedException {
        Assert.assertTrue(cgst.getInvoiceMarginLockApproval(
                new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext));
        scenario.log("Opening the Credit Lock Approval Page and click on Approve CreditLock Button");
        Assert.assertTrue(cgst.confirmApproval());
        scenario.log("Confirm the Credit Lock Approve");

    }

    @Then("User enters the Invoice number")
    public void userEntersTheInvoiceNumber() {
    }

    @Then("User enters searches the invoice")
    public void userEntersSearchesTheInvoice() {
        Assert.assertTrue(cgst.verifyInvoiceNumber());
        cgst.enterInvoiceNumber(scenarioContext.getInvoiceNumberData());
        scenario.log("entering the invoice number " + scenarioContext.getInvoiceNumberData());
    }

    @Then("User verifies the subTotal")
    public void userVerifiesTheSubTotal() {
        Assert.assertTrue(cgst.verifySubTotal(scenario));

    }

    @Then("User verifies the Grand Total")
    public void userVerifiesTheGrandTotal() {
        Assert.assertTrue(cgst.verifyGrandTotalForCGST_IGST(scenario));
    }

    @Then("User edit the Item amount")
    public void userEditTheItemAmount() throws InterruptedException {
        scenario.log("editing the amount ");
        cgst.editAmount();

    }

    @Then("User click on view button > consolidate invoice")
    public void userClickOnViewButton_ConsolidateInvoice() {
        cgst.waitFor();
        scenario.log("click on view button");
        Assert.assertTrue(cgst.clickOnInvoiceViewButton(scenarioContext));

    }

    @Then("User click on view button")
    public void userClickOnViewButton() {
        cgst.waitFor();
        scenario.log("click on view button");
        Assert.assertTrue(cgst.clickOnViewButton());

    }

    @Then("User changes the status to Delivered")
    public void userChangesTheStatus() {
        scenario.log("Changing the status to delivery");
        cgst.changeStatusToDelivery();
    }

    @Then("User verifies the status")
    public void userVerifiesTheStatus() {
        scenario.log("verifying the Delivered status");
        Assert.assertTrue(cgst.verifyDeliveredStatus());

    }

    @Then("User enters searches the delivered invoice")
    public void userEntersSearchesTheDeliveredInvoice() throws InterruptedException {
        Assert.assertTrue(cgst.verifyInvoiceNumber());
        cgst.enterDeliveredInvoiceNumber(scenario);

    }

    @Then("User changes the status to Return")
    public void userChangesTheStatusToReturn() throws InterruptedException {
        cgst.changeStatusToReturn();
    }

    @Then("User verifies the return status")
    public void userVerifiesTheReturnStatus() {
        scenario.log("verifying the return status");
        Assert.assertTrue(cgst.verifyReturnStatus());
    }

    @Then("User click on Hold Invoice")
    public void userClickOnHoldInvoice() {
        cgst.clickHoldInvoice();
        Assert.assertTrue(true);
    }

    @And("User enters the date")
    public void userEntersTheDate() {
        cgst.enterFromAndToDate();
        Assert.assertTrue(true);
    }

    @Then("User verifies the data")
    public void userVerifiesTheData() {
        Assert.assertTrue(cgst.verifyData());

    }



    @And("User enters the customer name and click search button > Margin Lock > Consolidated invoice")
    public void userEntersTheCustomerNameAndClickSearchButtonForMarginLockConsolidatedInvoice()
            throws InterruptedException {
        scenarioContext.setOrderId(new InvoiceApi().createMarginLockOrder_CGST().get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());

        cgst.searchCustomer(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        scenario.log("entering the customer name");
    }

    @And("User enters the customer name and click search button > Margin Lock > CGST-IGST")
    public void userEntersTheCustomerNameAndClickSearchButtonForMarginLockCGST_IGST() throws InterruptedException {
        scenarioContext.setOrderId(new InvoiceApi().createMarginLockOrder_CGST().get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        scenario.log("Creating the Margin Lock Order and OrderId is " + scenarioContext.getOrderId());
        cgst.searchCustomer(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        scenario.log("entering the customer name " + new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
    }

    @Then("User enters the Quantity for Margin Lock")
    public void userEntersTheQuantityForMarginLock() throws InterruptedException {
        cgst.enterMarginLockOrderQty();
        scenario.log("User enters the order qty 1");
        Assert.assertTrue(true);

    }

    @Then("User verifies the Margin Credit Lock message")
    public void userVerifiesTheMarginCreditLockMessage() throws InterruptedException {
        Assert.assertTrue(cgst.verifySuccessMLockMessage());
    }

    @Then("User click on CGST-IGST button for Margin Lock")
    public void userClickOnCGSTIGSTButtonForMarginLock() {
        cgst.clickCGST();
        scenario.log("Adding the Oil Filter to the  Inventory");
        Response response = new InvoiceApi().addInventory();
        Assert.assertTrue(response.statusCode() == 200);
        scenario.log("Click on cgst-sgst button");
    }


    @And("User enters the customer name and click search button > No Credit Lock > IGST invoice")
    public void userEntersTheCustomerNameAndClickSearchButtonForNoCreditLockIgstInvoice() throws InterruptedException {
        // CGST_SGST_StepDef.orderId = new InvoiceApi().noCreditLock().get("orderId");
        Map<String, String> result = new InvoiceApi().createNoCreditLockPartsOrder();
        scenario.log("the order details are " + result);
        scenarioContext.setOrderId(result.get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        cgst.searchCustomer(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name " + dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));

    }


    @And("User enters the customer name and click search button for > No Credit Lock > Consolidated invoice")
    public void userEntersTheCustomerNameAndClickSearchButtonForCGSTIGSTNoCreditLockConsolidatedInvoice()
            throws InterruptedException {
        scenarioContext.setOrderId(new InvoiceApi().noCreditLock().get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        cgst.searchCustomer(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name " + dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));

    }

    @And("User enters the customer name and click search button for > No Credit Lock > in CGST-IGST")
    public void userEntersTheCustomerNameAndClickSearchButtonForCGSTIGSTNoCreditLock() throws InterruptedException {
        scenarioContext.setOrderId(new InvoiceApi().noCreditLock().get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        scenario.log("Creating the No Credit Lock > CGST-IGST order and orderId is " + scenarioContext.getOrderId());
        consolidatedInvoice.clickNewInvoiceButton();

        cgst.searchProformaCustomerSearch(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");

        consolidatedInvoice.clickNewInvoiceButton();

    }

    @Then("User verifies the Invoice successfully creation")
    public void userVerifiesTheInvoiceSuccessfullyCreation() throws InterruptedException {
        Assert.assertTrue(cgst.verifyInvoiceUpdateSuccessfullMessage());
        scenario.log("invoice successfully updated");
    }

    @Then("User verifies the Invoice creation")
    public void userVerifiesInvoiceCreation() throws InterruptedException {
        Assert.assertTrue(cgst.verifyInvoiceSuccess1fullMessage(scenarioContext));
        scenario.log("Invoice successfully created");
        scenarioContext.setInvoiceID(new DbExecutor().fetchInvoiceId(scenarioContext.getOrderId()));
        Assert.assertNotNull(scenarioContext.getInvoiceID());

    }
}
