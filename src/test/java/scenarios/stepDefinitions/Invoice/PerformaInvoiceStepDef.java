package scenarios.stepDefinitions.Invoice;

import api.DataProvider;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Invoice.CGST_SGST;
import pages.Invoice.IGSTPage;
import pages.Invoice.ProformaInvoicePage;
import utilities.ConfigLoader;

public class PerformaInvoiceStepDef {

    public IGSTPage igstPage;
    public ProformaInvoicePage proformaInvoicePage;
    public CGST_SGST cgstSgst;
    public static String invoice;
    public ConfigLoader configLoader;
    public Scenario scenario;
    public DataProvider dataProvider;

    public PerformaInvoiceStepDef(TestContext context) {
        this.igstPage = context.igstPage;
        this.proformaInvoicePage = context.proformaInvoicePage;
        this.cgstSgst = context.cgst;
        this.configLoader = context.configLoader;
        this.scenario = context.scenario;
        this.dataProvider = context.dataProvider;
    }

    @Then("User clicks on Create Invoice button and view the invoice")

    public void userClicksOnCreateInvoiceButtonAndViewTheInvoice() {
        invoice = igstPage.createCGST_IGST_InvoiceButton();
        Assert.assertNotNull(invoice);
    }

    @Then("User click on ProformaInvoice Button")
    public void userClickOnProformaInvoiceButton() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(proformaInvoicePage.verifyProformaButton());
        proformaInvoicePage.clickProformaButton();
        scenario.log("clicking on Proforma button");

    }

    @And("User selects CGST-IGST and search the customer name {string}")
    public void userSelectsCGSTIGSTAndSearchTheCustomerName(String name) throws InterruptedException {
        proformaInvoicePage.selectCGST_IGSTFromDropDown();
        cgstSgst.searchCustomer(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
    }

    @And("User selects CGST-IGST from Drop Down and search the customer name")
    public void userSelectsCGSTIGSTfromDropDownAndSearchTheCustomerName() throws InterruptedException {
        proformaInvoicePage.selectCGST_IGSTFromDropDown();
        scenario.log("selecting the CGST-IGST from Drop down and searching fot user name "
                + dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        cgstSgst.searchCustomer(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
    }

    @And("User selects IGST from Drop Down and search the customer name")
    public void userSelectsIGSTfromDropDownAndSearchTheCustomerName() throws InterruptedException {
        proformaInvoicePage.selectIGSTFromDropDown();
        scenario.log("selecting the CGST-IGST from Drop down and searching fot user name "
                + dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        cgstSgst.searchCustomer(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
    }

    @Then("User click Save Button and verify invoice number")
    public void userClickSaveButtonAndVerifyInvoiceNumber() throws InterruptedException {
        Assert.assertTrue(proformaInvoicePage.enterProformaInvoiceDetails());
    }

    @Then("User click Save Button and verify invoice number > IGST")
    public void userClickSaveButtonAndVerifyInvoiceNumber_IGST() throws InterruptedException {
        Assert.assertTrue(proformaInvoicePage.enterProformaInvoiceDetails_Igst());
    }

    @Then("User enters the invoice number and verifies the invoice")
    public void userEntersTheInvoiceNumberAndVerifiesTheInvoice() {
        scenario.log("entering the invoice number");
        Assert.assertTrue(proformaInvoicePage.searchInvoiceAndVerifyInvoice());

    }

//    @And("User selects IGST and search the customer name {string}")
//    public void userSelectsIGSTAndSearchTheCustomerName(String name) throws InterruptedException {
//        proformaInvoicePage.selectIGSTFromDropDown();
//        cgstSgst.searchCustomer(name);
//    }

    @Then("User enters the Proforma-IGST invoice number and verifies the invoice")
    public void userEntersTheProformaIGSTInvoiceNumberAndVerifiesTheInvoice() throws InterruptedException {
        Assert.assertTrue(proformaInvoicePage.searchProformaIgstInvoiceAndVerifyInvoice(scenario));
        scenario.log("verifying the Proforma-IGST invoice number and verifying the invoice number ");
    }
}
