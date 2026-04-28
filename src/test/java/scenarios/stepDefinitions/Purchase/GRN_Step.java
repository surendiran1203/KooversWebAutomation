package scenarios.stepDefinitions.Purchase;

import api.applicationApi.CreatePurchaseApi;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.Purchase.GRNPage;
import pages.Purchase.NewDebitPage;
import pages.Purchase.PurchasePage;
import pages.Purchase.PurchasePage;
import utilities.ConfigLoader;

import java.util.Map;

public class GRN_Step {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public PurchasePage purchasepage;
    public CreateDebitNote_Step createDebitNoteStep;
    public GRN_Step GRNstep;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public NewDebitPage newDebitPage;
    public GRNPage grnPage;
    public static String ponum = null;
    public static String invoicenum = null;
    public static String purchaseorderid = null;

    public GRN_Step(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.grnPage = testContext.grnPage;

    }

    @When("User clicks on the Purchase option")
    public void userClicksOnThePurchaseOption() {
        grnPage.hamburgerIcon();
        scenario.log("user click on the purchase option");
        scenario.log("user click on GRN Inquiry");
        Assert.assertTrue(true);
    }

    @Then("User click GRN Inquiry under purchase")
    public void userClickGRNInquiryUnderPurchase() {
        Map<String, String> result = new CreatePurchaseApi().createPurchaseOrder();
        ponum = result.get("ponum1");
        purchaseorderid = result.get("purchaseorderid");
        System.out.println("the purchase order number of first order line item is" + ponum);

        // add stock
        Map<String, String> result1 = new CreatePurchaseApi().AddstockToPO(ponum, purchaseorderid);
        invoicenum = result1.get("vinvoicenum");
        System.out.println("the purchase vendor invoice number is" + invoicenum);
        System.out.println("the warehouse name is" + result1.get("warehousename"));

        grnPage.grnInquiryClick();
    }

    @Then("User enter from date and to date and company branch and clicks search button")
    public void userEnterAndAndAndClicksSearchButton() {
        grnPage.enterMandatoryDetails(configLoader.getProperty("GRNinquiry.companyBranch"));

    }

    @Then("User enter from date and to date and company branch and GRN number and clicks search button")
    public void userEnterAndAndAndAndClicksSearchButton() {
        grnPage.grnDetails(configLoader.getProperty("GRNinquiry.companyBranch"));

    }

    @Then("User enter from date and to date and company branch and Vendor name and clicks search button")
    public void userEnterAndAndAndAndClicksSearchButtons() throws InterruptedException {
        grnPage.vendorName(configLoader.getProperty("GRNinquiry.companyBranch"),
                configLoader.getProperty("GRNinquiry.vendorName"));

    }

    @Then("user enter data in search text field")
    public void userEnterDataInSearchTextField() {
        grnPage.searchTextfield(configLoader.getProperty("GRNinquiry.Random"));
    }

    @Then("user clicks on save button in GRN Page")
    public void userClickOnSaveButton() throws InterruptedException {
        grnPage.saveClick();
    }

    @Then("user verify the alert message")
    public void userVerifyTheAlertMessage() throws InterruptedException {
        Assert.assertTrue(grnPage.verifyAlertMessage(configLoader.getProperty("GRNinquiry.invoiceCreateMessage")));

    }

    @Then("user click on print icon")
    public void userClickOnPrintIcon() {
        grnPage.printClick();
    }

    @Then("User click on vendor invoice button.")
    public void userClickOnVendorInvoiceButton() {
        grnPage.vendorInvoiceButton();
    }

    @Then("clicks on save button.")
    public void clicksOnSaveButton() {
        grnPage.vendorInvoiceSavebutton();
    }

    @Then("User verifies the existing Vendor Details")
    public void userVerifiesTheExistingVendorDetails() {
        grnPage.enterSearchField(GRN_Step.invoicenum);
        Assert.assertTrue(grnPage.verifyVendorInvoiceNumber());
    }

    @Then("user should verify the print")
    public void userShouldVerifyThePrint() {
        Assert.assertTrue(grnPage.printVerify());
    }

    @Then("User Should see the invoice text")
    public void userShouldSeeTheInvoiceText() {
        Assert.assertTrue(grnPage.InvoiceText());
    }
}
