package scenarios.stepDefinitions.Masters;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.Masters.VendorPage;
import scenarios.stepDefinitions.Purchase.GRN_Step;
import utilities.ConfigLoader;

public class Vendor_Stepdefs {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public VendorPage VendorPage;
    public static String city = null;

    public Vendor_Stepdefs(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.VendorPage = testContext.VendorPage;
    }

    @Then("user click on Vendor")
    public void userClickOnVendor() {
        VendorPage.vendorClick();

    }

    @Then("user should search city and see existing vendor list")
    public void userShouldSearchAndSeeExistingVendorList() {
        VendorPage.searchTextfield(configLoader.getProperty("vendorpage.city"));
        city = configLoader.getProperty("vendorpage.city");
    }

    @Then("user should delete the existing vendor list")
    public void userShouldDeleteTheExistingVendorList() throws InterruptedException {
        VendorPage.deleteIcon();
    }

    @Then("user verify the alert message and click on ok button")
    public void userVerifyTheAlertMessageAndClickOnOkButton() throws InterruptedException {
        VendorPage.vendorDeleteMessage(configLoader.getProperty("vendorpage.vendorDeleteMessage"));

    }

    @Then("user should handle the alert message")
    public void userShouldHandleTheAlertMessage() throws InterruptedException {
        Assert.assertTrue(VendorPage
                .vendorSuccessfulDeleteMessage(configLoader.getProperty("vendorpage.vendorSuccessfulDeleteMessage")));
    }

    @Then("user should edit existing line item")
    public void userShouldEditExistingLineItem() {
        VendorPage.editIcon();
    }

    @Then("user select Category Type and Region and click on save")
    public void userSelectAndAndClickOnSave() {
        VendorPage.edittext(configLoader.getProperty("vendorpage.categoryType"),
                configLoader.getProperty("vendorpage.Region"));
    }

    @Then("user see alerts message and click on Ok button")
    public void userSeeAlertsMessageAndClickOnOkButton() throws InterruptedException {
        Assert.assertTrue(VendorPage.editAlertMessage(configLoader.getProperty("vendorpage.vendorUpdateMessage")));
    }

    @Then("user click on Add Vendor")
    public void userClickOnAddVendor() {
        VendorPage.addVendor();
    }

    @Then("user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle Segment and Payment Terms")
    public void userEnterAllTheMandatoryDetailsAndAndAndAndAndAnd() {
        VendorPage.mandatoryVendorDetails(configLoader.getProperty("vendorpage.Address"),
                configLoader.getProperty("vendorpage.State"), configLoader.getProperty("vendorpage.GSTIN"),
                configLoader.getProperty("vendorpage.catType"), configLoader.getProperty("vendorpage.Regions"),
                configLoader.getProperty("vendorpage.Vehicle_Segment"),
                configLoader.getProperty("vendorpage.paymentTerms"),configLoader.getProperty("vendorpage.vendorType"));


    }

    @Then("user click on same as textbox for address")
    public void userClickOnSameAsTextboxForAddress() {
        VendorPage.sameAsMainAddress();
    }

    @Then("user click on save button")
    public void userClickOnSaveButton() {
        VendorPage.SaveButton();
        VendorPage.waitFor();
    }

    @Then("user see alert message and clicks on Ok button")
    public void userSeeAlertMessageAndClicksOnOkButton() throws InterruptedException {

        Assert.assertTrue(
                VendorPage.addNewVendorAlertsMessage(configLoader.getProperty("vendorpage.newVendorCreatedMessage")));
    }

    @Then("user enter all the mandatory details Name and Address and State and GSTIN and Regions and Vehicle_Segment and Payment_Terms and Category_Type and Purchase_Discount and No_Of_Branches and Turnover_Discount and Cash_Discount and Is_MSME")
    public void userEnterAllTheMandatoryDetailsAndAndAndAndAndAndAndAndAndAndAnd() {
        VendorPage.necessaryVendorDetails(configLoader.getProperty("vendorpage.Name"),
                configLoader.getProperty("vendorpage.Address"), configLoader.getProperty("vendorpage.State"),
                configLoader.getProperty("vendorpage.GSTIN"), configLoader.getProperty("vendorpage.Regions"),
                configLoader.getProperty("vendorpage.Vehicle_Segment"),
                configLoader.getProperty("vendorpage.paymentTerms"),
                configLoader.getProperty("vendorpage.categoryType"),
                configLoader.getProperty("vendorpage.purchaseDiscount"),
                configLoader.getProperty("vendorpage.noOfBranches"),
                configLoader.getProperty("vendorpage.turnoverDiscount"),
                configLoader.getProperty("vendorpage.cashDiscount"), configLoader.getProperty("vendorpage.MSME"));

    }

    @Then("user see the error message")
    public void userSeeTheErrorMessage() {
        Assert.assertTrue(VendorPage.nullClick());
    }

    @Then("user should verify the vendor name")
    public void userShouldVerifyTheVendorName() {
        Assert.assertTrue(VendorPage.verifyVendorNameList());
    }

    @When("User click on Master option")
    public void userClickOnMasterOption() {

//        VendorPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/inventory/postockentry_singlesave.html");
        VendorPage.waitFor();
        VendorPage.hamburgerIcon();
        scenario.log("user click on the master option");
        scenario.log("user click on Product Stock Items");
        Assert.assertTrue(true);
    }

    @Then("user see Alert Message of Vendor")
    public void EmptySaveVendorAlertsMessage() {
        Assert.assertTrue(VendorPage.EmptySaveVendorAlertsMessage(configLoader.getProperty("vendorpage.emptySave")));
    }

    @Then("user click on Account Details Tab")
    public void userClickOnAccountDetailsTab() {
        VendorPage.AccountDetailsTabClick();
    }

    @Then("user enter account details")
    public void userEnterAccountDetails() {
        VendorPage.EnterAccountDetails(configLoader.getProperty("vendorpage.bankname"),
                configLoader.getProperty("vendorpage.branchname"), configLoader.getProperty("vendorpage.accountnumber"),
                configLoader.getProperty("vendorpage.ifsccode"));
    }

    @Then("user click on Declaration tab")
    public void userClickOnDeclarationTab() {
        VendorPage.DeclarationTabClick();
    }

    @Then("user select Document Type")
    public void userSelectDocumentType() {
        VendorPage.SelectDocumentType(configLoader.getProperty("vendorpage.documentType1"));
    }

    @Then("user choose a file to upload")
    public void userChooseAFileToUpload() throws InterruptedException {
        VendorPage.ChooseImageFile();
    }

    @Then("user see file upload alert message")
    public void userSeeFileUploadAlertMessage() throws InterruptedException {
        Assert.assertTrue(
                VendorPage.ImageUploadSuccessful(configLoader.getProperty("vendorpage.ImageUploadSuccessfully")));
    }

    @Then("user select Document Type Cancelled Cheque")
    public void userSelectDocumentTypeCancelledCheque() {
        VendorPage.SelectDocumentType(configLoader.getProperty("vendorpage.documentType2"));
    }

    @Then("user select Document Type MSME Certificate")
    public void userSelectDocumentTypeMSMECertificate() {
        VendorPage.SelectDocumentType(configLoader.getProperty("vendorpage.documentType3"));
    }

    @Then("user select Document Type GST Certificate")
    public void userSelectDocumentTypeGSTCertificate() {
        VendorPage.SelectDocumentType(configLoader.getProperty("vendorpage.documentType4"));
    }
}
