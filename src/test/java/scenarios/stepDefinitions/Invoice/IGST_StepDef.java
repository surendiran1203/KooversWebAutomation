package scenarios.stepDefinitions.Invoice;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import org.testng.Assert;
import pages.Invoice.CGST_SGST;
import pages.Invoice.IGSTPage;
import pages.Material_Dispatch.ConsolidatedCreditNotePage;

import java.util.Map;

import static scenarios.stepDefinitions.Invoice.PerformaInvoiceStepDef.invoice;
import static scenarios.stepDefinitions.Login.LoginStepDef.igstNoCreditLockCustomer;

public class IGST_StepDef {

    public IGSTPage igstPage;
    public CGST_SGST cgst;
    public static String orderId, invoiceNo;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    public ConsolidatedCreditNotePage consolidatedCreditNotePage;

    public IGST_StepDef(TestContext context) {
        this.igstPage = context.igstPage;
        this.cgst = context.cgst;
        this.scenario = context.scenario;
        this.scenarioContext = context.scenarioContext;
        this.consolidatedCreditNotePage = context.consolidatedCreditNotePage;
    }

    @Then("User click on IGST button")
    public void userClickOnIGSTButton() {
        new InvoiceApi().addGearOil_Inventory();

        // Assert.assertTrue(igstPage.verifyIgst());

        Response response = new InvoiceApi().addGearOil_Inventory();
        Assert.assertEquals(response.statusCode(), 200);
        scenario.log("adding the gear oil to material inventory");
        scenarioContext.setOrderId(new InvoiceApi().createGearOilPartsOrder().get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        scenario.log("created order and orderId is " + scenarioContext.getOrderId());

        scenario.log("clicking on IGST button");
        igstPage.clickIgst();
    }

    @Then("User click on IGST")
    public void userClickOnIGST() {

        scenario.log("clicking on IGST button");
        igstPage.clickIgst();
    }

    @Then("User click on IGST button with Margin Lock")
    public void userClickOnIGSTButtonWithmarginLock() {
        // new InvoiceApi().addGearOil_Inventory();
        Response response = new InvoiceApi().addIGST_Inventory();
        Assert.assertEquals(response.statusCode(), 200);
        scenario.log("adding the oil filter to material inventory");
        Map<String, String> result = new InvoiceApi().createPartsOrder();

        scenarioContext.setOrderId(result.get("orderId"));
        Assert.assertNotNull(scenarioContext.getOrderId());
        scenario.log("created order and order details are " + result);

        Assert.assertTrue(igstPage.verifyIgst());

        igstPage.clickIgst();
        scenario.log("clicked on IGST invoice button");
    }

    @Then("User click on IGST button with no Credit Lock")
    public void userClickOnIGSTButtonWithNoCreditLock() {

        new InvoiceApi().addGearOil_Inventory();
        scenario.log("adding the gear oil to material inventory");
        // Map<String, String> result = new InvoiceApi().createNoCreditLockPartsOrder();
        // System.out.println(result);
        // CGST_SGST_StepDef.orderId = result.get("orderId");
        igstPage.clickIgst();
    }

    @Then("User enters the Quantity for IGST")
    public void userEntersTheQuantityForIGST() throws InterruptedException {

        cgst.enterIGSTQty();
        scenario.log("entering the qty ");
    }

    @Then("User enters the Quantity for No Credit Lock IGST Invoice")
    public void userEntersTheQuantityForNoCreditLockIGSTInvoice() throws InterruptedException {
        cgst.enterNoMarginLockOrderQty();
        scenario.log("entering qty");
        // cgst.enterIGSTQty();
    }

    @Then("User enters the Quantity in No Credit")
    public void userEntersTheQuantityInNoCredit() {
        scenario.log("entering qty");
        cgst.enterNoCreditIGST();
    }

    @Then("User verifies the subTotal in IGST")
    public void userVerifiesTheSubTotalInIGST() throws InterruptedException {
        // cgst.verifyIGSTSubTotal();
        Assert.assertTrue(cgst.verifySubTotal(scenario));

    }

    @Then("User verifies the Grand Total in IGST")
    public void userVerifiesTheGrandTotalInIGST() {
        Assert.assertTrue(cgst.verifyIGSTGrandTotal(scenario));
        // Assert.assertTrue(cgst.verifyGrandTotalForCGST_IGST());
    }

    @Then("User verifies the Grand Total in Consolidate Invoice")
    public void userVerifiesTheGrandTotalInConsolidatedInvoice() {
        // Assert.assertTrue(cgst.verifyIGSTGrandTotal());
        Assert.assertTrue(cgst.verifyGrandTotalForCGST_IGST(scenario));
    }

    @Then("User verifies the Hold invoice and create IGST invoice")
    public void userVerifiesTheHoldInvoice() {
        invoiceNo = igstPage.selectCompanyBranch();
        scenario.log("Verified the hold invoice and IGST invoice number is " + invoiceNo);
    }

    @Then("User edit the Item amount in IGST")
    public void userEditTheItemAmountInIGST() throws InterruptedException {
        Assert.assertTrue(igstPage.editIgstAmount());
    }

    @Then("User enters searches the IGST invoice")
    public void userEntersSearchesTheIGSTInvoice() throws InterruptedException {
        Thread.sleep(1000);

        Assert.assertTrue(cgst.verifyInvoiceNumber());
        cgst.enterInvoiceNumber_IGST(invoiceNo);
    }

    @Then("User enters searches the CGST-IGST invoice")
    public void userEntersSearchesTheCGST_IGSTInvoice() throws InterruptedException {
        Thread.sleep(1000);
        cgst.clickCGST();
        Assert.assertTrue(cgst.verifyInvoiceNumber());
        System.out.println("The invoice number is " + invoice);
        cgst.enterInvoiceNumber(invoice);
    }

    @Then("User verifies the Profit margin for one or more items \\(highlighted) is negative error message.")
    public void userVerifiesTheProfitMarginForOneOrMoreItemsHighlightedIsNegativeErrorMessage() {
        Assert.assertTrue(igstPage.verifyProfitMarginErrorMsg(
                "Profit margin for one or more items (highlighted) is negative. Please get approval"));
    }

    @Then("User verifies the details for IGST HOLD Invoice")
    public void userVerifiesTheDetailsForIGSTHOLDInvoice() {
        Assert.assertTrue(cgst.verifiesDetailsInNoCreditIGSTInvoiceHold());
    }

    @Then("User clicks on Create Invoice button and view the invoice in CGST")
    public void userClicksOnCreateInvoiceButtonAndViewTheInvoiceInCGST() throws InterruptedException {
        igstPage.createCGST_IGST_No_CreditInvoiceButton(
                new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext);

    }

    @Then("User clicks on Create Invoice button and view the invoice in CGST with credit lock")
    public void userClicksOnCreateInvoiceButtonAndViewTheInvoiceInCGST_With_credit_lock() throws InterruptedException {
        igstPage.createCGST_IGST_No_CreditInvoiceButton(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"),
                scenarioContext);
        consolidatedCreditNotePage.clickSaveFromActionDropDownWithOverride();

    }

    @Then("User clicks on Create Invoice button and view the invoice in IGST")
    public void userClicksOnCreateInvoiceButtonAndViewTheInvoiceInIGST() throws InterruptedException {
        igstPage.createCGST_IGST_No_CreditInvoiceButton(
                scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext);

    }

    @Then("User verifies the Profit margin for one or more items \\(highlighted) is negative error message for IGST Invoice")
    public void userVerifiesTheProfitMarginForOneOrMoreItemsHighlightedIsNegativeErrorMessageForIGSTInvoice()
            throws InterruptedException {
        igstPage.enterMarginLockOrderQtyForCreditLock(
                "Profit margin for one or more items (highlighted) is negative. Please get approval");
    }
}
