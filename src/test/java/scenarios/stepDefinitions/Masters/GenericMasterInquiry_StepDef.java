package scenarios.stepDefinitions.Masters;

import context.TestContext;
import dbhelper.DbExecutor;
import hooks.Hooks;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.Masters.GenericMasterInquiryPage;
import utilities.ConfigLoader;

public class GenericMasterInquiry_StepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public GenericMasterInquiryPage genericMasterInquiryPage;
    public static String MaterialType = null;

    public GenericMasterInquiry_StepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.genericMasterInquiryPage = testContext.GenericMasterInquiryPage;
    }

    @Then("User click on Generic Master Inquiry")
    public void userClickOnGenericMasterInquiry() {

        genericMasterInquiryPage.GenericMasterClick();
    }

    @Then("user select MasterCodeMaterial and click on search")
    public void userSelectMasterCodeAndClickOnSearch() throws InterruptedException {
        genericMasterInquiryPage.mastersCodeSelect(configLoader.getProperty("genericmaster.masterCodeMaterial"));

    }

    @Then("User enter data in search text field")
    public void userEnterDataInSearchTextField() throws InterruptedException {

        genericMasterInquiryPage.searchTextField(configLoader.getProperty("genericmaster.text"));
        MaterialType = configLoader.getProperty("genericmaster.text");
    }

    @Then("user clicks on delete icon")
    public void userClicksOnDeleteIcon() {

        genericMasterInquiryPage.deleteIcon();
    }

    @Then("user clicks on edit icon")
    public void userClicksOnEditIcon() {

        genericMasterInquiryPage.EditIcon();
    }

    @Then("user updates HSN_Code and click on save button")
    public void userUpdatesAndClickOnSaveButton() {

        genericMasterInquiryPage.HSN(configLoader.getProperty("genericmaster.hsnCode"));
    }

    @Then("user see AlertMessage")
    public void userSee() throws InterruptedException {

        Assert.assertTrue(genericMasterInquiryPage
                .detailsUpdatedMessage(configLoader.getProperty("genericmaster.detailsUpdatedMessage")));
    }

    @Then("user clicks on Add Generic Master Button")
    public void userClicksOnAddGenericMasterButton() {

        genericMasterInquiryPage.addGenericMaster();
    }

    @Then("User click on save button and view error message")
    public void userClickOnSaveButtonAndViewErrorMessage() {

        Assert.assertTrue(genericMasterInquiryPage.saveButtonClick());
    }

    @Then("user enter the mandatory details Master_Code and HSN_Code")
    public void userEnterTheMandatoryDetailsAnd() {

        genericMasterInquiryPage.addMandatoryDetails(configLoader.getProperty("genericmaster.masterCodeMaterial"),
                configLoader.getProperty("genericmaster.hsnCode"));
    }

    @Then("User click on save button and see alert_message")
    public void userClickOnSaveButtonAndSee() throws InterruptedException {

        Assert.assertTrue(genericMasterInquiryPage
                .mandatoryDetailsSave(configLoader.getProperty("genericmaster.detailsCreatedMessage")));
    }

    @Then("user enter the necessary details Master_Code and HSN_Code and Material_Name and Vehicle_Segment and Category")
    public void userEnterTheNecessaryDetailsAndAndAndAnd() {

        genericMasterInquiryPage.necessaryDetails(configLoader.getProperty("genericmaster.masterCodeMaterial"),
                configLoader.getProperty("genericmaster.hsnCode"),
                configLoader.getProperty("genericmaster.materialName"),
                configLoader.getProperty("genericmaster.vehicleSegment"),
                configLoader.getProperty("genericmaster.category"));
    }

    @Then("User select Master_Code_Region from dropdown")
    public void userSelectFromDropdown() throws InterruptedException {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeRegion"));
    }

    @Then("User click on save button and see error message")
    public void userClickOnSaveButtonAndSeeErrorMessage() {

        Assert.assertTrue(genericMasterInquiryPage.regionErrorMessage());
    }

    @Then("user enter Location and City")
    public void userEnterAnd() {

        genericMasterInquiryPage.regionMandatoryDetails(configLoader.getProperty("genericmaster.location"),
                configLoader.getProperty("genericmaster.city"));
    }

    @Then("user enter Location and City and State and Region and Pincode and Description")
    public void userEnterAndAndAndAndAnd() {

        genericMasterInquiryPage.regionNecessaryDetails(configLoader.getProperty("genericmaster.location"),
                configLoader.getProperty("genericmaster.city"), configLoader.getProperty("genericmaster.state"),
                configLoader.getProperty("genericmaster.region"), configLoader.getProperty("genericmaster.pincode"),
                configLoader.getProperty("genericmaster.description"));
    }

    @Then("user enter rack number")
    public void userEnter() {

        genericMasterInquiryPage.rackNumbers(configLoader.getProperty("genericmaster.rackNumber"));
    }

    @Then("user enter service type")
    public void userEnterServiceType() {

        genericMasterInquiryPage.serviceType(configLoader.getProperty("genericmaster.serviceType"));
    }

    @Then("user enter user type")
    public void userEnterUserType() {

        genericMasterInquiryPage.userType(configLoader.getProperty("genericmaster.userType"));
    }

    @Then("user enter app user type")
    public void userEnterAppUserType() {

        genericMasterInquiryPage.appUserType(configLoader.getProperty("genericmaster.appUserType"));
    }

    @Then("user enter Main_Region and Region_Code for the main region")
    public void userEnterAndForTheMainRegion() {

        genericMasterInquiryPage.mainRegion(configLoader.getProperty("genericmaster.mainRegion"),
                configLoader.getProperty("genericmaster.regionCode"));
    }

    @Then("user enter vendor name for Transport vendor")
    public void userEnterVendorNameForTransportVendor() {

        genericMasterInquiryPage.transportVendor(configLoader.getProperty("genericmaster.vendorName"));
    }

    @Then("User select Master_Code_Rack from dropdown")
    public void userSelectMaster_Code_RackFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeRack"));
    }

    @Then("User select Master_Code_Service from dropdown")
    public void userSelectMaster_Code_ServiceFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeService"));
    }

    @Then("User select Master_Code_User from dropdown")
    public void userSelectMaster_Code_UserFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeUser"));
    }

    @Then("User select Master_Code_App from dropdown")
    public void userSelectMaster_Code_AppFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeApp"));
    }

    @Then("User select Master_Code_main_region from dropdown")
    public void userSelectMaster_Code_main_regionFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeMainRegion"));
    }

    @Then("User select Master_Code_Transport from dropdown")
    public void userSelectMaster_Code_TransportFromDropdown() {

        genericMasterInquiryPage.masterCodeSelect(configLoader.getProperty("genericmaster.masterCodeTransport"));
    }

    @Then("user see Delete and click on Ok")
    public void userSeeAndClickOnOk() throws InterruptedException {

        genericMasterInquiryPage.deleteMessage(configLoader.getProperty("genericmaster.deleteMessage"));
    }

    @Then("user see Delete successfully deleted message")
    public void userSeeSuccessfullyDeletedMessage() throws InterruptedException {

        Assert.assertTrue(genericMasterInquiryPage
                .deleteSuccessfulMessage(configLoader.getProperty("genericmaster.deleteSuccessfulMessage")));
    }

    @Then("user verify the existing data")
    public void userVerifyTheExistingData() {

        Assert.assertTrue(genericMasterInquiryPage.verifyMaterialList());
    }

}
