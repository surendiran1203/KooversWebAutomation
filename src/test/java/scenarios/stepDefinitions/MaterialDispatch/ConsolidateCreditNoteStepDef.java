package scenarios.stepDefinitions.MaterialDispatch;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Invoice.CGST_SGST;
import pages.Material_Dispatch.ConsolidatedCreditNotePage;
import pages.Material_Dispatch.CreditNotePage;
import pages.Material_Dispatch.DispatchDetailspage;

import utilities.ConfigLoader;

import java.util.Map;

import static pages.Material_Dispatch.ConsolidatedCreditNotePage.creditNoteValue;

public class ConsolidateCreditNoteStepDef {
    public ConsolidatedCreditNotePage consolidatedCreditNotePage;
    public CreditNotePage creditNotePage;

    public DispatchDetailspage dispatchDetailspage;
    public CGST_SGST cgst;
    public ConfigLoader configLoader;
    public Scenario scenario;
    public DataProvider dataProvider;
    public ScenarioContext scenarioContext;

    public ConsolidateCreditNoteStepDef(TestContext context) {
        this.consolidatedCreditNotePage = context.consolidatedCreditNotePage;
        this.creditNotePage = context.creditNotePage;
        this.dispatchDetailspage = context.dispatchDetailspage;
        this.cgst = context.cgst;
        this.configLoader = context.configLoader;
        this.scenario = context.scenario;
        this.dataProvider = context.dataProvider;
        this.scenarioContext = context.scenarioContext;
    }

    @Then("User click on Consolidated Credit note")
    public void userClickOnConsolidatedCreditNote() throws InterruptedException {

        dispatchDetailspage.Hamburger_icon();
        Assert.assertTrue(dispatchDetailspage.verifyDispatchBtton());
        dispatchDetailspage.clickMaterialDispatch();
        consolidatedCreditNotePage.clickConsolidatedCreditButton();
        scenario.log("consolidated invoice is clicked");
    }

    @And("User click on view Credit Note")
    public void userClickOnViewCreditNote() throws InterruptedException {
        scenario.log("clicking on view button of invoice " + scenarioContext.getInvoicenumberValue());

        consolidatedCreditNotePage.clickViewCreditNote(scenarioContext.getInvoicenumberValue());
    }

    @And("User click on view Credit Note icon")
    public void userClickOnViewCreditNoteIcon() throws InterruptedException {
        scenario.log("clicking on view button of invoice " + scenarioContext.getInvoicenumberValue());

        consolidatedCreditNotePage.clickViewCreditNoteButton(scenarioContext.getInvoicenumberValue());
    }

    @And("User click on view Credit Note item")
    public void userClickOnViewCreditNoteitem() throws InterruptedException {
        scenario.log("clicking on view button of invoice " + scenarioContext.getInvoicenumberValue());
        Assert.assertTrue(
                consolidatedCreditNotePage.getCreditNumber(scenarioContext.getInvoicenumberValue(), scenarioContext));

        consolidatedCreditNotePage.clickViewCreditNote(creditNoteValue);
    }

    @Then("User verify the Credit Note")
    public void userVerifyTheCreditNote() {
        scenario.log("verifying the invoice number");
        consolidatedCreditNotePage.verifyInvoiceNumber();
    }

    @Then("User verify the Credit Note and TOD amount")
    public void userVerifyTheCreditNoteAndTODAmount() {
        scenario.log("verifying the invoice number");
        consolidatedCreditNotePage.verifyInvoiceNumber();
        scenario.log("The Mrp amount is " + scenarioContext.getInvoiceMrpAmount());
        double todAmt = consolidatedCreditNotePage
                .calculatePercentage(Double.parseDouble(scenarioContext.getInvoiceMrpAmount()), 5);
        consolidatedCreditNotePage.verifyTodAmount(todAmt);
    }

    @Then("User click on print button and verify the Credit note")
    public void userClickOnPrintButtonAndVerifyTheCreditNote() throws InterruptedException {
        scenario.log("verifying the printing button");
        Assert.assertTrue(consolidatedCreditNotePage
                .clickAndVerifyPrint(ConsolidatedCreditNotePage.PRINT_OPTIONS.ITEMIZED_PRINT));
    }

    @Then("User click on print button and verify the value note")
    public void userClickOnPrintButtonAndVerifyTheValueNote() throws InterruptedException {
        scenario.log("verifying the printing button");
        Assert.assertTrue(
                consolidatedCreditNotePage.clickAndVerifyPrint(ConsolidatedCreditNotePage.PRINT_OPTIONS.VALUE_PRINT));
    }

    @Then("User click on cancel invoice button in credit note")
    public void userClickOnCancelInvoiceButtonInCreditNote() {
        scenario.log("clicking on cancel button");
        consolidatedCreditNotePage.clickCancelInvoiceButton();
    }

    @And("User click edits Credit Note")
    public void userClickOnEditCreditNote() {
        scenario.log("clicking on edit button");
        consolidatedCreditNotePage.editCreditNote();
    }

    @And("User click on Create Note CN button and click on CGST")
    public void userClickOnCreateNoteCNButtonAndClickOnCGST() {
        creditNotePage.clickCreateCN_CGST();
        scenario.log("clicked Create Note CN button and CGST  button");
    }

    @Then("User enters the fromDate, toDate, companyBranch, creditNote and click search button")
    public void userEntersTheFromDateToDateCompanyBranchCreditNoteAndClickSearchButton() {

        scenarioContext.setCreditNumber(new DbExecutor().fetchCreditNoteNumber());
        Assert.assertNotNull(scenarioContext.getCreditNumber());
        scenario.log("entering the details like " + scenarioContext.getCreditNumber());
        consolidatedCreditNotePage.enterDetails(scenarioContext.getCreditNumber());
    }

    @Then("User verifies the Creditnote data")
    public void userVerifiesTheCreditnoteData() {
        scenario.log("verifying the credit number");
        Assert.assertTrue(consolidatedCreditNotePage.verifyCreditNumber(scenarioContext.getCreditNumber()));
    }

    @Then("User click on Consolidated Credit note Button")
    public void userClickOnConsolidatedCreditNoteButton() {
        consolidatedCreditNotePage.clickConsolidatedCreditButton();
    }

    @Then("Verifies the result  for Invoice Status in ConsolidatedCredit sheet")
    public void verifiesTheResultForInvoiceStatusInConsolidatedCreditSheet() {
        scenario.log("verifying the invoice status");
        Assert.assertTrue(
                consolidatedCreditNotePage.verifyInvoiceStatus(configLoader.getProperty("CREDIT_NOTE.STATUS.OPEN")));
    }

    @And("User enters the Credit Number {string}")
    public void userEntersTheCreditNumber(String number) {
        scenario.log("searching for credit number " + number);
        consolidatedCreditNotePage.enterSearchTextBox(number);
    }

    @Then("Verifies the result  for Credit number {string}")
    public void verifiesTheResultForCreditNumber(String number) {

        Assert.assertTrue(consolidatedCreditNotePage.verifyCreditNumber(number));
        scenario.log("verifying the result");
    }

    @And("User enters the CustomerName in ConsolidatedCredit sheet")
    public void userEntersTheCustomerNameInConsolidatedCreditSheet() {
        scenario.log("entering the customer name " + dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME-ID"));
        consolidatedCreditNotePage.enterSearchTextBox(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME-ID"));
    }

    @And("User enters the InvoiceStatus in ConsolidatedCredit sheet")
    public void userEntersTheInvoiceStatusInConsolidatedCreditSheet() {
        consolidatedCreditNotePage.enterSearchTextBox(configLoader.getProperty("CREDIT_NOTE.STATUS.OPEN"));
    }

    @And("User search for Credit number")
    public void userSearchForCreditNumber() {

        scenarioContext.setCreditNumber(new DbExecutor().fetchCreditNoteNumber());
        Assert.assertNotNull(scenarioContext.getCreditNumber());
        consolidatedCreditNotePage.enterCreditNoteNumber(scenarioContext.getCreditNumber());
    }

    @And("User click on Get Approval for Margin Lock")
    public void userClickOnGetApprovalForMarginLock() {
        consolidatedCreditNotePage.getApprovalForMarginLock();
        scenario.log("Clicking on Margin Lock Button");
    }

    @And("User enters the customer name and click search button for > Credit Lock > Consolidated invoice")
    public void userEntersTheCustomerNameAndClickSearchButtonForConsolidatedInvoice() throws InterruptedException {
        scenario.log(
                "searching the customer name and clicking " + dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        cgst.searchIGSTCustomer(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));

    }

    @And("User enters the customer name and click search button > Credit Lock > Considered invoice")
    public void userEntersTheCustomerNameAndClickSearchButtonConsideredInvoice() throws InterruptedException {
        cgst.searchIGSTCustomer(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name " + dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount")
    public void userEntersTheQtyAndAdditionalDiscount() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        System.out.println("*********************ss666666");
        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1 uuuu");
        consolidatedCreditNotePage.verifyTotalAmount_CGST("4", ConsolidatedCreditNotePage.UserType.NORNAL, false, 1,scenarioContext);

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount for Stock Entry ref")
    public void userEntersTheQtyAndAdditionalDiscountForStockEntryRef() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        cgst.enterStockItemQtyForConsolidateInvoice(scenarioContext.getRackNumber(), "1",scenarioContext);
        scenario.log("Entering the qty 1");
        consolidatedCreditNotePage.verifyTotalAmount_CGST("4", ConsolidatedCreditNotePage.UserType.NORNAL, false, 1,scenarioContext);

    }

    @And("User enters the multiple Qty ,Additional Discount and verifies the amount")
    public void userEntersTheMultipleQtyAndAdditionalDiscount() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        cgst.enterItemQtyForConsolidateInvoice("10",scenarioContext);
        scenario.log("Entering the qty 1");
        consolidatedCreditNotePage.verifyTotalAmount_CGST("4", ConsolidatedCreditNotePage.UserType.NORNAL, false, 10,scenarioContext);

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user")
    public void userEntersTheQtyAndAdditionalDiscount_KooversBranchType_User() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1");
        consolidatedCreditNotePage.verifyTotalAmount_CGST("4", ConsolidatedCreditNotePage.UserType.KOOVER_BRANCH, false,
                1,scenarioContext);

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user > IGST")
    public void userEntersTheQtyAndAdditionalDiscount_KooversBranchType_User_IGST() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1");
//        consolidatedCreditNotePage.verifyTotalAmount_IGST("4", ConsolidatedCreditNotePage.UserType.KOOVER_BRANCH, false,
//                1,scenarioContext);

    }

    @And("User pre populated Qty in Add Stock popup")
    public void userPrePopulatedQtyInAddStockPopup() throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        Assert.assertTrue(cgst.verifyPrePopulatedQtyInAddStock("SU-1402", scenario));
        Assert.assertTrue(cgst.verifyPrePopulatedQtyInAddStock("F002H23003", scenario));
        scenario.log("Entering the qty 1");

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount > Koovers Branch Type user > multiple order items")
    public void userEntersTheQtyAndAdditionalDiscount_KooversBranchType_User_multipleorder_item()
            throws InterruptedException {
        cgst.ChooseOrderByOrderId(scenarioContext.getOrderId());
        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1");
        consolidatedCreditNotePage.verifyTotalAmount_CGST("4", ConsolidatedCreditNotePage.UserType.KOOVER_BRANCH, false,
                1,scenarioContext);

    }

    @And("User modifies the default discount and verifies the alert message")
    public void userModifiesTheDefaultDiscountAndVerifiesTheAlertMessage() throws InterruptedException {
        consolidatedCreditNotePage.modifyDefaultDiscount();
        scenario.log("Modifying the default discount");
    }

    @And("User enters the Qty ,Additional Discount and verifies the amount > IGST")
    public void userEntersTheQtyAndAdditionalDiscount_IGST() throws InterruptedException {

        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1");
        consolidatedCreditNotePage.verifyTotalAmount_IGST("4", ConsolidatedCreditNotePage.UserType.NORNAL, false,
                scenarioContext);

    }

    @And("User enters the Qty ,Additional Discount and verifies the amount > IGST > Koovers branch user type")
    public void userEntersTheQtyAndAdditionalDiscount_IGST_Koover_Branch() throws InterruptedException {

        cgst.enterItemQtyForConsolidateInvoice("1",scenarioContext);
        scenario.log("Entering the qty 1");

        consolidatedCreditNotePage.verifyTotalAmount_IGST("4", ConsolidatedCreditNotePage.UserType.KOOVER_BRANCH, false,
                scenarioContext);

    }

    @Then("User select another brand and amount from DropDown and verifies the amount")
    public void userSelectAnotherBrandandAmountFromDropDownAndVerifiesTheAmount() throws InterruptedException {

        new InvoiceApi().addBS6_EnginOil_Inventory();
        consolidatedCreditNotePage.selectAmountFromDropDown();

    }

    @Then("User searches for margin lock part code")
    public void userSearchesForMarginLockPartCode() throws InterruptedException {

        new InvoiceApi().add_Swich_Inventory_MarginLock_CGST();
        consolidatedCreditNotePage.searchPartCode(configLoader.getProperty("CGST_IGST.MARGIN_LOCK.PART_CODE"));

    }

    @Then("User searches for margin lock prat code > CGST and IGST")
    public void userSearchesForMarginLockPartCodeIn_CGST_IGST() throws InterruptedException {

        new InvoiceApi().add_Swich_Inventory_MarginLock_IGST();
        consolidatedCreditNotePage.searchPartCode_CGST_IGST("7E0905865");
    }

    @Then("User wrong part code and verifies the message")
    public void userSWrongPartCodeAndVerifiesTheMessage() throws InterruptedException {

        Assert.assertTrue(consolidatedCreditNotePage.enterWrongPartCode("088808406"));

    }

    @Then("User click chooses save link form Action Drop Down")
    public void userClickChoosesFormActionDropDown() throws InterruptedException {
        consolidatedCreditNotePage.clickSaveFromActionDropDown();

    }

    @Then("User click chooses save > override save link form Action Drop Down")
    public void userClickChoosesFormActionDropDown_CGST() throws InterruptedException {
        consolidatedCreditNotePage.clickSaveFromActionDropDownWithOverride();
    }

    @And("User creates a new order")
    public void userCreatesANewOrder() {
        Assert.assertNotNull(new InvoiceApi()
                .createNoCreditLock_BS6_EnginOil_PartsOrder(scenarioContext.getCgstNoCreditLockCustomer())
                .get("orderId"));

    }

    @And("User selected the chosen item from the list")
    public void userSelectedTheChoosenItemFromTheList() {
        Assert.assertTrue(consolidatedCreditNotePage.uncheckTheSelectedItem(scenarioContext.getOrderNo()));
    }

    @Then("User verifies the stock deduction")
    public void userVerifiesTheStockDeduction() {
        Map<String, String> data = new DbExecutor().verifyStockWareHouseData(scenarioContext.getInvoicenumberValue());
        Assert.assertNotNull(data.get("issueWareHouseId"));
        Assert.assertNotNull(data.get("issueWareHouseName"));
    }

    @And("User select credit as payment")
    public void userSelectCreditAsPayment() {
        cgst.setCreditPaymentType();
    }

    @And("User select cash as payment")
    public void userSelectCashAsPayment() {
        cgst.setCodPaymentType();
    }
}
