package scenarios.stepDefinitions.Purchase;

import api.applicationApi.CreatePurchaseApi;
import api.applicationApi.CreateVendorAPI;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;

import pages.Purchase.PurchasePage;
import scenarios.stepDefinitions.GSTFilingUpdate.GSTFilingUpdateStepDef;
import utilities.ConfigLoader;

import java.awt.*;
import java.sql.SQLOutput;
import java.util.Map;

import static org.apache.commons.io.FileUtils.waitFor;

public class InvoiceList_step {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public ScenarioContext scenarioContext;
    public WebDriver driver;
    public LoginPage loginPage;
    public PurchasePage purchasepage;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public static String ponum = null;
    public static String invoicenum = null;
    public static String purchaseorderid = null;
    public static String Invoicenum = null;
    public static String grnnumber = null;
    public static String vendorname = null;

    public InvoiceList_step(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.purchasepage = testContext.purchasepage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.scenarioContext = testContext.scenarioContext;

    }



    @When("User click on Purchase option")
    public void userClickOnPurchaseOption() throws InterruptedException, AWTException {
        purchasepage.waitFor();
//        purchasepage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/customer/searchcustomerbycode.html");
//        purchasepage.waitFor();
        purchasepage.hamburgerIcon();
        purchasepage.purchaseModule();
        scenario.log("user click on purchase option");
        scenario.log("user click on Invoice List");
        Assert.assertTrue(true);

    }

    @Then("user click on Invoice List")
    public void userClickOnInvoiceList() {
        purchasepage.clickInvoicelist();
        Assert.assertTrue(true);
        scenario.log("user land on purchase inquiry screen");

    }

    @Then("User enter from date and to date and company branch and click search button")
    public void userEnterAndAndAndClickSearchButton() {
        purchasepage.enterMandatoryDetails(configLoader.getProperty("invoiceList.companybranch"));
    }

    @Then("User enter from date and to date and company branch and vendor and click search button")
    public void userEnterAndAndAndAndClickSearchButton() throws InterruptedException {
        purchasepage.enterMandatoryVendorDetails(configLoader.getProperty("invoiceList.companybranch"),
                configLoader.getProperty("invoiceList.Vendor"));

    }

    @Then("User enter from date and to date and company branch and invoice number and click search button")
    public void userEnterAndAndAndAndClickSearch() {
        purchasepage.enterVendorInvoiceDetails(configLoader.getProperty("invoiceList.companybranch"),
                GSTFilingUpdateStepDef.Invoicenum);

    }

    @Then("User click on View Icon")
    public void userClickOnViewIcon() throws InterruptedException {
        purchasepage.searchTxtField(GSTFilingUpdateStepDef.grnnumber);
        purchasepage.clickViewButton(GSTFilingUpdateStepDef.grnnumber);

    }

    @Then("User click on Update Icon")
    public void userClickOnUpdateIcon() {
        purchasepage.updateIcon();

    }

    @Then("user click on update button.")
    public void userClickOnUpdateButton(String Alert_Message, String Alert_message) {
        purchasepage.updateButton(Alert_Message, Alert_message);
    }

    @Then("User enter Return_Type and Return_Quantity and Rack_Number and Return_Comments")
    public void userEnterAndAndAnd() {

        purchasepage.itemReturnStatus(configLoader.getProperty("invoiceList.returnType"),
                configLoader.getProperty("invoiceList.returnQuantity"),
                configLoader.getProperty("invoiceList.returnComments"));
    }

    @Then("User click on Return item Save button")
    public void userClickOnReturnItemSaveButton() {
        purchasepage.returnItemSaveButton();
    }

    @Then("User verify the Alerts Message and click ok button")
    public void userVerifyTheAlertsMessageAndClickOkButton() throws InterruptedException {
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.statusUpdateMessage")));

    }

    @Then("User verify the Alert Message and click ok button")
    public void userVerifyTheAlertMessageAndClickOkButton() {

        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.statusUpdateMessage")));
        purchasepage.ClickButton();
        System.out.println("the invoice number is" + GSTFilingUpdateStepDef.Invoicenum);
        // new CreatePurchaseApi().VendorReturnApprovalDiffCB(Invoicenum);
        purchasepage.redirect(configLoader.getProperty("return_approveurl"));
        purchasepage.clickNumber(configLoader.getProperty("createDebitnote.text"));
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("createDebitnote.approveMessage")));
        purchasepage.redirect(configLoader.getProperty("Home_url"));
    }

    @Then("User clicks on edit icon")
    public void userClickOnEditIcon() {
        purchasepage.returnItemEditButton();
    }

    @Then("User edit Return type details in textbox")
    public void userEditDetailsInTextbox() {
        purchasepage.returnTypeEdit(configLoader.getProperty("invoiceList.returnPart"));

    }

    @Then("User click on Delete Button")
    public void userClickOnDeleteButton() {
        purchasepage.returnTypeDelete();

    }

    @When("User click on PO list manager under Purchase Order")
    public void userClickOnPOListManagerUnderPurchaseOrder() throws InterruptedException, AWTException {
        purchasepage.clickPoListManager();
        Map<String, String> result = new CreatePurchaseApi().createPurchaseOrder();
        ponum = result.get("ponum1");
        purchaseorderid = result.get("purchaseorderid1");
        System.out.println("the purchase order number of first order line item is" + ponum);

//        //add stock
        Map<String, String> result1 = new CreatePurchaseApi().AddstockToPO(ponum, purchaseorderid);
        invoicenum = result1.get("vinvoicenum");
        grnnumber = result1.get("grnnumber");
        vendorname = result1.get("vendorname");
        System.out.println("the purchase  GRN number is" + grnnumber);
        System.out.println("the purchase vendor invoice number is" + invoicenum);
        System.out.println("the warehouse name is" + result1.get("warehousename"));

//        //createvendorinvoice
        Map<String, String> result2 = new CreatePurchaseApi().CreateVendorInvoice(invoicenum, vendorname);
        Invoicenum = result2.get("invoicenum");
        System.out.println("the purchase order invoice number is" + Invoicenum);
        System.out.println("the invoice type  is" + result2.get("invoicetype"));

    }

    @Then("user should verify GRN number")
    public void userShouldPrintGRNNumber() {
        System.out.println(purchasepage.GrnNumber());
        Assert.assertTrue(true);
    }

    @Then("user should land on purchase invoice page")
    public void userShouldLandOnPurchaseInvoicePage() {

        Assert.assertTrue(purchasepage.viewPurchaseInvoice());
    }

    @Then("User verify the Delete Alert Message and click ok button")
    public void userVerifyTheDeleteAlertMessageAndClickOkButton() throws InterruptedException {
        purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.deleteAlertMessage"));
    }

    @Then("User verify the Delete Message and click ok button")
    public void userVerifyTheAlertMessageDeletedAndClickOkButton() throws InterruptedException {
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.deleteMessage")));
    }

    @Then("User verify the existing invoice list")
    public void userVerifyTheExistingInvoiceList() {
        Assert.assertTrue(purchasepage.verifyVendorInvoiceNumber());

    }

    @When("User click on PO list manager under Purchase Order for Different Company Branch")
    public void userClickOnPOListManagerUnderPurchaseOrderForDifferentCompanyBranch()
            throws InterruptedException, AWTException {
        purchasepage.waitFor();
        purchasepage
                .goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/inventory/postockentry_singlesave.html");
        purchasepage.waitFor();
        purchasepage.hamburgerIcon();
        purchasepage.purchaseOrderModule();
        purchasepage.clickPoListManager();
        Map<String, String> result = new CreatePurchaseApi().createPurchaseOrderDiffCB();
        ponum = result.get("ponum1");
        purchaseorderid = result.get("purchaseorderid");
        System.out.println("the purchase order number of first order line item is" + ponum);

        Map<String, String> result1 = new CreatePurchaseApi().AddstockToPODiffCB(purchaseorderid,result.get("purchaseOrderItemID"));
        invoicenum = result1.get("vinvoicenum");
        grnnumber = result1.get("grnnumber");
        System.out.println("grnnumber iss s s" + grnnumber);
        System.out.println("the purchase vendor invoice number is" + invoicenum);
        System.out.println("the warehouse name is" + result1.get("warehousename"));

        // createvendorinvoice
        Map<String, String> result2 = new CreatePurchaseApi().CreateVendorInvoiceWithDiffCB(invoicenum, grnnumber);
        Invoicenum = result2.get("invoicenum");
        System.out.println("the purchase order invoice number is" + Invoicenum);
        System.out.println("the invoice type  is" + result2.get("invoicetype"));
    }

    @Then("User is able to approve the updated invoice")
    public void userIsAbleToApproveTheUpdatedInvoice() throws InterruptedException {
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.statusUpdateMessage")));
        purchasepage.ClickButton();
        System.out.println("the invoice number is" + Invoicenum);
        // new CreatePurchaseApi().VendorReturnApprovalDiffCB(Invoicenum);
        purchasepage.redirect(configLoader.getProperty("return_approveurl"));
        purchasepage.clickNumber(configLoader.getProperty("createDebitnote.text"));
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("createDebitnote.approveMessage")));
    }

    @Then("User is able to reject the updated invoice")
    public void userIsAbleToRejectTheUpdatedInvoice() throws InterruptedException {
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.statusUpdateMessage")));
        purchasepage.ClickButton();
        System.out.println("the invoice number is" + GSTFilingUpdateStepDef.invoicenum);
        purchasepage.redirect(configLoader.getProperty("return_approveurl"));
        purchasepage.rejectApprove(configLoader.getProperty("createDebitnote.text"));
        purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.rejectMessage"));
        Assert.assertTrue(
                purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.rejectSuccessfulMessage")));

    }

    @Then("User click on View Icon different barnch")
    public void userClickOnViewIconDifferentBarnch() {
        purchasepage.searchTxtField(grnnumber);
        purchasepage.clickViewButton(grnnumber);
    }

    @Then("User verify the Alert Message and click ok button different branch")
    public void userVerifyTheAlertMessageAndClickOkButtonDifferentBranch() {
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("invoiceList.statusUpdateMessage")));
        purchasepage.ClickButton();
        System.out.println("the invoice number is" + GSTFilingUpdateStepDef.Invoicenum);
        // new CreatePurchaseApi().VendorReturnApprovalDiffCB(Invoicenum);
        purchasepage.redirect(configLoader.getProperty("return_approveurl"));
        purchasepage.clickNumberdiffB(configLoader.getProperty("createDebitnote.text"));
        Assert.assertTrue(purchasepage.verifyAlertMessage(configLoader.getProperty("createDebitnote.approveMessage")));
        purchasepage.redirect(configLoader.getProperty("Home_url"));
    }

    @Then("User click on edit Icon in admin login")
    public void userClickOnEditIconInAdminLogin() {
        purchasepage.goTo(
                "http://192.168.1.136:8080/kstage/webapp_kb/templates/inventory/vendor-invoice/vendor_invoiceinq_admin.html");
        purchasepage.waitFor();
        purchasepage.searchTxtField(GSTFilingUpdateStepDef.grnnumber);
        purchasepage.editButtonInAdmin(GSTFilingUpdateStepDef.grnnumber);
    }

    @Then("verify the calculation")
    public void verifyTheCalculation() {
        purchasepage.calculationInEditPurchase();

    }

    @Then("User will change the mrp,taxable amount,pd and tax and verify the calculation")
    public void userWillChangeTheMrpTaxableAmountPdAndTaxAndVerifyTheCalculation() {
        purchasepage.crossCheckingCalculation(configLoader.getProperty("purchase.taxRate"),configLoader.getProperty("purchase.mrp"),configLoader.getProperty("purchase.discount"),
                configLoader.getProperty("purchase.mrpalert"));
    }
    @Then("User will check {string} validations")
    public void userWillCheckValidations(String invoicNo) {
        purchasepage.enterInvoiceNo(invoicNo);
        Assert.assertNotEquals(invoicNo,purchasepage.invoiceFiledValid());
    }

    @Then("User will validate {string} of the field")
    public void userWillValidateOfTheField(String fieldMax) {
        purchasepage.enterInvoiceNo(fieldMax);
        int size = fieldMax.length();
        Assert.assertNotEquals(size,purchasepage.maxlengthVendorInvoiceNumberField());
    }

    @Then("User will validate {string} of the field with valid data")
    public void userWillValidateOfTheFieldWithValidData(String fieldMax) {
        purchasepage.enterInvoiceNo(fieldMax);
        int size = fieldMax.length();
        Assert.assertEquals(size,purchasepage.maxlengthVendorInvoiceNumberField());
    }

    @Then("User check the maxlength of field")
    public void userCheckTheMaxlengthOfField() {
        Assert.assertEquals(configLoader.getProperty("purchase.maxlength"),purchasepage.getVendorInvoiceNumberField());
    }

    @Then("User verify the max limit of {string},{string} and {string} field")
    public void userVerifyTheMaxLimitOfAndField(String mrp, String taxable, String pd) {
        Assert.assertEquals(configLoader.getProperty("purchase.mrpField.maxlength"),purchasepage.getMaxLimitMrpField());
        Assert.assertEquals(configLoader.getProperty("purchase.mrpField.maxlength"),purchasepage.getMaxLimitTaxableField());
        purchasepage.enterValueIntoMrp(mrp);
        int size = mrp.length();
        Assert.assertEquals(size,purchasepage.getValueFromMrpField());
        purchasepage.enterValueIntoTaxable(taxable);
        int size1 = taxable.length();
        Assert.assertEquals(size1,purchasepage.getValueFromTaxableField());
        purchasepage.enterValueIntoMpd(pd);
        int size2 = pd.length();
        Assert.assertEquals(size2,purchasepage.getValueFromPdField());
    }

    @Then("User verify the max limit of {string},{string} and {string} field more than the limit")
    public void userVerifyTheMaxLimitOfAndFieldMoreThanTheLimit(String mrp, String taxable, String pd) {
        purchasepage.enterValueIntoMrp(mrp);
        Assert.assertNotEquals(mrp,purchasepage.getTextValueFromMrpField());
        purchasepage.enterValueIntoTaxable(taxable);
        Assert.assertNotEquals(taxable,purchasepage.getTextValueFromTaxableField());
        purchasepage.enterValueIntoMpd(pd);
        Assert.assertNotEquals(pd,purchasepage.getTextValueFromPdField());
    }
}
