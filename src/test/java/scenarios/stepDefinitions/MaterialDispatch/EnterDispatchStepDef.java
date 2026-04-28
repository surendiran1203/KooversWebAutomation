package scenarios.stepDefinitions.MaterialDispatch;

import api.DataProvider;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Invoice.CGST_SGST;
import pages.Invoice.InvoiceSalesAnalystPage;
import pages.Material_Dispatch.DispatchDetailspage;
import pages.Material_Dispatch.NinetyMinDispatch;
import utilities.ConfigLoader;
import utilities.CredsLoader;

public class EnterDispatchStepDef {
    private DispatchDetailspage dispatchDetailspage;
    public CustomerPage customerPage;
    public static String driverName;
    public ConfigLoader configLoader;
    public CGST_SGST cgst;

    public Scenario scenario;
    public NinetyMinDispatch ninetyMinDispatch;
    public ScenarioContext scenarioContext;
    public InvoiceSalesAnalystPage invoiceSalesAnalystPage;

    public EnterDispatchStepDef(TestContext context) {
        this.dispatchDetailspage = context.dispatchDetailspage;
        this.customerPage = context.customerPage;
        this.configLoader = context.configLoader;
        this.scenario = context.scenario;
        this.ninetyMinDispatch = context.ninetyMinDispatch;
        this.scenarioContext = context.scenarioContext;
        this.cgst = context.cgst;
        this.invoiceSalesAnalystPage = context.invoiceSalesAnalystPage;
    }

    @When("User clicks on Material Dispatch")
    public void userClicksOnMaterialDispatch() throws InterruptedException {
        customerPage.waitFor();
        invoiceSalesAnalystPage.goTo(configLoader.getProperty("DASHBOARD-URL"));
        customerPage.waitFor();
        dispatchDetailspage.Hamburger_icon();
        customerPage.waitFor();
        Assert.assertTrue(dispatchDetailspage.verifyDispatchBtton());
        dispatchDetailspage.clickMaterialDispatch();
    }



    @Then("User click on Enter Dispatch Details")
    public void userClickOnEnterDispacthDetails() {
        dispatchDetailspage.clickEnterMaterialDispatch();
    }

    @And("User searches for All Invoice Status")
    public void userSearcehsForAllInvoiceStatus() {
        scenario.log("verifying the All Status");
        dispatchDetailspage.searchForInvoiceStatus("ALL");
    }

    @Then("User verifies the result for All Status")
    public void userVerifiesTheResult() {
        scenario.log("verifying the All Status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatusAllSearch());
    }

    @And("User searches for READY TO DISPATCH Invoice Status")
    public void userSearchesForREADYTODISPATCHInvoiceStatus() {
        scenario.log("verifying the READY TO DISPATCH Invoice Status");
        dispatchDetailspage.searchForInvoiceStatus("READY TO DISPATCH");
    }

    @Then("User verifies the result for Ready To Dispatch Status")
    public void userVerifiesTheResultForReadyToDispactStatus() {
        scenario.log("verifying the READY TO DISPATCH Invoice Status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatusAReadyToDispatchSearch());
    }

    @And("User searches for DISPATCH Invoice Status")
    public void userSearchesForDISPATCHInvoiceStatus() throws InterruptedException {
        dispatchDetailspage.dispatchInvoiceStatus();
        dispatchDetailspage.clickDispatchbutton();
        ninetyMinDispatch.enterRescheduleInNinetyMin(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"), scenarioContext.getId());
        dispatchDetailspage.searchForInvoiceStatus("DISPATCHED");
    }

    @Then("User verifies the result for Dispatched Status")
    public void userVerifiesTheResultForDispatchedStatus() {
        scenario.log("verifying the Dispatched Invoice Status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatus("DISPATCHED",
                configLoader.getProperty("MATERIAL_DISPATCH.SEARCH_DATE")));
    }

    @And("User searches for Delivered Invoice Status")
    public void userSearchesForDeliveredInvoiceStatus() {
        scenario.log("verifying the Delivered Invoice Status");
        dispatchDetailspage.searchForInvoiceStatus("DELIVERED");
    }

    @Then("User verifies the result for Delivered Status")
    public void userVerifiesTheResultForDeliveredStatus() {
        scenario.log("verifying the Delivered Invoice Status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatus("DELIVERED",
                configLoader.getProperty("MATERIAL_DISPATCH.SEARCH_DATE")));
    }

    @And("User searches for Cancelled Invoice Status")
    public void userSearchesForCancelledInvoiceStatus() {

        dispatchDetailspage.searchForInvoiceStatus("CANCELLED");
    }

    @Then("User verifies the result for Cancelled Status")
    public void userVerifiesTheResultForCancelledStatus() {
        scenario.log("verifying the Cancelled Invoice Status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatus("CANCELLED",
                configLoader.getProperty("MATERIAL_DISPATCH.SEARCH_DATE")));
    }

    @Then("User verifies the 90 min invoice result")
    public void userVerifiesThe90minInvoiceResult() {
        // ninetyMinInvoiceNo = new DbExecutor().fetchNinetyMinInvoiceNumber();
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceNumber(scenarioContext.getNinetyMinInvoiceNo()));
    }

    @Then("User verifies the Material Dispatch invoice result")
    public void userVerifiesTheMaterialDispatchInvoiceResult() {
        // ninetyMinInvoiceNo = new DbExecutor().fetchNinetyMinInvoiceNumber();
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceNumber(scenarioContext.getNinetyMinInvoiceNo()));
    }

    @Then("User Verify the {string} Invoice number textbox")
    public void userverifyTheInvoiceNumberTextbox(String number) throws InterruptedException {
        dispatchDetailspage.verifyRescheduleData(number);
    }

    @And("User search for 90 min Invoice number")
    public void userSearchForInvoiceNumber() {
        scenarioContext.setNinetyMinInvoiceNo(new DbExecutor().fetchNinetyMinInvoiceNumber());
        Assert.assertNotNull(scenarioContext.getNinetyMinInvoiceNo());
        scenario.log("search ninety min invoice no  " + scenarioContext.getNinetyMinInvoiceNo());
        dispatchDetailspage.searchForInvoiceNUmber(scenarioContext.getNinetyMinInvoiceNo());
    }

    @And("User search for Material Dispatch Invoice number")
    public void userSearchForMaterialDispatchInvoiceNumber() {
        scenarioContext.setNinetyMinInvoiceNo(new DbExecutor().fetchDispatchInvoiceNumber());
        Assert.assertNotNull(scenarioContext.getNinetyMinInvoiceNo());
        scenario.log("search Material Dispatch invoice no");
        dispatchDetailspage.searchForInvoiceNUmber(scenarioContext.getNinetyMinInvoiceNo());
    }

    @And("User enters the Invoice Number in search text field")
    public void userEntersTheInvoiceNumber() {
        scenarioContext.setNinetyMinInvoiceNo(new DbExecutor().fetchNinetyMinInvoiceNumber());
        Assert.assertNotNull(scenarioContext.getNinetyMinInvoiceNo());
        dispatchDetailspage.enterSearchTextBox(scenarioContext.getNinetyMinInvoiceNo());
    }

    @And("User enters the Invoice Number in search text field in Material Dispatch")
    public void userEntersTheInvoiceNumberInSearchTextField() {
        scenarioContext.setNinetyMinInvoiceNo(new DbExecutor().fetchDispatchInvoiceNumber());
        dispatchDetailspage.enterSearchTextBox(scenarioContext.getNinetyMinInvoiceNo());
    }

    @And("User enters the 90 min CustomerName")
    public void userEntersTheCustomerName() {
        String name = new DbExecutor().fetchNinetyMinCustomerName();
        scenario.log("entering  the  name is " + name);
        dispatchDetailspage.selectWhiteFieldBranch();
        dispatchDetailspage.enterSearchTextBox(name);
    }

    @And("User enters the Material Dispatch CustomerName")
    public void userEntersTheMaterialDispatchCustomerName() {
        String name = new DbExecutor().fetchDispatchCustomerName();
        Assert.assertNotNull(name);
        scenario.log("entering the customer name " + name);
        dispatchDetailspage.enterSearchTextBox(name);
    }

    @And("User enters the InvoiceStatus OPEN")
    public void userEntersTheInvoiceStatus() {
        dispatchDetailspage.enterSearchTextBox("OPEN");

    }

    @And("User enters the Material Dispatch Invoice Status OPEN")
    public void userEntersTheMaterialDispatchInvoiceStatus() throws Exception {
        // dispatchDetailspage.enterSearchTextBox("OPEN");
        dispatchDetailspage.enterAndFilterForOpenInvoiceStatuc("OPEN");

    }

    @Then("Verifies the result  for Invoice number text search result")
    public void verifiesTheResultForInvoiceNumber() {
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceNumber(scenarioContext.getNinetyMinInvoiceNo()));
    }

    @Then("Verifies the result  for Material Dispatch Invoice number text search result")
    public void verifiesTheResultForMaterialDispatchInvoiceNumber() {
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceNumber(scenarioContext.getNinetyMinInvoiceNo()));
    }

    @Then("Verifies the result  for 90 min Customer name")
    public void verifiesTheResultForCustomer() {
        String name = new DbExecutor().fetchNinetyMinCustomerName();
        Assert.assertNotNull(name);
        scenario.log("verifying the customer name " + name);
        Assert.assertTrue(dispatchDetailspage.verifyCustomerName(name));
    }

    @Then("Verifies the result  for Material Dispatch Customer name")
    public void verifiesTheResultForMaterialDispatchCustomer() {
        String name = new DbExecutor().fetchDispatchCustomerName();
        Assert.assertNotNull(name);
        Assert.assertTrue(dispatchDetailspage.verifyCustomerName(name));
    }

    @Then("Verifies the customer name")
    public void verifiesTheResultForCustomerName() {
        scenario.log(
                "entering the customer name is " + new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME-ID"));
        Assert.assertTrue(dispatchDetailspage
                .verifyCustomerName(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME-ID")));
    }

    @Then("Verifies the result  for Invoice Status OPEN")
    public void verifiesTheResultForInvoiceStaus() {
        scenario.log("verifying the OPEN status");
        Assert.assertTrue(dispatchDetailspage.verifyInvoiceStatus("OPEN",
                configLoader.getProperty("MATERIAL_DISPATCH.SEARCH_DATE")));
    }

    @Then("User view the Dispatch Material")
    public void userViewTheDispatchMaterial() {
        Assert.assertTrue(dispatchDetailspage.viewDispatchMaterials());
    }

    @And("User enters the 90 min Invoice Number")
    public void userEnters90MinsTheInvoiceNumber() {
        String name = new DbExecutor().fetchNinetyMinCustomerName();
        scenario.log("entering  the  name is " + name);
        //dispatchDetailspage.selectWhiteFieldBranch();
        dispatchDetailspage.searchInvoice(scenarioContext);
    }

    @Then("User clicks on Print Drop Down and chooses the Regular Option")
    public void userClicksOnPrintDropDownAndChoosesTheRegularOption() {
        dispatchDetailspage.clickPrintDropDown("Regular");
    }

    @Then("User verifies the Sales Order invoice Details")
    public void userVerifiesTheSalesOrderInvoiceDetails() {
        scenario.log("verifying the Sales Order invoice Details");
        Assert.assertTrue(dispatchDetailspage.verifyPrintInvoiceDetails());
    }

    @Then("User clicks on Print Drop Down and chooses the Proforma Invoice Option")
    public void userClicksOnPrintDropDownAndChoosesTheProformaOption() {
        dispatchDetailspage.clickPrintDropDown("Proforma Invoice");
    }

    @Then("User verifies the Sales Order Proforma invoice Details")
    public void userVerifiesTheSalesOrderProformaInvoiceDetails() {
        Assert.assertTrue(dispatchDetailspage.verifyPrintPerformaInvoiceDetails());
    }

    @Then("User clicks on Print Drop Down and chooses the Pick Invoice Option")
    public void userClicksOnPrintDropDownAndChoosesThePickInvoiceOption() {

        dispatchDetailspage.clickPrintDropDown("Pick List");
    }

    @Then("User verifies the Sales Order Pick List invoice Details")
    public void userVerifiesTheSalesOrderPickListInvoiceDetails() {
        Assert.assertTrue(dispatchDetailspage.verifyPrintPickListInvoiceDetails());
    }

    @Then("User verifies the Sales Order Performa invoice Details")
    public void userVerifiesTheSalesOrderPerformaInvoiceDetails() {
        Assert.assertTrue(dispatchDetailspage.verifyPrintPerformaInvoiceDetails());
    }

    @Then("User click on Dispatch button")
    public void userClickOnDispatchButton() {
        Assert.assertTrue(dispatchDetailspage.clickDispatchButton());
    }

    @Then("User verifies the mandatory field")
    public void userVerifiesTheMandatoryField() {
        scenario.log("Verifying the error meesgae");
        Assert.assertTrue(dispatchDetailspage.verifyMandatoryErrorMsg());
    }

    @Then("User enters the Name,Date,Driver number and click on reschedule button")
    public void userEntersTheNameDateDriverNumberAndClickOnRescheduleButton() throws InterruptedException {
        driverName = configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME");
        scenario.log("entering the name, date, driver number and click on reschedule button" + driverName);
        dispatchDetailspage.enterMandatoryFields(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"));
    }

    @Then("User verifies the updated reschedule")
    public void userVerifiesTheUpdatedReschedule() throws InterruptedException {
        scenario.log("Verifying the Update Reschedule Status");
        Assert.assertTrue(dispatchDetailspage.verifyRescheduleData("DISPATCHED"));
    }

    @Then("User verifies the open status")
    public void userVerifiesTheOpenStatus() throws InterruptedException {
        scenario.log("Verifying the open Status");
        Assert.assertTrue(dispatchDetailspage.verifyRescheduleData("OPEN"));
    }

    @Then("User enters the name {string}, Date, Driver number {string} and click on Ok button")
    public void userEntersTheNameDateDriverNumberAndClickOnOkButton(String name, String number)
            throws InterruptedException {
        dispatchDetailspage.enterMandatoryFieldsForReschedule(name, number);
    }

    @Then("User click on Dispatch button for Reschedule")
    public void userClickOnDispatchButtonForReschedule() throws InterruptedException {
        // Assert.assertTrue(dispatchDetailspage.clickDispatch());
        dispatchDetailspage.searchForInvoiceStatus("DISPATCHED");
    }

    @And("User click on Update Status")
    public void userClickOnUpdateStatus() {
        dispatchDetailspage.clickStatusDropDown();
    }

    @And("User enters the Name , Date, Remark and click ok button")
    public void userEntersTheNameDateRemarkAndClickOkButton() {
        scenario.log("entering the name, date, remark " + configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"));
        dispatchDetailspage.enterUpdateStatus(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"));
    }

    @And("User verifies the Name {string} fields")
    public void userVerifiesTheNameFields(String name) {
        scenario.log("entering the name, date, remark " + name);
        Assert.assertFalse(dispatchDetailspage.enterUpdateStatusDetails(name));
    }

    @Then("User changes the status to package info and enters the packed by and click ok button")
    public void userChangesTheStatusToPackageInfoAndEntersThePackedByAndClickOkButton() {
        scenario.log("changing the pkg info and entering the details");
        dispatchDetailspage.entersPackingInfo(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"));
    }

    @Then("User changes the status to package info and enters the packed by and click ok button > Ninety min")
    public void userChangesTheStatusToPackageInfoAndEntersThePackedByAndClickOkButton_NinetyMin1() {
        scenario.log("changing the pkg info and entering the details");
        dispatchDetailspage.entersNinetyMinPackingInfo(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"));
    }

    @And("User click on Update remark from Status Drop Down")
    public void userClickOnUpdateReamrkFromStatusDropDown() {
        dispatchDetailspage.clickUpdateRemark();
    }

    @Then("User Updates the remark and click on ok button")
    public void userUpdatesTheRemarkAndClickOnOkButton() {
        dispatchDetailspage.updateRemark();
    }

    @And("User click on Update E-way bill Number from Status Drop Down")
    public void userClickOnUpdateEWayBillNumberFromStatusDropDown() {

        dispatchDetailspage.clickUpdateEWaybillNumber();
    }

    @Then("User enters the E-Way bill")
    public void userEntersTheEWayBill() {
        dispatchDetailspage.enterEWayBillNumber();
    }

    @Then("User verifies the OPEN status color")
    public void userVerifiesTheOPENStatusColor() throws InterruptedException {
        String number = new DbExecutor().fetchOpenStatusInvoiceNumber();
        Assert.assertNotNull(number);
        scenario.log("Verifying thr Open Status of invoice number " + number);
        Assert.assertTrue(dispatchDetailspage.verifyOpenStatusColor(number));
    }

    @Then("User verifies the IRN check failure")
    public void userVerifiesTheIRNCheckFailure() {
        String number = new DbExecutor().fetchIrnStatusFailureInvoiceNumber();
        Assert.assertNotNull(number);
        scenario.log("Verifying thr IRN check failure " + number);
        Assert.assertTrue(dispatchDetailspage.verifyIRNCheckFailureColor(number));
    }

    @And("User searches for OPEN Invoice Status")
    public void userSearchesForOPENInvoiceStatus() {
        dispatchDetailspage.searchForOPENInvoiceStatus("");
    }

    @And("User search for Open status invoice")
    public void userSearchForOpenStatusInvoice() throws InterruptedException {
        dispatchDetailspage.TextSearchForInvoiceStatus("OPEN");
    }

    @And("User search for Open status invoice > Dispatch")
    public void userSearchForOpenStatusInvoice_Dispatch() {
        dispatchDetailspage.searchForOpenInvoiceStatus("OPEN");
    }

    @Then("User verifies the updated reschedule status to OPEN in Material Dispatch")
    public void userVerifiesTheUpdatedRescheduleStatusToOPENInMaterialDispatch() throws InterruptedException {
        dispatchDetailspage.verifyMaterialDispatchedStatus("DISPATCHED");
    }

    @Then("User verifies the updated reschedule status to Dispatch in Material Dispatch")
    public void userVerifiesTheUpdatedRescheduleStatusToDispatchInMaterialDispatch() throws InterruptedException {
        dispatchDetailspage.verifyMaterialDispatchedStatus("OPEN");
    }

    @Then("User verifies the mandatory field in Dispatch Details")
    public void userVerifiesTheMandatoryFieldInDispatchDetails() {
        dispatchDetailspage.verifyMandatoryField();
    }

    @Then("User verifies the field {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}  in Dispatch Details")
    public void userVerifiesTheFieldInDispatchDetails(String arg0, String arg1, String arg2, String arg3, String arg4, String arg5, String arg6, String arg7) {
        Assert.assertTrue(dispatchDetailspage.verifyTextBoxForSpecialChars(arg0,arg1,arg2,arg3,arg4,arg5,arg6,arg7));
    }
}
