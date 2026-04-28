package scenarios.stepDefinitions.Masters;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;

import pages.Masters.OfferPackageInquiryPage;
import utilities.ConfigLoader;

public class OfferPackageInquiry_StepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public OfferPackageInquiryPage OfferPackageInquiryPage;
    public static String SearchType = null;

    public OfferPackageInquiry_StepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.OfferPackageInquiryPage = testContext.OfferPackageInquiryPage;
    }

    @Then("user click on Offer Package Inquiry")
    public void userClickOnOfferPackageInquiry() {

        OfferPackageInquiryPage.OfferPackageInquiry();

    }

    @Then("User select status and click search button")
    public void userSelectAndClickSearchButton() {

        OfferPackageInquiryPage.status(configLoader.getProperty("offerpackage.status"));
    }

    @Then("User click on delete icon")
    public void userClickOnDeleteIcon() {

        OfferPackageInquiryPage.deleteButton();
    }

    @Then("user see alertMessage1 and clicks on Ok")
    public void userSeeAndClickOnOk() throws InterruptedException {

        OfferPackageInquiryPage.deleteMessage(configLoader.getProperty("offerpackage.deleteMessage"));

    }

    @Then("user see alertMessage2 successfully deleted message")
    public void userSeeSuccessfullyDeletedMessage() throws InterruptedException {

        Assert.assertTrue(OfferPackageInquiryPage
                .deleteSuccessfulMessage(configLoader.getProperty("offerpackage.deleteSuccessfulMessage")));
    }

    @Then("User click on Add button")
    public void userClickOnAddButton() {

        OfferPackageInquiryPage.AddButtonClick();

    }

    @Then("click on Save button and see error message")
    public void clickOnSaveButtonAndSeeErrorMessage() {

        Assert.assertTrue(OfferPackageInquiryPage.SaveButtonClick());
    }

    @Then("User enter valid details on search textfield search_text")
    public void userEnterValidDetailsOnSearchTextfield() {

        OfferPackageInquiryPage.searchtextfield();
//        SearchType = configLoader.getProperty("offerpackage.searchText");
    }

    @Then("User click on edit icon")
    public void userClickOnEditIcon() {

        OfferPackageInquiryPage.editiconclick();
    }

    @Then("user edit Vehicle Segment and Brand from basic tab")
    public void userEditAndFromBasicTab() {

        OfferPackageInquiryPage.editBasic(configLoader.getProperty("offerpackage.vehicleSegments"),
                configLoader.getProperty("offerpackage.brand"));
    }

    @Then("user enter Tax Name")
    public void userEnterTaxName() throws InterruptedException {

        OfferPackageInquiryPage.taxSelect(configLoader.getProperty("offerpackage.taxName"));
    }

    @Then("user verifies the notification message Alertmessages and click ok button")
    public void userVerifiesTheNotificationMessageAndClickOkButton() throws InterruptedException {

        Assert.assertTrue(OfferPackageInquiryPage
                .updateSuccessfulMessages(configLoader.getProperty("offerpackage.updateSuccessfulMessages")));
    }

    @Then("user clicks on Save buttons")
    public void userClicksOnSaveButtons() {

        OfferPackageInquiryPage.saveButton();
    }

    @Then("user clicks delete icon")
    public void userClicksDeleteIcon() {

        OfferPackageInquiryPage.deleteIcon();
    }

    @Then("User should verify the line item of searched result")
    public void userShouldVerifyTheLineItemOfSearchedResult() {

        OfferPackageInquiryPage.verifyOfferPackageList();
    }

    @Then("User enter necessary fields")
    public void userEnterNecessaryFields() {

        OfferPackageInquiryPage.necessaryFields(configLoader.getProperty("offerpackage.type"),
                configLoader.getProperty("offerpackage.applicationType"),
                configLoader.getProperty("offerpackage.vehicleSegment"));

    }

    @Then("user see successful alert message and click on OK button")
    public void userSeeSuccessfulAlertMessageAndClickOnOKButton() throws InterruptedException {

        OfferPackageInquiryPage.saveSuccessful(configLoader.getProperty("offerpackage.saveMessage"));
    }

    @Then("User enter mandatory fields")
    public void userEnterMandatoryFields() {

        OfferPackageInquiryPage.mandatoryFields(configLoader.getProperty("offerpackage.type"),
                configLoader.getProperty("offerpackage.applicationType"));

    }

    @Then("user select type as Promocode")
    public void userSelectTypeAsPromocode() {

        OfferPackageInquiryPage.selectType(configLoader.getProperty("offerpackage.type"));
    }

    @Then("user should click on Customer List tab")
    public void userShouldClickOnCustomerListTab() {

        OfferPackageInquiryPage.CustomerTabClick();
    }

    @Then("user should select the product item textbox and click on Generate promocode")
    public void userShouldSelectTheProductItemTextboxAndClickOnGeneratePromocode() {

        OfferPackageInquiryPage.ProductSelectForSamePromocode();
    }

    @Then("user should select the product item textbox and click on Generate different promocode")
    public void userShouldSelectTheProductItemTextboxAndClickOnGenerateDifferentPromocode() {

        OfferPackageInquiryPage.ProductSelectForDifferentPromocode();
    }
}
