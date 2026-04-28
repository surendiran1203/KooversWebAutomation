package scenarios.stepDefinitions.Invoice;

import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Invoice.CGST_SGST;
import pages.Invoice.InvoiceSalesAnalystPage;
import utilities.ConfigLoader;

import java.util.Map;

public class InvoiceSaleAnalystStepDef {
    public InvoiceSalesAnalystPage invoiceSalesAnalystPage;
    public CustomerPage customerPage;
    public CGST_SGST cgstSgst;
    public Scenario scenario;
    public ConfigLoader configLoader;
    public ScenarioContext scenarioContext;

    public InvoiceSaleAnalystStepDef(TestContext context) {
        invoiceSalesAnalystPage = context.invoiceSalesAnalystPage;
        customerPage = context.customerPage;
        cgstSgst = context.cgst;
        scenario = context.scenario;
        configLoader = context.configLoader;
        scenarioContext = context.scenarioContext;
    }

    @Then("User click on Invoice and CreditNote")
    public void userClickOnInvoiceAndCreditNote() throws InterruptedException {
        customerPage.waitFor();
        invoiceSalesAnalystPage.goTo(configLoader.getProperty("DASHBOARD-URL"));
        Thread.sleep(1000);
        cgstSgst.Hamburger_icon();
        customerPage.waitFor();
        invoiceSalesAnalystPage.clickInvoiceAndCreditNote();
        scenario.log("clicking invoice button");
    }

    @Then("User click on Invoice CreditNote > Credit Invoice list")
    public void userClickOnInvoiceAndCreditNote_CreditInvoiceList() throws InterruptedException {
        customerPage.waitFor();
        cgstSgst.Hamburger_icon();
        customerPage.waitFor();
        invoiceSalesAnalystPage.clickInvoiceAndCreditNote();
        scenario.log("clicking invoice button");
        invoiceSalesAnalystPage.clickConsolidatedInvoiceList();
    }

    @And("User click on ConsolidatedInvoice List")
    public void userClickOnConsolidatedInvoiceList() throws InterruptedException {
        // No credit Lock
        invoiceSalesAnalystPage.clickConsolidatedInvoiceList();
        scenario.log("Clicking on InvoiceAndCreditNote Button ");
        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> orderData = new InvoiceApi().noCreditLock();
//        CGST_SGST_StepDef.orderId = orderData.get("orderId");
//        CGST_SGST_StepDef.orderNo = orderData.get("orderNo");
        scenarioContext.setOrderId(orderData.get("orderId"));
        scenarioContext.setOrderNo(orderData.get("orderNo"));
        scenario.log("Created the Order and orderId is " + orderData.get("orderId") + " and Order number is "
                + orderData.get("orderNo"));
    }

    @And("User verifies the invoice number")
    public void userVerifesTheInvoiceNumber() {
        Assert.assertTrue(invoiceSalesAnalystPage.verifyInvoiceNumber(scenarioContext));
    }

    @Then("User click action and updates CRM")
    public void userClickActionAndUpdatesCRM() {
        invoiceSalesAnalystPage.clickUpdateCrm(scenarioContext);
    }

    @Then("User click action and updates CreditNote")
    public void userClickActionAndUpdatesCreditNote() {
        invoiceSalesAnalystPage.clickUpdateCreditNote(scenarioContext);
    }

    @Then("User saves the credit note")
    public void usersavestheCreditNote() {
        Assert.assertTrue(invoiceSalesAnalystPage.saveUpdateCreditNoteTOD(scenarioContext));
    }

    @Then("User verifies Update CRM and CreditNote TOD")
    public void verifyUpdateCrmAndCreditNoteTOD() {
        Assert.assertTrue(invoiceSalesAnalystPage.verifyUpdateCRMAndCreditNoteTOD(scenarioContext));
    }
}
