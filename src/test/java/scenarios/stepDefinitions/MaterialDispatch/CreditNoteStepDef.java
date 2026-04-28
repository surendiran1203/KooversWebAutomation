package scenarios.stepDefinitions.MaterialDispatch;

import api.DataProvider;
import api.RestResource;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import dbhelper.DbUtils;
import dbhelper.Queries;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.BasePage;
import pages.Customer.CustomerPage;
import pages.Material_Dispatch.CreditNotePage;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class CreditNoteStepDef {
    public CreditNotePage creditNotePage;
    // public static String invoicenumberValue;
    public CustomerPage customerPage;
    public static String creditNo;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    DbExecutor dbExecutor = new DbExecutor();

    public CreditNoteStepDef(TestContext context) {
        this.creditNotePage = context.creditNotePage;
        this.customerPage = context.customerPage;
        this.scenario = context.scenario;
        this.scenarioContext = context.scenarioContext;
    }

    @Then("User click on credit note button")
    public void userClickOnCreditNoteButton() throws InterruptedException {
        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());
        Map<String, String> orderNo = new InvoiceApi().noCreditLock();
        String orderId = orderNo.get("orderId");
        String orderNumber = orderNo.get("orderNo");
        Assert.assertNotNull(orderId);
        scenario.log("the orderId is " + orderId + " and orderNo is " + orderNumber);

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, orderNumber);
        Assert.assertNotNull(invoiceData);

        Map<String, String> returnData = new InvoiceApi().getInvoiceDetails(invoiceData.get("invoiceId"));
        Assert.assertNotNull(returnData);
        String invoiceId = returnData.get("invoiceId");
        String invoicenumber = returnData.get("invoicenumber");
        // invoicenumberValue = invoicenumber;

        scenarioContext.setInvoicenumberValue(invoicenumber);
        creditNotePage.returnItem(invoicenumber,"1");

        String id = new DbExecutor().matInventoryId(invoicenumber);
        Assert.assertNotNull(id);
        String invoiceId1 = returnData.get("invoiceId");
        String invoicenumber1 = returnData.get("invoicenumber");

        Map<String, String> data = new InvoiceApi().approveReturn(id, invoiceId, invoicenumber);
        Assert.assertNotNull(data);

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);
        scenario.log("The invoice number is " + scenarioContext.getInvoicenumberValue());
        creditNotePage.clickCreditButton();
        scenario.log("clicked Credit button");
    }

    @And("User create invoice")
    public void createsInvoice() throws InterruptedException {
        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());
        Map<String, String> invoiceData = new InvoiceApi().createInvoiceForMultipleOrder();
        Map<String,String> data = new HashMap<>();
        data.put("invoiceId",invoiceData.get("InvoiceId"));
        data.put("invoiceNumber",invoiceData.get("invoiceNumber"));
        scenarioContext.setInvoiceID(invoiceData.get("InvoiceId"));
        scenarioContext.setInvoicenumberValue(invoiceData.get("invoiceNumber"));
    }

    @And("User returns the 1 items")
    public void UserReturnsFirstItem() throws InterruptedException {
        Map<String, String> returnData = new InvoiceApi().getInvoiceDetails(scenarioContext.getInvoiceID());
        Assert.assertNotNull(returnData);
        String invoiceId = returnData.get("invoiceId");
        String invoicenumber = returnData.get("invoicenumber");
        scenarioContext.setInvoiceID(invoiceId);
        scenarioContext.setInvoicenumberValue(invoicenumber);
        // invoicenumberValue = invoicenumber;

        //scenarioContext.setInvoicenumberValue(invoicenumber);
        creditNotePage.returnItem(scenarioContext.getInvoicenumberValue(),"1");

        String id = new DbExecutor().matInventoryId(scenarioContext.getInvoicenumberValue());
        Assert.assertNotNull(id);
        String invoiceId1 = returnData.get("invoiceId");
        String invoicenumber1 = returnData.get("invoicenumber");

        Map<String, String> data1 = new InvoiceApi().approveReturn(id, invoiceId, invoicenumber);
        Assert.assertNotNull(data1);

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);
        scenario.log("The invoice number is " + scenarioContext.getInvoicenumberValue());
        creditNotePage.clickCreditButton();
        scenario.log("clicked Credit button");
    }


    @Then("User creates invoice for and clicks creditnote button")
    public void creates_invoice_for_and_clicks_creditnote_button() throws InterruptedException {
        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());
        Map<String, String> invoiceData = new InvoiceApi().createInvoiceForMultipleOrder();
        Map<String,String> data = new HashMap<>();
        data.put("invoiceId",invoiceData.get("InvoiceId"));
        data.put("invoiceNumber",invoiceData.get("invoiceNumber"));


        Map<String, String> returnData = new InvoiceApi().getInvoiceDetails(data.get("invoiceId"));
        Assert.assertNotNull(returnData);
        String invoiceId = returnData.get("invoiceId");
        String invoicenumber = returnData.get("invoicenumber");
        scenarioContext.setInvoiceID(invoiceId);
        scenarioContext.setInvoicenumberValue(invoicenumber);
        // invoicenumberValue = invoicenumber;

        //scenarioContext.setInvoicenumberValue(invoicenumber);
        creditNotePage.returnItem(scenarioContext.getInvoicenumberValue(),"1");

        String id = new DbExecutor().matInventoryId(scenarioContext.getInvoicenumberValue());
        Assert.assertNotNull(id);
        String invoiceId1 = returnData.get("invoiceId");
        String invoicenumber1 = returnData.get("invoicenumber");

        Map<String, String> data1 = new InvoiceApi().approveReturn(id, invoiceId, invoicenumber);
        Assert.assertNotNull(data1);

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);
        scenario.log("The invoice number is " + scenarioContext.getInvoicenumberValue());
        creditNotePage.clickCreditButton();
        scenario.log("clicked Credit button");
    }

    @Then("User return 2nd item")
    public void createsReturnSecondItem() throws InterruptedException {
        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());

        String invoiceId = scenarioContext.getInvoiceID();
        String invoicenumber = scenarioContext.getInvoicenumberValue();
        // invoicenumberValue = invoicenumber;

        scenarioContext.setInvoicenumberValue(invoicenumber);
        creditNotePage.returnItem(invoicenumber,"2");

        String id = new DbExecutor().matInventoryId(invoicenumber);
        Assert.assertNotNull(id);


        Map<String, String> data1 = new InvoiceApi().approveReturn(id, invoiceId, invoicenumber);
        Assert.assertNotNull(data1);

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);
        scenario.log("The invoice number is " + scenarioContext.getInvoicenumberValue());
        creditNotePage.clickCreditButton();
        scenario.log("clicked Credit button");
    }



    @Then("User verifies the invoice by entering the date")
    public void userVerifiesTheInvoiceByEnteringTheDate() {
        scenario.log("entering the date");
        creditNotePage.enterDateAndClickSearch();
        Assert.assertTrue(creditNotePage.verifyInvoiceNumber(scenarioContext.getInvoicenumberValue()));
    }

    @Then("User click on Create Note button")
    public void userClickOnCreateNoteButton() {
        scenario.log("enters the invoice number " + scenarioContext.getInvoicenumberValue()
                + " and click on credit note button");
        creditNotePage.enterAndClickCreditNote(scenarioContext.getInvoicenumberValue());

        Assert.assertTrue(true);
    }

    @Then("User click on save button")
    public void userClickOnSaveButton() throws InterruptedException {
        scenario.log(
                "verifying the credit note and clicking on save button " + scenarioContext.getInvoicenumberValue());
        Assert.assertTrue(creditNotePage.verifyCreditNoteAndSave(scenarioContext.getInvoicenumberValue(), scenario));
    }

    @Then("User approves the credit note")
    public void UserApprovesCreditNote()
    {
        //creditNotePage.verifingCreditNoteAlertPopUp();
        creditNotePage.approveCreditNoteButton(scenarioContext);
    }

    @Then("User rejects credit note")
    public void UserRejectsCreditNote()
    {
        //creditNotePage.verifingCreditNoteAlertPopUp();
        creditNotePage.rejectCreditNoteButton(scenarioContext);
    }


    @Then("User click on Create Note button for CN")
    public void userClickOnCreateNoteButtonForCN() throws InterruptedException {

        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());
        new InvoiceApi().addInventory();
        // Map<String, String> orderNo = new InvoiceApi().noCreditLock();
        Map<String, String> orderNo = new InvoiceApi().noCreditLockOrderMultipleQty();
        String orderId = orderNo.get("orderId");
        String orderNumber = orderNo.get("orderNo");
        Assert.assertNotNull(orderNo);

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, orderNumber);
        Assert.assertNotNull(invoiceData);

        Map<String, String> returnData = new InvoiceApi().getInvoiceDetails(invoiceData.get("invoiceId"));
        Assert.assertNotNull(returnData);

        String invoiceId = returnData.get("invoiceId");
        String invoicenumber = returnData.get("invoicenumber");
        // invoicenumberValue = invoicenumber;

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);

        creditNotePage.clickCreditButton();
        scenario.log("clicking on credit button");

    }

    @And("User click enters the invoice number and chooses the items from popup")
    public void userClickEntersTheInvoiceNumberAndChoosesTheItemsFromPopup() throws InterruptedException {
        scenario.log("entering the invoice number and choosing th item from drop down "
                + scenarioContext.getInvoicenumberValue());
        creditNotePage.chooseItemFromPopup(scenarioContext.getInvoicenumberValue());
    }

    @Then("User enters the Credit invoice number, comments, Updated the amount and click save button")
    public void userEntersTheCreditInvoiceNumberCommentsDifferenceAmountAncClickSaveButton()
            throws InterruptedException {
        // creditNotePage.verifyDiffAmount();
        creditNotePage.enterUpdatedAmt(scenarioContext,"1");
    }

    @Then("User enters the Credit invoice number, comments, Updated the amount for 2 items and click save button")
    public void userEntersTheCreditInvoiceNumberCommentsDifferenceAmountFor2ItemsAncClickSaveButton()
            throws InterruptedException {
        // creditNotePage.verifyDiffAmount();
        creditNotePage.enterUpdatedAmt(scenarioContext,"2");
    }

    @Then("User click on save button in CreateCN")
    public void userClickOnSaveButtonInCreateCN() {
        Assert.assertTrue(creditNotePage.clickSaveButton());
    }

    @Then("User verifies the popup message")
    public void userVerifiesThePopupMessage() {
        scenario.log("Verifying the popup msg");
        Assert.assertTrue(creditNotePage.verifyPopUpMessage());
    }

    @Then("User click on View button and verify the E Invoice DropDown")
    public void userClickOnViewButton() {
        scenario.log("verify the creditNo " + scenarioContext.getCreditNo() + " and click on view button");
        Assert.assertTrue(creditNotePage.clickViewButton(scenarioContext.getCreditNo()));
    }

    @And("User enters the Credit Note Invoice Number in Item return")
    public void userEntersTheCreditNoteInvoiceNumberInItemReturn() {
        Map<String, String> data = new DbExecutor().fetchCreditNoteNumberAndDate();
        Assert.assertNotNull(data);
        // creditNo = data.get("invoiceNo");
        scenarioContext.setCreditNo(data.get("invoiceNo"));
        scenario.log("The Credit Note Data is " + scenarioContext.getCreditNo() + " " + data.get("invoiceDate"));
        creditNotePage.enterInvoiceNumber(data.get("invoiceDate"), scenarioContext.getCreditNo());

    }

    @Then("User verifies the Credit Note Invoice Number in Return item")
    public void userVerifiesTheCreditNoteInvoiceNumberInReturnItem() throws InterruptedException {
        scenario.log("verify the credit note for invoice " + scenarioContext.getCreditNo() + " and click save button");
        Assert.assertTrue(creditNotePage.verifyCreditNoteAndSave(scenarioContext.getCreditNo(), scenario));
    }

    @Then("User navigate to Create Note button for CN")
    public void userNavigateToCreateNoteButtonForCN() {
        creditNotePage.goTo(
                "http://192.168.1.136:8080/kstage/webapp_kb/templates/invoice/sales-order-kar/credit_note/invoiceinq_creditnote.html");

    }

    @Then("User click on Create Note button for CN to verifyFinancialYear validation")
    public void userClickOnCreateNoteButtonForCNToVerifyFinancialYear() throws InterruptedException {

        Assert.assertTrue(creditNotePage.verifyCreditNoteButton());
        new InvoiceApi().addInventory();
        // Map<String, String> orderNo = new InvoiceApi().noCreditLock();
        Map<String, String> orderNo = new InvoiceApi().noCreditLockOrderMultipleQty();
        String orderId = orderNo.get("orderId");
        String orderNumber = orderNo.get("orderNo");
        Assert.assertNotNull(orderNo);

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, orderNumber);
        Assert.assertNotNull(invoiceData);


        dbExecutor.updateInvoiceDate(LocalDate.now().minusMonths(6)+" "+new RestResource().currentLocalTime().toString(),invoiceData.get("invoiceNumber"));


        Map<String, String> returnData = new InvoiceApi().getInvoiceDetails(invoiceData.get("invoiceId"));
        Assert.assertNotNull(returnData);

        String invoiceId = returnData.get("invoiceId");
        String invoicenumber = returnData.get("invoicenumber");
        // invoicenumberValue = invoicenumber;

        // invoicenumberValue = invoicenumber;
        scenarioContext.setInvoicenumberValue(invoicenumber);

        creditNotePage.clickCreditButton();
        scenario.log("clicking on credit button");

    }

    @And("User click enters the invoice number and verifies the Time Limit Exceed for invoice for creditnote creation")
    public void userClickEntersTheInvoiceNumberAndLimitExceedforinvoiceforcreditnotecreation() throws InterruptedException {
        scenario.log("entering the invoice number and choosing th item from drop down "
                + scenarioContext.getInvoicenumberValue());
        creditNotePage.verifyInvoiceTimeLimitExceededForCreditNoteCreation(scenarioContext.getInvoicenumberValue());
    }


    @Then("User enters the Credit invoice number, comments, Updated the amount  {string}")
    public void userEntersTheCreditInvoiceNumberCommentsUpdatedTheAmount(String amt) throws InterruptedException {
        Assert.assertTrue(creditNotePage.verifyDifferentAmtTextbox(amt));
    }
}
