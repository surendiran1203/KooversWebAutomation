package scenarios.stepDefinitions.CustomerVendordiscount.CustomerPricelist;

import api.applicationApi.CreateCustomerApi;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.CustomerVendordiscount.CustomerPricelist.CustomerPriceListPage;
import pages.Dashboard.HomePage;
import utilities.ConfigLoader;

import java.util.Map;

public class CustomerPriceStepDef {
    public ConfigLoader configLoader;
    public CustomerPriceListPage customerPriceListPage;
    public static String cname = null;
    public static String customercode = null;
    public TestContext testContext;
    public static String cname1 = null;
    public Scenario scenario;
    public HomePage homePage;

    public CustomerPriceStepDef(TestContext testContext) {
        this.scenario = testContext.scenario;
        this.configLoader = testContext.configLoader;
        this.customerPriceListPage = testContext.customerPriceListPage;
        this.testContext = testContext;
        this.homePage = testContext.homepage;
    }

    @Then("User click on Customer Price List Option in vendor section of the menu")
    public void userClickOnCustomerPriceListOptionInVendorSectionOfTheMenu() throws InterruptedException {
        scenario.log("User click on Customer Price List Option in vendor section of the menu");
        new CreateCustomerApi().createCustomer();
        cname = CreateCustomerApi.Cname;
        System.out.println("the customer register date is" + cname);
        customerPriceListPage.waitFor();
    }

    @Then("User enter price list name and click on add button")
    public void userEnterPriceListNameAndClickOnAddButton() {
        scenario.log("User enter price list name and click on add button");
        customerPriceListPage.waitFor();
        customerPriceListPage.EnterPriceList();
    }

    @Then("User enter discount and click ok button")
    public void userEnterDiscountAndClickOkButton() {
        scenario.log("User enter discount and click ok button");
        customerPriceListPage.waitFor();
        customerPriceListPage.EnterDiscount(configLoader.getProperty("vpricelist.discount"));
    }

    @Then("User selects the company branch and select customer and click save button")
    public void userSelectsTheCompanyBranchAndSelectCustomerAndClickSaveButton() {
        scenario.log("User selects the company branch and select customer and click save button");
//        customerPriceListPage.SelectCompany(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.enterNameTextbox1(cname);
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickSave();

    }

    @Then("User verifies alert message and click ok button")
    public void userVerifiesAlertMessageAndClickOkButton() {
        scenario.log("User verifies alert message and click ok button");
        customerPriceListPage.waitFor();
        Assert.assertTrue(
                customerPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage")));
        customerPriceListPage.waitFor();
        customerPriceListPage.SelectCompanyBranch(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.GetPLNum();
        customerPriceListPage.waitFor();
    }

    @Then("User selects customer name and company branch and click search button")
    public void userSelectsCustomerNameAndCompanyBranchAndClickSearchButton() throws InterruptedException {
        scenario.log("User selects customer name and company branch and click search button");
        customerPriceListPage.waitFor();
        customerPriceListPage.SelectCompanyP(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.waitFor();
        customerPriceListPage.enterNameTextbox(cname);
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickSearchBtn();
        customerPriceListPage.waitFor();
    }

    @Then("User verifies the customer name along with price list number")
    public void userVerifiesTheCustomerNameAlongWithPriceListNumber() {
        scenario.log("User verifies the customer name along with price list number");
        System.out.println("the create customer price list of the customer name is" + cname);
        customerPriceListPage.waitFor();
        Assert.assertEquals(cname, customerPriceListPage.GetText());
    }

    @Then("User enter price list number and company branch and click search button")
    public void userEnterPriceListNumberAndCompanyBranchAndClickSearchButton() {
        scenario.log("User enter price list number and company branch and click search button");
        customerPriceListPage.SelectCompanyP(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.ClickSearchBtn();
        customerPriceListPage.GetPLNum();
        customerPriceListPage.pNum();
        customerPriceListPage.ClickSearchBtn();
        customerPriceListPage.waitFor();

    }

    @Then("User verifies the price list name along with price list number")
    public void userVerifiesThePriceListNameAlongWithPriceListNumber() {
        scenario.log("User verifies the price list name along with price list number");
        customerPriceListPage.waitFor();
        customerPriceListPage.GetPriceListName();
        customerPriceListPage.GetPLNum();
        customerPriceListPage.waitFor();
        Assert.assertEquals(cname, customerPriceListPage.GetText());

    }

    @Then("User verify alert message of price List save successfully")
    public void userVerifyAlertMessageOfPriceListSaveSuccessfully() {
        scenario.log("User verify alert message of price List save successfully");
        customerPriceListPage.waitFor();
        customerPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage"));
        customerPriceListPage.waitFor();
    }

    @Then("User enter price list number in the search text field")
    public void userEnterPriceListNumberInTheSearchTextField() throws InterruptedException {
        scenario.log("User enter price list number in the search text field");
        customerPriceListPage.SelectCompanyP(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickSearchBtn();
        customerPriceListPage.GetPLNum();
        customerPriceListPage.EnterSearch();
        customerPriceListPage.waitFor();
    }

    @Then("User verifies the price list name along with price list number and line item status")
    public void userVerifiesThePriceListNameAlongWithPriceListNumberAndLineItemStatus() {
        scenario.log("User verifies the price list name along with price list number and line item status");
        customerPriceListPage.GetPriceListName();
        customerPriceListPage.GetPLNum();
        customerPriceListPage.GetStatus();
        Assert.assertTrue(customerPriceListPage.GetStatus());
    }

    @Then("User Select update status to InActive of the line item")
    public void userSelectUpdateStatusToInActiveOfTheLineItem() throws InterruptedException {
        scenario.log("User Select update status to InActive of the line item");
        customerPriceListPage.ClickUpdateInActive();
        customerPriceListPage.waitFor();
        customerPriceListPage.verifyAlertMessage("vpricelist.alertumessage");
    }

    @Then("User Select update status to Active of the line item")
    public void userSelectUpdateStatusToActiveOfTheLineItem() throws InterruptedException {
        scenario.log("User Select update status to Active of the line item");
        customerPriceListPage.ClickUpdateActive();
        customerPriceListPage.verifyAlertMessage("vpricelist.alertumessage");
    }

    @Then("User Select update status to Hold of the line item")
    public void userSelectUpdateStatusToHoldOfTheLineItem() throws InterruptedException {
        scenario.log("User Select update status to Hold of the line item");
        customerPriceListPage.ClickUpdateHold();
        customerPriceListPage.verifyAlertMessage("vpricelist.alertumessage");
    }

    @Then("User Select update status to Cancelled of the line item")
    public void userSelectUpdateStatusToCancelledOfTheLineItem() throws InterruptedException {
        scenario.log("User Select update status to Cancelled of the line item");
        customerPriceListPage.ClickUpdateCancelled();
        customerPriceListPage.verifyAlertMessage("vpricelist.alertumessage");
    }

    @Then("User click on edit icon in the Customer price list inquiry page")
    public void userClickOnEditIconInTheCustomerPriceListInquiryPage() {

        scenario.log("User click on edit icon in the Customer price list inquiry page");
        customerPriceListPage.ClickEditIcon();
    }

    @Then("User click on save button in customer price list inquiry page")
    public void userClickOnSaveButtonInCustomerPriceListInquiryPage() {

        scenario.log("User click on save button in customer price list inquiry page");
        customerPriceListPage.ClickSaveBtn();
    }

    @Then("User Verifies update alert message in customer price list inquiry page")
    public void userVerifiesUpdateAlertMessageInCustomerPriceListInquiryPage() throws InterruptedException {
        scenario.log("User Verifies update alert message in customer price list inquiry page");
        customerPriceListPage.waitFor();
        Assert.assertTrue(
                customerPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage")));
    }

    @Then("User click on Delete icon")
    public void userClickOnDeleteIcon() {
        scenario.log("User click on Delete icon");
        customerPriceListPage.ClickDeleteIcon();
    }

    @Then("User modify the discount of line item")
    public void userModifyTheDiscountOfLineItem() {
        scenario.log("User modify the discount of line item");
        customerPriceListPage.EnterDiscount1(configLoader.getProperty("vpricelist.cd"));

    }

    @Then("User Verify alert message of price list line item deleted")
    public void userVerifyAlertMessageOfPriceListLineItemDeleted() throws InterruptedException {
        scenario.log("User Verify alert message of price list line item deleted");
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickAccept();
        Thread.sleep(7000);
        boolean message = customerPriceListPage
                .verifyAlertMessage(configLoader.getProperty("vpricelist.dalertmessage"));
        Assert.assertTrue(message);
    }

    @Then("User click on Customer Price List Option in vendor")
    public void userClickOnCustomerPriceListOptionInVendor() throws InterruptedException {
        scenario.log("User click on Customer Price List Option in vendor");
        Map<String, String> result1 = new CreateCustomerApi().createCustomer();
        cname = result1.get("customername");
        System.out.println("the customer register date is" + result1.get("registerdate"));
        System.out.println("the customer name is" + cname);

        Map<String, String> result2 = new CreateCustomerApi().createCustomer();
        cname1 = result2.get("customername");
        System.out.println("the customer register date is" + result2.get("registerdate"));
        System.out.println("the customer name of changing customer" + cname1);
        customerPriceListPage.waitFor();
//        customerPriceListPage.enterDetails();
//        customerPriceListPage.waitFor();
//        customerPriceListPage.Hamburger_icon();
//        customerPriceListPage.waitFor();
//        customerPriceListPage.clickCustomerPriceListButton();
//        customerPriceListPage.waitFor();
//        customerPriceListPage.clickPriceList();
//        customerPriceListPage.waitFor();

    }

    @Then("User modify customer name and save line item for the new customer")
    public void userModifyCustomerNameAndSaveLineItemForTheNewCustomer() throws InterruptedException {
        scenario.log("User modify customer name and save line item for the new customer");
        customerPriceListPage.cleardata();
        customerPriceListPage.waitFor();
        customerPriceListPage.datac();
        customerPriceListPage.RefreshIcon();
        customerPriceListPage.enterNameTextbox1(cname1);
        customerPriceListPage.waitFor();
        scenario.log("User enter customer name");
        Thread.sleep(3000);
        customerPriceListPage.ClikList();

    }

    @Then("User modify company branch in price list inquiry page")
    public void userModifyCompanyBranchInPriceListInquiryPage() {
        scenario.log("User modify company branch in price list inquiry page");
        customerPriceListPage.SelectCompany(configLoader.getProperty("cpricelist.branch1"));
    }

    @Then("User click on Copy feature button in line item")
    public void userClickOnCopyFeatureButtonInLineItem() {
        scenario.log("User click on Copy feature button in line item");
        customerPriceListPage.ClickCopyFeature();
    }

    @Then("User enter price list name and select company branch and select customer")
    public void userEnterPriceListNameAndSelectCompanyBranchAndSelectCustomer() throws InterruptedException {
        scenario.log("User enter price list name and select company branch and select customer");
        customerPriceListPage.waitFor();
        customerPriceListPage.EnterPriceListN();
//        customerPriceListPage.SelectCompany(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.enterNameTextbox(cname1);
        customerPriceListPage.waitFor();
    }

    @Then("User enter price list name and select price list type and select company branch and select customer")
    public void userEnterPriceListNameAndSelectPriceListTypeAndSelectCompanyBranchAndSelectCustomer()
            throws InterruptedException {
        scenario.log(
                "User enter price list name and select price list type and select company branch and select customer");
        customerPriceListPage.waitFor();
        customerPriceListPage.EnterPriceListN();
        customerPriceListPage.ClickPriceList(configLoader.getProperty("cpricelist.type"));
        // customerPriceListPage.SelectCompany(configLoader.getProperty("cpricelist.branch"));
        customerPriceListPage.enterNameTextbox1(cname1);
        customerPriceListPage.waitFor();
    }

    @Then("User verifies alert message of copy feature of price list")
    public void userVerifiesAlertMessageOfCopyFeatureOfPriceList() {
        scenario.log("User verifies alert message of copy feature of price list");
        Assert.assertTrue(
                customerPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage")));
    }

    @Then("User click on Add button in page")
    public void userClickOnAddButtonInPage() throws InterruptedException {
        scenario.log("User click on Add button in page");
        homePage.clickRefreshCustomerList();
        homePage.waitFor();
        customerPriceListPage.Hamburger_icon();
        customerPriceListPage.clickCustomerPriceListButton();
        customerPriceListPage.clickPriceList();
        customerPriceListPage.ClickAddBtn();
    }

    @Then("User clicks on add button in a page")
    public void userClicksOnAddButtonInAPage() {
        scenario.log("User clicks on add button in a page");
        customerPriceListPage.ClickAdd();
    }

    @Then("User select main category and sub category in add price list popup in customer price list")
    public void userSelectMainCategoryAndSubCategoryInAddPriceListPopupInCustomerPriceList() {
        scenario.log("User select main category and sub category in add price list popup");
        customerPriceListPage.EnterCategory();

    }

    @Then("User click on edit icon in the Customer price list inquiry")
    public void userClickOnEditIconInTheCustomerPriceListInquiry() {
        scenario.log("User click on edit icon in the Customer price list inquiry page");
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickEditIcon1();
        customerPriceListPage.waitFor();

    }

    @Then("User click on save button in customer price list inquiry")
    public void userClickOnSaveButtonInCustomerPriceListInquiry() {
        customerPriceListPage.cleardata();
        customerPriceListPage.waitFor();
        customerPriceListPage.enterNameTextbox1(cname1);
        customerPriceListPage.waitFor();
        customerPriceListPage.ClickSaveBtn();

    }

    @Then("User click on add button")
    public void userClickOnAddButton() {
        customerPriceListPage.clickEditbtn();
    }
}
