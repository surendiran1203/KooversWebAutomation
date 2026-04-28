package scenarios.stepDefinitions.Materialmanagement;

import api.applicationApi.StockEntryByPartCodeAPI;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.StockEntryPage;
import utilities.ConfigLoader;

import java.awt.*;
import java.io.IOException;
import java.util.Map;

public class StockEntryPageStepDef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;

    public StockEntryPage stockEntryPage;
    public Scenario scenario;

    public StockEntryPageStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;

        this.stockEntryPage = testContext.stockEntryPage;
    }

    @Then("User should navigate to add Enquiry page")
    public void userShouldNavigateToAddEnquiryPage() {
        Assert.assertEquals(stockEntryPage.isStockEnquiryLabelDisplayed(), true);
    }

    @And("User clicks on Stock entry under Material Management")
    public void userClicksOnStockEntryUnderMaterialManagement() throws InterruptedException, AWTException, IOException {

        stockEntryPage.clickStockEntry();

    }

    @And("user enters GRN Number")
    public void userEntersGRNNumber() throws IOException {
        Map<String, String> grnNumber = new StockEntryByPartCodeAPI().addStockEntryByPartCode();

        stockEntryPage.enterGrnNumber(grnNumber.get("grnNumber"));
    }

    @And("User clicks on search button")
    public void userClickOnSearchButton() throws InterruptedException {
        stockEntryPage.clickSearchButton();
    }

    @Then("Verify if the GRN exists")
    public void verifyIfTheGRNExists() {
        Assert.assertTrue(stockEntryPage.isGRNExists());
    }

    @And("user enters vendor invoice number")
    public void userEntersVendorInvoiceNumber() {
        stockEntryPage.enterInvoiceNumber();
    }

    @Then("Verify if the vendor invoice exists")
    public void verifyIfTheVendorInvoiceExists() {
        Assert.assertTrue(stockEntryPage.isInvoiceExists());
    }

    @And("User clicks on edit button")
    public void userClicksOnEditButton() throws InterruptedException {
        stockEntryPage.clickEditButton();
    }

    @Then("User should navigate to edit Stock entry page")
    public void userShouldNavigateToEditStockEntryPage() {
        Assert.assertTrue(stockEntryPage.isEditStockEnquiryLabelDisplayed());
    }

    @And("User clicks on GRNPrint button")
    public void userClicksOnGRNPrintButton() throws InterruptedException {
        stockEntryPage.clickGRNPrintButton();
    }

    @And("User clicks on save button in edit Stock entry page")
    public void userClicksOnSaveButtonInEditStockEntryPage() throws InterruptedException {
        stockEntryPage.clickSaveButton();
        stockEntryPage.waitFor();
    }

    @Then("User should see the update success message")
    public void userShouldSeeThe() throws InterruptedException {
        Assert.assertTrue(
                stockEntryPage.verifyAlertMessage(new ConfigLoader().getProperty("damagedStock.updatemessage")));
    }

    @And("User enters vendor name in stock entry page")
    public void userEntersVendorNameInStockEntryPage() throws InterruptedException, AWTException {

        stockEntryPage.enterVendor(new ConfigLoader().getProperty("stockentrypage.vendorname"));

    }

    @And("user enters vendor invoice number in search bar")
    public void userEntersVendorInvoiceNumberInSearchBar() {
        stockEntryPage.enterInvoiceNumber();
    }

    @And("User click on Edit icon in stock entry page")
    public void userClickOnEditIconInStockEntryPage() throws InterruptedException {
        stockEntryPage.clickEditButton();
    }

    @And("User click on Add item in Edit stock entry page")
    public void userClickOnAddItemInEditStockEntryPage() {
        stockEntryPage.clickAddItemButton();
    }

    @And("User enters purchase discount in edit Stock entry page")
    public void userEntersPurchaseDiscountInEditStockEntryPage() {
        stockEntryPage.enterPurchaseDiscount(new ConfigLoader().getProperty("vendorpage.purchaseDiscount"));
    }

    @And("User enters rack number in edit stock entry page")
    public void userEntersRackNumberInEditStockEntryPage() throws InterruptedException, AWTException {
        stockEntryPage.enterRackNumber(new ConfigLoader().getProperty("stockentry.racknumber"));
    }

    @Then("User should see the stock entry details updated success message in Stock entry edit page")
    public void userShouldSeeTheStockEntryDetailsUpdatedSuccessMessageInStockEntryEditPage() {
        stockEntryPage.waitFor();
        Assert.assertTrue(
                stockEntryPage.verifyAlertMessage(new ConfigLoader().getProperty("stockentrypage.updatesuccess")));
    }

    @And("User selects company from dropdown in stock entry  page")
    public void userSelectsCompanyFromDropdownInStockEntryPage() throws InterruptedException, IOException {

        stockEntryPage.selectCompanyBranchFromDropdown(1);
    }

    @And("user enter invalid data into GNR.No {string},Vendor {string} and Vendor_Invoice_No {string}")
    public void userEnterInvalidDataIntoGNRNoVendorAndVendor_Invoice_No(String GNR_Num, String Vendor, String Vendor_Invoice_No) {
        stockEntryPage.invaliddetails(GNR_Num,Vendor,Vendor_Invoice_No);
    }

    @Then("Verify GRN_Num,Vendor and Vendor_Invoice_Num by providing different invalid data")
    public void verifyGRN_NumVendorAndVendor_Invoice_NumByProvidingDifferentInvalidData() {
        String actval1 = stockEntryPage.getinvgrnnum();
        System.out.println("the accepted value of input field" + actval1);
        Assert.assertTrue(actval1 == null || actval1.isEmpty(), "Expected field not allowing invalid data");
        String actval2 = stockEntryPage.getinvven();
        Assert.assertTrue(actval2 == null || actval2.isEmpty(), "Expected field not allowing invalid data");
        String actval3 = stockEntryPage.getveninvno();
        Assert.assertTrue(actval3 == null || actval3.isEmpty(), "Expected field not allowing invalid data");
    }
}
