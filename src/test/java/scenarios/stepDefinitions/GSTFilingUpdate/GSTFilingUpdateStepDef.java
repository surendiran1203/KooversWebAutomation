package scenarios.stepDefinitions.GSTFilingUpdate;

import api.applicationApi.*;
import context.ScenarioContext;
import context.TestContext;
import factory.DriverFactory;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import pages.GSTFilingUpdate.GSTFilingUpdatePage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.util.ArrayList;
import java.util.Map;

public class GSTFilingUpdateStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public GSTFilingUpdatePage gstfilingupdatePage;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    public CredsLoader credsLoader;
    public static String ponum = null;
    public static String invoicenum = null;
    public static String purchaseorderid = null;
    public static String grnnumber = null;
    public static String Invoicenum = null;
    public static String grn = null;
    public static String vendorInvoicenum = null;
    public static String vendorInvoicenumApproval = null;
    public static String orderId = null;
    public static String orderNo = null;
    public static String salesInvoiceNumber = null;
    public static String refInvoiceNum = null;
    public static String invoiceNum = null;
    public static String cname = null;
    public static String cid = null;
    public static String regioncode = null;

    public GSTFilingUpdateStepDef(TestContext testContext) {
        this.credsLoader = testContext.credsLoader;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.gstfilingupdatePage = testContext.gstfilingupdatePage;
        this.scenario = testContext.scenario;
        this.scenarioContext = testContext.scenarioContext;
    }

    @Given("Log In to DMS account")
    public void logInToDMSAccount() {
        scenario.log("user into login page.");
        gstfilingupdatePage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        gstfilingupdatePage.loginToApplication(credsLoader.getProperty("dms_accountusername"),
                credsLoader.getProperty("dms_accountpwd"), credsLoader.getProperty("dms_accountcode"));
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.goTo(configLoader.getProperty("karadminurl"));
        gstfilingupdatePage.waitFor();
    }

    @Then("User will click on GST filing update and update GST filing status module")
    public void userWillClickOnGSTFilingUpdateAndUpdateGSTFilingStatusModule() {
        gstfilingupdatePage.clickOnGSTModule();
    }

    @Then("User will enter the from and to date")
    public void userWillEnterTheFromAndToDate() {

    }

    @Then("User will Select branch and type")
    public void userWillSelectBranchAndType() {
        gstfilingupdatePage.selectingBranchAndType(configLoader.getProperty("gstfiling.companubranch"),
                configLoader.getProperty("gstfilingststatus.GRNtype"));
    }

    @Then("User will click on update filing status button")
    public void userWillClickOnUpdateFilingStatusButton() {
        gstfilingupdatePage.clickOnUpdateStatusBtn(configLoader.getProperty("gstfilingupdate.alert"));

    }

    @Then("User will verify that edit button is displaying")
    public void userWillVerifyThatEditButtonIsDisplaying() {

        gstfilingupdatePage.editBtnlockIsDisplayed();
    }

    @Then("User will go gst unlock page")
    public void userWillGoGstUnlockPage() {
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.goTo(configLoader.getProperty("gstfilingunlockurl"));
    }

    @Then("User will verify that edit button for the unlock")
    public void userWillVerifyThatEditButtonForTheUnlock() {
        gstfilingupdatePage.editBtnunlockIsDisplayed();
    }

    @Then("User will grn enquiry")
    public void userWillGrnEnquiry() {
        gstfilingupdatePage.waitFor();
        Map<String, String> result = new GRNCreationApi().createPurchaseOrder();
        ponum = result.get("ponum");
        purchaseorderid = result.get("purchaseorderid");

        scenario.log("the purchase order number of first order line item is" + ponum);
        Map<String, String> result1 = new GRNCreationApi().AddstockToPO(purchaseorderid,result.get("purchaseOrderItemID"));
        invoicenum = result1.get("vinvoicenum");
        grnnumber = result1.get("grnnumber");
        scenario.log("the purchase vendor invoice number is" + invoicenum);
        scenario.log("the grn number is" + grnnumber);
        Map<String, String> result2 = new GRNCreationApi().CreateVendorInvoice(invoicenum, grnnumber);
        Invoicenum = result2.get("invoicenum");
        grn = result2.get("grnnumber");
        scenario.log("the purchase order grn number is" + grn);
        scenario.log("the purchase order invoice number is" + Invoicenum);
        scenario.log("the invoice type  is" + result2.get("invoicetype"));

    }

    @Then("User will search grnNumber and will click on search button")
    public void userWillSearchGrnNumberAndWillClickOnSearchButton() {
        gstfilingupdatePage.grnSearchInStockEntry(grnnumber);
    }

    @Then("User enter grn number")
    public void userEnterGrnNumber() {
        gstfilingupdatePage.enterGRNNo(grnnumber);
    }

    @Then("User enter vendor invoice number")
    public void userEnterVendorInvoiceNumber() {
        gstfilingupdatePage.enterVendorInvoiceNo(invoicenum);
    }

    @Then("User will search vendor invoice number and will click on search button")
    public void userWillSearchVendorInvoiceNumberAndWillClickOnSearchButton() {

        gstfilingupdatePage.vendorInvoiceSearchInStockEntry(invoicenum);

    }

    @Then("User will Select branch and purchase type")
    public void userWillSelectBranchAndPurchaseType() {
        gstfilingupdatePage.selectingBranchAndType(configLoader.getProperty("gstfiling.companubranch"), "Purchase");
    }

    @Then("User will select company branch and click search button")
    public void userWillSelectCompanyBranchAndClickSearchButton() {
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.goTo(
                "http://192.168.1.136:8080/kstage/webapp_kb/templates/inventory/vendor-invoice/vendor_invoiceinq_admin.html");
        gstfilingupdatePage.selectBranchAndSearchInPurchaseList(configLoader.getProperty("gstfiling.companubranch"));
    }

    @Then("User will verify the edit and delete Button when gst filing is locked")
    public void userWillVerifyTheEditAndDeleteButtonWhenGstFilingIsLocked() {

        gstfilingupdatePage.verifyEditAndDeleteButtonGSTFilingLocked();
    }

    @Then("User will create the stock order")
    public void userWillCreateTheStockOrder() {
        gstfilingupdatePage.waitFor();
        Map<String, String> result = new GRNCreationApi().createPurchaseOrder();
        gstfilingupdatePage.waitFor();
        scenario.log("working");
        ponum = result.get("ponum");
        purchaseorderid = result.get("purchaseorderid");
        scenario.log("the purchase order number of first order line item is" + ponum);
        gstfilingupdatePage.waitFor();
        // add stock
        Map<String, String> result1 = new GRNCreationApi().AddstockToPO(ponum, purchaseorderid);
        gstfilingupdatePage.waitFor();
        invoicenum = result1.get("vinvoicenum");
        grnnumber = result1.get("grnnumber");
        scenario.log("the purchase vendor invoice number is" + invoicenum);
        scenario.log("the grn number is" + grnnumber);
        gstfilingupdatePage.waitFor();
    }

    @Then("User will verify the edit and delete Button when gst filing is unlocked")
    public void userWillVerifyTheEditAndDeleteButtonWhenGstFilingIsUnlocked() {
        gstfilingupdatePage.verifyEditAndDeleteButtonGSTFilingUNLocked();
    }

    @Then("User Will send vendor return request")
    public void userWillSendVendorReturnRequest() {

        Map<String, String> result3 = new GRNCreationApi().vendorReturnRequest(invoicenum);
        vendorInvoicenum = result3.get("vendorInvoiceNum");
        scenario.log("the purchase vendor invoice number is33" + vendorInvoicenum);
        scenario.log("the purchase vendor invoice number is1" + invoicenum);
        scenario.log("the purchase vendor invoice number is2" + Invoicenum);

    }

    @Then("User will do vendor Approval")
    public void userWillDoVendorApproval() {
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.goTo(
                "http://192.168.1.136:8080/kstage/webapp_kb/templates/inventory/vendor-invoice/vendor_return_approve.html");
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.returnApproval(invoicenum, configLoader.getProperty("createDebitnote.approveMessage"));
    }

    @Then("User will search vendor invoice and click on view button")
    public void userWillSearchVendorInvoiceAndClickOnViewButton() {
        gstfilingupdatePage.clickOnViewIcon(invoicenum);
    }

    @Then("User will click on update and will return it")
    public void userWillClickOnUpdateAndWillReturnIt() {
        gstfilingupdatePage.returnDetails(configLoader.getProperty("deliverychallan.itemstatusupdatedmessage"));
    }

    @Then("User will create debit note")
    public void userWillCreateDebitNote() {
        Map<String, String> result = new CreateDebitNoteAPI().createDebitNote(invoicenum);
        vendorInvoicenum = result.get("invoiceNum");
        scenario.log(vendorInvoicenum);
    }

    @Then("User will click on Debit Note Enquiry")
    public void userWillClickOnDebitNoteEnquiry() {

        gstfilingupdatePage.clickOnDebitNoteEnquiry();
    }

    @Then("User will vendor invoice number and verify the edit button")
    public void userWillVendorInvoiceNumberAndVerifyTheEditButton() {

        gstfilingupdatePage.verifyEditPurchaseLock(invoicenum);
    }

    @Then("User will click on view and verifies the cancel button")
    public void userWillClickOnViewAndVerifiesTheCancelButton() {
        gstfilingupdatePage.verifycancelBtn(invoicenum);
    }

    @Then("User will vendor invoice number and verify the edit button after unlocking")
    public void userWillVendorInvoiceNumberAndVerifyTheEditButtonAfterUnlocking() {
        gstfilingupdatePage.verifyEditPurchaseUnLock(invoicenum);

    }

    @Then("User will click on view and verifies the cancel button after unlocking")
    public void userWillClickOnViewAndVerifiesTheCancelButtonAfterUnlocking() {
        gstfilingupdatePage.verifycancelBtnUnlock(invoicenum);

    }

    @Then("User will create sale invoice")
    public void userWillCreateSaleInvoice() {
        Map<String, String> resultCust = new CreateCustomerApi().createKrsvCustomer();
        cname = resultCust.get("customername");
        cid = resultCust.get("customercode");
        regioncode = resultCust.get("customercode");
        scenario.log("the customer name is" + cname);
        scenario.log("the customer id is" + cid);

        Map<String, String> result = new CreateInvoiceAPI().createOrderKvCustomer(cname, cid);
        scenario.log(cname + "  rrr  " + cid);
        orderId = result.get("orderId");
        orderNo = result.get("orderNo");
        scenario.log("orderId is  " + orderId);
        scenario.log("orderNo is  " + orderNo);
        Map<String, String> result1 = new CreateInvoiceAPI().createInvoiceKvCust(cname, regioncode, orderId, orderNo);
        scenario.log("Reslut123 " + result1);
        salesInvoiceNumber = result1.get("invoiceNumber");
        scenario.log("Sales Invoice Number is  " + salesInvoiceNumber);
    }

    @Then("User will Select branch and type as sales")
    public void userWillSelectBranchAndTypeAsSales() {
        gstfilingupdatePage.selectingBranchAndType(configLoader.getProperty("gstfiling.companubranch"), "Sales");

    }

    @Then("User click on Invoice option")
    public void userClickOnInvoiceOption() {
        gstfilingupdatePage.clickOnInvoiceMdl();

    }

    @Then("User will click on consolidate invoice")
    public void userWillClickOnConsolidateInvoice() {
        gstfilingupdatePage.clickOnConsolidateInvoiceList();
    }

    @Then("User will enter invoice number and click on search")
    public void userWillEnterInvoiceNumberAndClickOnSearch() {
        gstfilingupdatePage.enterInvoiceNumber(salesInvoiceNumber);
        gstfilingupdatePage.clickOnSerach();
        gstfilingupdatePage.waitFor();
    }

    @Then("User will verify the edit button in Invoice Inquiry page")
    public void userWillVerifyTheEditButtonInInvoiceInquiryPage() {
        gstfilingupdatePage.verifyEditButtonInvoiceLoked();

    }

    @Then("User will click on view button and verify the cancel button")
    public void userWillClickOnViewButtonAndVerifyTheCancelButton() {
        gstfilingupdatePage.verifyCancelBtnInvoiceLock(salesInvoiceNumber);
    }

    @Then("Log out from DMS account")
    public void logOutFromDMSAccount() {
        gstfilingupdatePage.waitFor();
        gstfilingupdatePage.logoutTheApplication();
        testContext.driver.manage().deleteAllCookies();

    }

    @Then("User opens new window")
    public void userOpensNewWindow() {
        gstfilingupdatePage.openNewWindow();
    }

    @Then("User will verify the edit button in Invoice Inquiry page after unlocking")
    public void userWillVerifyTheEditButtonInInvoiceInquiryPageAfterUnlocking() {
        gstfilingupdatePage.verifyEditButtonInvoiceUnloked();

    }

    @Then("User will click on view button and verify the cancel button after unlocking")
    public void userWillClickOnViewButtonAndVerifyTheCancelButtonAfterUnlocking() {
        gstfilingupdatePage.verifyCancelBtnInvoiceUnlock(salesInvoiceNumber);
    }

    @Then("User will create the credit note")
    public void userWillCreateTheCreditNote() {
        Map<String, String> result = new CreateCreditNoteAPI().createCreditNote(salesInvoiceNumber);
        invoiceNum = result.get("invoiceNum");
        refInvoiceNum = result.get("refInvoiceNum");
        scenario.log("credit note invoice" + invoiceNum);

    }

    @Then("User clicks on Material Dispatch option")
    public void userClicksOnMaterialDispatchOption() {
        gstfilingupdatePage.clickOnMaterialDispatch();
    }

    @Then("User will click on enter dispatch details")
    public void userWillClickOnEnterDispatchDetails() {
        gstfilingupdatePage.clickOnEnterDispatchDetails();
    }

    @Then("User will click on  consolidate credit note")
    public void userWillClickOnConsolidateCreditNote() {
        gstfilingupdatePage.clickOnConsolidateCreditNote();

    }

    @Then("User will enter invoice number in search field")
    public void userWillEnterInvoiceNumberInSearchField() {
        gstfilingupdatePage.searchField(salesInvoiceNumber);

    }

    @Then("User will verify the edit button in Credit Note Inquiry page")
    public void userWillVerifyTheEditButtonInCreditNoteInquiryPage() {
        gstfilingupdatePage.verifyEditButtonInCreditNoteEnquiryPage();

    }

    @Then("User will click on view button and verify the cancel button in credit note page")
    public void userWillClickOnViewButtonAndVerifyTheCancelButtonInCreditNotePage() {
        gstfilingupdatePage.verifyEditButtonInCreditNoteViewPage(salesInvoiceNumber);

    }

    @Then("User will verify the edit button in Credit Note Inquiry page after unlocking")
    public void userWillVerifyTheEditButtonInCreditNoteInquiryPageAfterUnlocking() {
        gstfilingupdatePage.verifyEditButtonInCreditNoteEnquiryPageUnlock();
    }

    @Then("User will click on view button and verify the cancel button after unlocking in credit note page")
    public void userWillClickOnViewButtonAndVerifyTheCancelButtonAfterUnlockingInCreditNotePage() {
        gstfilingupdatePage.verifyEditButtonInCreditNoteViewPageUnlock(salesInvoiceNumber);
    }
}
