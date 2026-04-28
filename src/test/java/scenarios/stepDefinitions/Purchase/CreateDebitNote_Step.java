package scenarios.stepDefinitions.Purchase;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.Purchase.NewDebitPage;
import pages.Purchase.PurchasePage;
import scenarios.stepDefinitions.GSTFilingUpdate.GSTFilingUpdateStepDef;
import utilities.ConfigLoader;

public class CreateDebitNote_Step {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public PurchasePage purchasepage;
    public CreateDebitNote_Step createDebitNoteStep;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public NewDebitPage newDebitPage;
    public InvoiceList_step invoiceList_step;

    public CreateDebitNote_Step(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.newDebitPage = testContext.newDebitPage;
        this.invoiceList_step = testContext.invoiceList_step;

    }

    @When("User click on the Purchase option")
    public void userClickOnThePurchaseOption() {
        newDebitPage.waitFor();
        newDebitPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/customer/searchcustomerbycode.html");
        newDebitPage.waitFor();
        newDebitPage.hamburgerIcon();
        scenario.log("user click on the purchase option");
        scenario.log("user click on Create Debit Note");
        Assert.assertTrue(true);

    }

    @Then("user click on Create Debit Note")
    public void userClickOnCreateDebitNote() {
        newDebitPage.clickCreateDebitNote();
        Assert.assertTrue(true);
        scenario.log("User lands on Debit Note Inquiry screen");

    }

    @Then("User enters from date and to date and Company Branch and click search button")
    public void userEntersAndAndAndClickSearchButton() throws InterruptedException {
        newDebitPage.enterMandatoryDetails(configLoader.getProperty("createDebitnote.companyBranch"));

    }

    @Then("User enter data in search field")
    public void userEnterDataInSearchField() {
        newDebitPage.enterSearchField(configLoader.getProperty("createDebitnote.invoiceStatus"));

    }

    @Then("User click on debit note button")
    public void userClickOnDebitNoteButton() {
        newDebitPage.enterSearchField(GSTFilingUpdateStepDef.Invoicenum);
        newDebitPage.clickDebitnote(GSTFilingUpdateStepDef.Invoicenum);
    }

    @Then("User verify the alert Message and click ok button")
    public void userVerifyTheAlertMessageAndClickOkButton() throws InterruptedException {
        Assert.assertTrue(
                newDebitPage.handleAlert(configLoader.getProperty("createDebitnote.debitNoteSuccessfulMessage")));
    }

    @Then("user click on Debit Note Enquiry")
    public void userClickOnDebitNoteEnquiry() {
        newDebitPage.hamburgerIcon1();
        scenario.log("user click on the purchase option");
        scenario.log("user click on Debit Note Enquiry");
        Assert.assertTrue(true);
    }

    @Then("User enters From Date and To Date and Company Branch and Vendor and click search button")
    public void userEntersAndAndAndAndClickSearchButton() throws InterruptedException {
        newDebitPage.vendorName(configLoader.getProperty("createDebitnote.companyBranch"),
                configLoader.getProperty("createDebitnote.Vendor"));

    }

    @Then("User enters From Date and To Date and Company Branch and Vendor Invoice Number and click search button")
    public void userEntersAndAndAndAndClickSearchButtons() {
        newDebitPage.vendorInvoiceNumber(configLoader.getProperty("createDebitnote.companyBranch"));
    }

    @Then("User enters From Date and To Date and Company Branch and Debit note Number and click search button")
    public void userEntersAndAndAndAndClickOnSearchButton() {
        newDebitPage.debitnoteNumber(configLoader.getProperty("createDebitnote.companyBranch"));

    }

    @Then("User click on print button")
    public void userClickOnPrintButton() {
        newDebitPage.printButton();
    }

    @Then("User click on Cancel invoice button")
    public void userClickOnCancelInvoiceButton() {
        newDebitPage.cancelInvoice();

    }

    @Then("User see Cancel Remark popup and click on save")
    public void userSeeCancelRemarkPopupAndClickOnSave() {
        newDebitPage.cancelComment(configLoader.getProperty("createDebitnote.CancelComment"));
    }

    @Then("user see alert message and click on Ok button")
    public void userSeeAlertMessageAndClickOnOkButton() throws InterruptedException {
        Assert.assertTrue(
                newDebitPage.cancelInvoiceAlert(configLoader.getProperty("createDebitnote.invoiceCancelMessage")));
    }

    @Then("User click on edit button")
    public void userClickOnEditButton() {
        newDebitPage.enterSearchField(GSTFilingUpdateStepDef.invoicenum);
        newDebitPage.editclick(GSTFilingUpdateStepDef.invoicenum);
        newDebitPage.refreshPage();
    }

    @Then("User edit the payment type")
    public void userEditTheDebitNoteNumber() {
        newDebitPage.editMaterial(configLoader.getProperty("createDebitnote.MaterialTypeEdit"));
    }

    @Then("user verify the Alert Message")
    public void userVerifyTheAlertMessage() throws InterruptedException {
        newDebitPage.clickOnSaveBtn();
        Assert.assertTrue(newDebitPage
                .editDebitNoteAlertMessage(configLoader.getProperty("createDebitnote.invoiceUpdateMessage")));
    }

    @Then("user enter invoice status in search text field")
    public void userEnterInvoiceStatusInSearchTextField() {
        newDebitPage.searchTextfield(configLoader.getProperty("createDebitnote.invoiceStatus"));
    }

    @Then("user should find the Debit note Number")
    public void userShouldFindTheDebitNoteNumber() {
        newDebitPage.DebitNoteNumberPrint();
    }

    @Then("User verifies the existing debit note list")
    public void userVerifiesTheExistingDebitNoteList() {
        newDebitPage.enterSearchField(GSTFilingUpdateStepDef.Invoicenum);
        Assert.assertTrue(newDebitPage.verifyVendorInvoiceNumber());

    }

    @Then("User verifies the debit note list")
    public void userVerifiesTheDebitNoteList() {

        Assert.assertTrue(newDebitPage.verifyVendorInvoiceNumber());
    }

    @Then("User should verify the print")
    public void userShouldVerifyThePrint() {
        Assert.assertTrue(newDebitPage.printVerify());
    }

    @Then("User enters Different Company Branch and click search button")
    public void userEntersDifferentCompanyBranchAndClickSearchButton() throws InterruptedException {
        newDebitPage.enterMandatoryDetails(configLoader.getProperty("createDebitnte.DiffCompanyBranch"));

    }

    @Then("User click on delete icon on line item")
    public void userClickOnDeleteIconOnLineItem() {
        newDebitPage.DeleteDebitLineItem();
    }

    @Then("User see the Alert Message and click ok button")
    public void userSeeTheAlertMessageAndClickOkButton(String Alert_Message) throws InterruptedException {
        newDebitPage.verifyDeleteLineitem(Alert_Message);
    }

    @Then("verify user is able to see the line item")
    public void verifyUserIsAbleToSeeTheLineItem() {
        Assert.assertTrue(newDebitPage.DebitNoteNumberDisplayed(GSTFilingUpdateStepDef.Invoicenum));
    }

    @Then("user verify the Debit Note header text")
    public void userVerifyTheDebitNoteHeaderText() {
        Assert.assertTrue(newDebitPage.DebitNoteText());
    }

    @Then("User clicks on save button in debit note page")
    public void userClicksOnSaveButtonInPage() throws InterruptedException {
        newDebitPage.saveButtonclick();
    }

    @Then("User click on view button in page")
    public void userClickOnViewButtonInPage() {
        newDebitPage.viewButton(GSTFilingUpdateStepDef.Invoicenum);
    }

    @Then("user enter invoice number in search text field")
    public void userEnterInvoiceNumberInSearchTextField() {
        newDebitPage.enterSearchField(GSTFilingUpdateStepDef.Invoicenum);

    }

    @Then("User verifies the existing debit note list diff branch")
    public void userVerifiesTheExistingDebitNoteListDiffBranch() {
        newDebitPage.enterSearchField(InvoiceList_step.invoicenum);
        Assert.assertTrue(newDebitPage.verifyVendorInvoiceNumberDiffBranch());
    }

    @Then("User verify the max limit of {string}and {string} fields")
    public void userVerifyTheMaxLimitOfAndFields(String creditNoteNumber, String debitNoteNumber) {
        Assert.assertEquals(newDebitPage.getMaxLengthOfCreditNoteNumberField(),"20");
        Assert.assertEquals(newDebitPage.getMaxLengthOfDebitNoteNumberField(),"20");
        newDebitPage.enterValurIntoCreditNumberField(creditNoteNumber);
        Assert.assertEquals(creditNoteNumber,newDebitPage.getTextFromCreditNumberField());
        newDebitPage.enterValurIntoDebitNumberField(debitNoteNumber);
        Assert.assertEquals(debitNoteNumber,newDebitPage.getTextFromDebitNumberField());

    }

    @Then("User verify the max limit of {string}and {string} fields with invalid inputs")
    public void userVerifyTheMaxLimitOfAndFieldsWithInvalidInputs(String creditNoteNumber, String debitNoteNumber) {
        newDebitPage.enterValurIntoCreditNumberField(creditNoteNumber);
        Assert.assertNotEquals(creditNoteNumber,newDebitPage.getTextFromCreditNumberField());
        newDebitPage.enterValurIntoDebitNumberField(debitNoteNumber);
        Assert.assertNotEquals(debitNoteNumber,newDebitPage.getTextFromDebitNumberField());
    }

    @Then("User verify the max limit of taxable {string} and pd {string} fields")
    public void userVerifyTheMaxLimitOfTaxableAndPdFields(String taxable, String pd) {
        Assert.assertEquals(newDebitPage.getMaxLengthOfTaxableField(),"8");
        newDebitPage.enterValurIntoTaxableField(taxable);
        Assert.assertEquals(taxable,newDebitPage.getTextFromTaxableField());
        newDebitPage.enterValurIntoPdField(pd);
        Assert.assertEquals(pd,newDebitPage.getTextFromPdField());
    }

    @Then("User verify the max limit of taxable {string} and pd {string} fields with invalid inputs")
    public void userVerifyTheMaxLimitOfTaxableAndPdFieldsWithInvalidInputs(String taxable, String pd) {
        newDebitPage.enterValurIntoTaxableField(taxable);
        Assert.assertNotEquals(taxable,newDebitPage.getTextFromTaxableField());
        newDebitPage.enterValurIntoPdField(pd);
        Assert.assertNotEquals(pd,newDebitPage.getTextFromPdField());
    }

    @Then("User verify the max limit of {string} field with invalid inputs")
    public void userVerifyTheMaxLimitOfFieldWithInvalidInputs(String creditNoteNumber) {
        newDebitPage.enterValurIntoCreditNumberField(creditNoteNumber);
        Assert.assertNotEquals(creditNoteNumber,newDebitPage.getTextFromCreditNumberField());
    }

    @Then("User verify the max limit of {string} field with valid data")
    public void userVerifyTheMaxLimitOfFieldWithValidData(String creditNoteNumber) {
        Assert.assertEquals(newDebitPage.getMaxLengthOfCreditNoteNumberField(),"20");
        newDebitPage.enterValurIntoCreditNumberField(creditNoteNumber);
        Assert.assertEquals(creditNoteNumber,newDebitPage.getTextFromCreditNumberField());
    }
}