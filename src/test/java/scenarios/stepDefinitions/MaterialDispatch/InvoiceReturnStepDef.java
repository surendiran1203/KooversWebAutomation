package scenarios.stepDefinitions.MaterialDispatch;

import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Material_Dispatch.InvoiceReturnPage;
import utilities.ConfigLoader;

public class InvoiceReturnStepDef {

    public InvoiceReturnPage invoiceReturnPage;
    public ConfigLoader configLoader;
    public Scenario scenario;
    public ScenarioContext scenarioContext;

    public InvoiceReturnStepDef(TestContext context) {
        this.invoiceReturnPage = context.invoiceReturnPage;
        this.configLoader = context.configLoader;
        this.scenario = context.scenario;
        this.scenarioContext = context.scenarioContext;
    }

    @Then("User click on Return Item")
    public void userClickOnReturnItem() {
        scenario.log("clicking on return item ");
        invoiceReturnPage.clickReturnItem();
    }

    @And("User click on status drop down and selects REJECTED")
    public void userClickOnStatusDropDownAndSelectsRejected() {
        scenario.log("verifying the REJECTED status");
        invoiceReturnPage.enterStatus("REJECTED");
    }

    @And("User click on status drop down and selects APPROVED")
    public void userClickOnStatusDropDownAndSelectsApproved() {
        scenario.log("verifying the APPROVAL status");
        invoiceReturnPage.enterStatus("APPROVED");
    }

    @And("User click on status drop down and selects APPROVAL PENDING")
    public void userClickOnStatusDropDownAndSelectsApprovedPending() {
        scenario.log("verifying the APPROVAL PENDING status");
        invoiceReturnPage.enterStatus("APPROVAL PENDING");
    }

    @And("User click on status drop down and selects ALL")
    public void userClickOnStatusDropDownAndSelectsALL() {
        scenario.log("verifying the ALL status");
        invoiceReturnPage.enterStatus("ALL");
    }

    @Then("User verifies the All status in Return item")
    public void userVerifiesTheAllStatusInReturnItem() throws InterruptedException {
        Assert.assertTrue(invoiceReturnPage.verifyAllStatus());
    }

    @Then("User verifies the APPROVAL PENDING status in Return item")
    public void userVerifiesTheAPPROVALPENDINGStatusInReturnItem() throws InterruptedException {
        scenario.log("verifying the APPROVAL_PENDING status");
        Assert.assertTrue(invoiceReturnPage.verifyStatus("APPROVAL_PENDING"));
    }

    @Then("User verifies the APPROVED status in Return item")
    public void userVerifiesTheAPPROVEDStatusInReturnItem() throws InterruptedException {
        scenario.log("verifying the APPROVED status");
        Assert.assertTrue(invoiceReturnPage.verifyStatus("APPROVED"));
    }

    @Then("User verifies the REJECTED status in Return item")
    public void userVerifiesTheREJECTEDStatusInReturnItem() throws InterruptedException {
        scenario.log("verifying the REJECTED status");
        Assert.assertTrue(invoiceReturnPage.verifyStatus("REJECTED"));
    }

    @And("User enters the Invoice Number in Item return")
    public void userEntersTheInvoiceNumberInItemReturn() {
        String number = new DbExecutor().fetchReturnOrderInvoiceNumber();
        Assert.assertNotNull(number);
        invoiceReturnPage.enterInvoiceNumber(number);
    }

    @Then("User verifies the Invoice Number in Return item")
    public void userVerifiesTheInvoiceNumberInReturnItem() {
        String number = new DbExecutor().fetchReturnOrderInvoiceNumber();
        Assert.assertNotNull(number);
        scenario.log("verifying the Invoice number");
        Assert.assertTrue(invoiceReturnPage.verifyInvoiceNumber(number));
    }

    @And("User searches the customer name")
    public void userSearchestheCustomerName() {
        invoiceReturnPage
                .enterDataInSearchTextbox(configLoader.getProperty("CREDIT_NOTE.VIEW_RETURN_DETAILS.CUSTOMER_NAME"));
    }

    @And("User searches the Invoice Number")
    public void userSearchestheInvoiceNumber() {
        invoiceReturnPage.enterDataInSearchTextbox(scenarioContext.getInvoicenumberValue());

    }

    @Then("User verifies the customer name in Return item")
    public void userVerifiesTheCustomerNameInReturnItem() {
        scenario.log("verifying the customer name "
                + configLoader.getProperty("CREDIT_NOTE.VIEW_RETURN_DETAILS.CUSTOMER_NAME"));
        Assert.assertTrue(invoiceReturnPage
                .verifyCustomerName(configLoader.getProperty("CREDIT_NOTE.VIEW_RETURN_DETAILS.CUSTOMER_NAME")));
    }
}
