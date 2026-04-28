package scenarios.stepDefinitions.CustomerVendordiscount.VendorPricelist;

import api.applicationApi.CreateVendorAPI;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.CustomerVendordiscount.VendorPricelist.VendorPriceListPage;
import pages.Masters.CreateVendorPage;
import utilities.ConfigLoader;

public class VendorPriceListStepDef {
    public ConfigLoader configLoader;
    public VendorPriceListPage vendorPriceListPage;
    public static String Vname = null;
    public static String Vname1 = null;
    public static TestContext testContext;
    public CreateVendorPage createVendorPage;
    public Scenario scenario;

    public VendorPriceListStepDef(TestContext testContext) {
        this.scenario = testContext.scenario;
        this.createVendorPage = testContext.createVendorPage;
        this.configLoader = testContext.configLoader;
        this.vendorPriceListPage = testContext.vendorPriceListPage;
    }

    @Then("User click on vendor price list option in the vendor section in menu")
    public void userClickOnVendorPriceListOptionInTheVendorSectionInMenu() throws InterruptedException {
        scenario.log("User click on vendor price list option in the vendor section in menu");
        new CreateVendorAPI().createVendor();
        Vname = CreateVendorAPI.VRandomName;
        System.out.println("the created old Name" + Vname);
        vendorPriceListPage.waitFor();
    }

    @Then("User click on add button in price list inquiry page")
    public void userClickOnAddButtonInPriceListInquiryPage() throws InterruptedException {
        scenario.log("User click on add button in price list inquiry page");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.EnterDetails();
        vendorPriceListPage.waitFor();
        vendorPriceListPage.Hamburger_icons();
        vendorPriceListPage.waitFor();
        vendorPriceListPage.clickVendorPriceListButton();
        vendorPriceListPage.waitFor();
        vendorPriceListPage.clickVendorList();
        vendorPriceListPage.waitFor();
        vendorPriceListPage.clickAddButton();
        vendorPriceListPage.waitFor();

    }

    @Then("User enter price list name and click add button")
    public void userEnterPriceListNameAndClickAddButton() {
        scenario.log("User enter price list name and click add button");
        vendorPriceListPage.ClickRefreshList();
        vendorPriceListPage.EnterPriceListName();
    }

    @Then("User select main category and sub category in add price list popup")
    public void userSelectMainCategoryAndSubCategoryInAddPriceListPopup() {
        scenario.log("User select main category and sub category in add price list popup");
        vendorPriceListPage.EnterCategory();
    }

    @Then("User enter discount and pd and Tod and cd for required material type and brand and click ok button")
    public void userEnterDiscountAndPdAndTodAndCdForRequiredMaterialTypeAndBrandAndClickOkButton() {
        scenario.log(
                "User enter discount and pd and Tod and cd for required material type and brand and click ok button");
        vendorPriceListPage.EnterDiscounts(configLoader.getProperty("vpricelist.discount"),
                configLoader.getProperty("vpricelist.tod"), configLoader.getProperty("vpricelist.pd"),
                configLoader.getProperty("vpricelist.cd"));
        vendorPriceListPage.waitFor();
    }

    @Then("User enter vendor name and click save button")
    public void userEnterVendorNameAndClickSaveButton() {
        scenario.log("User enter vendor name and click save button");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.enterNameTextbox(Vname);
        vendorPriceListPage.waitFor();
        vendorPriceListPage.clickSaveBtn();
    }

    @Then("User verifies an alert message and click ok button in price list page")
    public void userVerifiesAnAlertMessageAndClickOkButtonInPriceListPage() {
        scenario.log("User verifies an alert message and click ok button in price list page");
        vendorPriceListPage.waitFor();
        Assert.assertTrue(vendorPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage")));
        vendorPriceListPage.GetText();
    }

    @Then("User verifies the price list details along with vendor name")
    public void userVerifiesThePriceListDetailsAlongWithVendorName() {
        scenario.log("User verifies the price list details along with vendor name");
        System.out.println("the created vendor price list of vendor name is" + Vname);
        System.out.println(vendorPriceListPage.GetVendorText());
        String text = vendorPriceListPage.GetVendorText().trim().split(" ")[1].replace("-", "");
        Assert.assertTrue(Vname.trim().contains(text));
    }

    @Then("User enter price number and click search button")
    public void userEnterPriceNumberAndClickSearchButton() {
        scenario.log("User enter price number and click search button");
        vendorPriceListPage.getPriceListNumber();
        vendorPriceListPage.waitFor();

    }

    @Then("User verifies the price list details along with price number")
    public void userVerifiesThePriceListDetailsAlongWithPriceNumber() {
        scenario.log("User verifies the price list details along with price number");
        System.out.println("the vendor name is created using api" + Vname);
        vendorPriceListPage.waitFor();
        vendorPriceListPage.GetText();
        String text = vendorPriceListPage.GetVendorText().trim().split(" ")[1].replace("-", "");
        Assert.assertTrue(Vname.trim().contains(text));
    }

    @Then("User enter vendor name in the search text field")
    public void userEnterVendorNameInTheSearchTextField() {
        scenario.log("User enter vendor name in the search text field");
        vendorPriceListPage.SearchText(Vname);
    }

    @Then("User click on update status button and select status is inactive")
    public void userClickOnUpdateStatusButtonAndSelectStatusIsInactive() throws InterruptedException {
        scenario.log("User click on update status button and select status is inactive");
        vendorPriceListPage.SelectStatus();

    }

    @Then("User verify the alert message of update status of vendor price list")
    public void userVerifyTheAlertMessageOfUpdateStatusOfVendorPriceList() {
        scenario.log("User verify the alert message of update status of vendor price list");
        vendorPriceListPage.waitFor();
        Assert.assertTrue(vendorPriceListPage.verifyAlertMessage(configLoader.getProperty("vpricelist.alertumessage")));
    }

    @Then("User click on update status button and select status is active")
    public void userClickOnUpdateStatusButtonAndSelectStatusIsActive() throws InterruptedException {
        scenario.log("User click on update status button and select status is active");
        vendorPriceListPage.SelectStatusActive();
    }

    @Then("User click on update status button and select status is Hold")
    public void userClickOnUpdateStatusButtonAndSelectStatusIsHold() throws InterruptedException {
        scenario.log("User click on update status button and select status is Hold");
        vendorPriceListPage.SelectStatusHold();
    }

    @Then("User click on update status button and select status is cancelled")
    public void userClickOnUpdateStatusButtonAndSelectStatusIsCancelled() throws InterruptedException {
        scenario.log("User click on update status button and select status is cancelled");
        vendorPriceListPage.SelectStatusCancelled();
        vendorPriceListPage.waitFor();
    }

    @Then("User click on vendor price list option")
    public void userClickOnVendorPriceListOption() {
        scenario.log("User click on vendor price list option");
        vendorPriceListPage.EnterDetails();
        vendorPriceListPage.waitFor();

    }

    @Then("User click on copy feature button and edit the discount of existing price list")
    public void userClickOnCopyFeatureButtonAndEditTheDiscountOfExistingPriceList() {
        scenario.log("User click on copy feature button and edit the discount of existing price list");
        vendorPriceListPage.CopyPriceList(configLoader.getProperty("vpricelist.udiscount"));
    }

    @Then("User click on edit icon in the price list inquiry page")
    public void userClickOnEditIconInThePriceListInquiryPage() {
        scenario.log("User click on edit icon in the price list inquiry page");
        vendorPriceListPage.ClickEdit();
    }

    @Then("User click on add button in price list page")
    public void userClickOnAddButtonInPriceListPage() {
        scenario.log("User click on add button in price list page");
        vendorPriceListPage.ClickAdd();
    }

    @Then("User click on Delete icon in price list page")
    public void userClickOnDeleteIconInPriceListPage() {
        scenario.log("User click on Delete icon in price list page");
        vendorPriceListPage.ClickDelete();
        vendorPriceListPage.waitFor();

    }

    @Then("User Verify the alert message of price list line item deleted")
    public void userVerifyTheAlertMessageOfPriceListLineItemDeleted() {
        scenario.log("User Verify the alert message of price list line item deleted");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.ClickAccept();
        vendorPriceListPage.waitFor();
        boolean messagetext = vendorPriceListPage
                .verifyAlertMessage(configLoader.getProperty("vpricelist.dalertmessage"));
        Assert.assertTrue(messagetext);
        vendorPriceListPage.waitFor();
    }

    @Then("User enter discount of particular line item")
    public void userEnterDiscountOfParticularLineItem() {
        scenario.log("User enter discount of particular line item");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.CopyPriceList(configLoader.getProperty("vpricelist.udiscount"));
    }

    @Then("User verifies alert message of save price list")
    public void userVerifiesAlertMessageOfSavePriceList() {
        scenario.log("User verifies alert message of save price list");
        boolean messagetext = vendorPriceListPage
                .verifyAlertMessage(configLoader.getProperty("vpricelist.alertmessage"));
        Assert.assertTrue(messagetext);
    }

    @Then("User enter vendor name and click save button in inquiry page")
    public void userEnterVendorNameAndClickSaveButtonInInquiryPage() {
        scenario.log("User enter vendor name and click save button in inquiry page");
        vendorPriceListPage.waitFor();
        scenario.log("user enter vendor name and click save button");
        vendorPriceListPage.enterNameTextbox(CreateVendorPage.vename);
        vendorPriceListPage.clickSaveBtn();
    }

    @Then("User enter vendor name and click search button")
    public void userEnterVendorNameAndClickSearchButton() {
        vendorPriceListPage.waitFor();
        scenario.log("user enter vendor name and click search button");
        vendorPriceListPage.enterNameTextbox(Vname);
        vendorPriceListPage.ClickSearch();
    }

    @Then("User click on vendor price list option in the vendor menu")
    public void userClickOnVendorPriceListOptionInTheVendorMenu() {
        scenario.log("User click on vendor price list option in the vendor menu");
        vendorPriceListPage.EnterDetails1();

    }

    @Then("User click on masters options and click vendor")
    public void userClickOnMastersOptionsAndClickVendor() {
        scenario.log("User click on masters options and click vendor");
        createVendorPage.waitFor();
        createVendorPage.enterDetails();
    }

    @Then("User click on add vendor button and enter all details and click save button")
    public void userClickOnAddVendorButtonAndEnterAllDetailsAndClickSaveButton() {
        scenario.log("User click on add vendor button and enter all details and click save button");
        createVendorPage.ClickButtonAndEnterDetails(configLoader.getProperty("vpricelist.region"),
                configLoader.getProperty("vpricelist.vsegment"), configLoader.getProperty("vpricelist.address"),
                configLoader.getProperty("vpricelist.state"),
                Integer.parseInt(configLoader.getProperty("vpricelist.payment")));
        createVendorPage.verifyAlertMessage("New vendor successfully created.");
        vendorPriceListPage.redirectToPage("url");

    }

    @Then("User enter vendor name in the search bar")
    public void userEnterVendorNameInTheSearchBar() {
        scenario.log("User enter vendor name in the search bar");
        vendorPriceListPage.SearchText(Vname);
    }

    @Then("User enter vendor name and click save button in price list page")
    public void userEnterVendorNameAndClickSaveButtonInPriceListPage() {
        scenario.log("User enter vendor name and click save button in price list page");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.enterNameTextbox(createVendorPage.vename);
        vendorPriceListPage.clickSaveBtn();
    }

    @Then("User click on save button in page")
    public void userClickOnSaveButtonInPage() {
        scenario.log("User click on save button in page");
        vendorPriceListPage.clickSaveBtn();
    }

    @Then("User click on vendor price list option in the vendor menu option")
    public void userClickOnVendorPriceListOptionInTheVendorMenuOption() {
        scenario.log("User click on vendor price list option in the vendor menu option");
        new CreateVendorAPI().createVendor();
        Vname = CreateVendorAPI.VRandomName;
        System.out.println("the created Vendor Name" + Vname);
        new CreateVendorAPI().createVendor();
        Vname1 = CreateVendorAPI.VRandomName;
        System.out.println("the created Vendor Name" + Vname1);

    }

    @Then("User enter vendor name and click save button in page")
    public void userEnterVendorNameAndClickSaveButtonInPage() {
        scenario.log("User enter vendor name and click save button in page");
        vendorPriceListPage.waitFor();
        vendorPriceListPage.enterNameTextbox(Vname1);
        vendorPriceListPage.clickSaveBtn();
    }

    @Then("User verify the price list details along with vendor name")
    public void userVerifyThePriceListDetailsAlongWithVendorName() {
        scenario.log("User verify the price list details along with vendor name");
        System.out.println("the created vendor price list of vendor name is" + Vname);
        System.out.println(vendorPriceListPage.GetVendorText());
        String text = vendorPriceListPage.GetVendorText().trim().split(" ")[1].replace("-", "");
        Assert.assertTrue(Vname.trim().contains(text));
    }
}
