package scenarios.stepDefinitions.Masters;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import scenarios.stepDefinitions.Purchase.GRN_Step;
import utilities.ConfigLoader;
import pages.Masters.ProductStockItemPage;

public class ProductStockItem_Stepdefs {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    private Scenario scenario;
    private DbExecutor dbExecutor;
    public ProductStockItemPage ProductStockItemPage;
    public static String Brand = null;
    public static String Brands = null;

    public ProductStockItem_Stepdefs(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.ProductStockItemPage = testContext.ProductStockItemPage;
    }

    @When("User click on Masters option")
    public void userClickOnMastersOption() {
        ProductStockItemPage.waitFor();
//        ProductStockItemPage.goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/customer/searchcustomerbycode.html");
        ProductStockItemPage.hamburgerIcon();
        scenario.log("user click on the master option");

        scenario.log("user click on Product Stock Items");
        Assert.assertTrue(true);
    }

    @Then("user click on products stock items")
    public void userClickOnProductsStockItems() {
        ProductStockItemPage.ProductClick();
    }

    @Then("user click on add material button")
    public void userClickOnAddMaterialButton() {

        ProductStockItemPage.addMaterial();

    }

    @Then("user enters Main_Category and Sub_Category and Name and Code and HSN_Code and Vehicle_Segment")
    public void userEntersAndAndAndAndAnd() throws InterruptedException {

        ProductStockItemPage.basicMandatory(configLoader.getProperty("productStockItem.mainCategory"),
                configLoader.getProperty("productStockItem.subCategory1"),
                configLoader.getProperty("productStockItem.Name"),
                configLoader.getProperty("productStockItem.vehicleSegment"));

    }

    @Then("user click on Tax tab")
    public void userClickOnTaxTab() {

        ProductStockItemPage.taxTab();
    }

    @Then("user click on Tax plus icon")
    public void userClickOnTaxPlusIcon() {

        ProductStockItemPage.taxAddButton();
    }

    @Then("user enters Tax Name")
    public void userEntersTaxName() {

        ProductStockItemPage.taxSelectionDropDown(configLoader.getProperty("productStockItem.taxName"));
    }

    @Then("User click on Ok button")
    public void userClickOnOkButton() {

        ProductStockItemPage.OkButton();
    }

    @Then("user click on Save button")
    public void userClickOnSaveButton() {

        ProductStockItemPage.SaveButton();

    }

    @Then("user verify the notification message and click ok button")
    public void userVerifyTheNotificationMessageAndClickOkButton() throws InterruptedException {

        Assert.assertTrue(ProductStockItemPage.materialSuccessfullyAddedMessage(
                configLoader.getProperty("productStockItem.materialSuccessfullyAddedMessage")));
    }

    @Then("user enters main category and click on search")
    public void userEntersAndClickOnSearch() {

        ProductStockItemPage.mainCategory(configLoader.getProperty("productStockItem.mainCategory"));
    }

    @Then("user click on delete icon.")
    public void userClickOnDeleteIcon() {

        ProductStockItemPage.deleteButton();

    }

    @Then("user verify the alert message and click ok button")
    public void userVerifyTheAlertMessageAndClickOkButton() throws InterruptedException {

        ProductStockItemPage.deleteMessage(configLoader.getProperty("productStockItem.deleteMessage"));
    }

    @Then("user verify the alerts message and click ok button")
    public void userVerifyTheAlertsMessageAndClickOkButton() throws InterruptedException {

        Assert.assertTrue(ProductStockItemPage
                .deleteSuccessfulMessage(configLoader.getProperty("productStockItem.deleteSuccessfulMessage")));

    }

    @Then("user click on edit icon")
    public void userClickOnEditIcon() {

        ProductStockItemPage.editButton();
    }

    @Then("user verify the alert message and clicks ok button")
    public void userVerifyTheAlertMessageAndClicksOkButton() throws InterruptedException {

        Assert.assertTrue(ProductStockItemPage
                .materialUpdateMessage(configLoader.getProperty("productStockItem.materialUpdateMessage")));
    }

    @Then("user edit Main_Category and Sub_Category and Display_Sequence_No")
    public void userEditAndAnd() {

        ProductStockItemPage.editMaterial(configLoader.getProperty("productStockItem.mainCategory1"),
                configLoader.getProperty("productStockItem.subCategory"),
                configLoader.getProperty("productStockItem.displaySequenceNo"));
    }

    @Then("user enters Main Category and Product Brand and click on search")
    public void userEntersAndAndClickOnSearch() {

        ProductStockItemPage.mainSubBrands(configLoader.getProperty("productStockItem.mainCategory1"),
                configLoader.getProperty("productStockItem.productBrand"));

    }

    @Then("user click on save without entering any data and should see error message")
    public void userClickOnSaveWithoutEnteringAnyDataAndShouldSeeErrorMessage() {

        Assert.assertTrue(ProductStockItemPage.nullClick());
    }

    @Then("user enters Main_Category and Sub_Category and Name and Code and HSN_Code and Vehicle_Segment and UOM and Is_Offer and Is_Fastmoving and Product_Brand")
    public void userEntersAndAndAndAndAndAndAndAndAnd() throws InterruptedException {

        ProductStockItemPage.allItems(configLoader.getProperty("productStockItem.mainCategory"),
                configLoader.getProperty("productStockItem.subCategory1"),
                configLoader.getProperty("productStockItem.name"),
                configLoader.getProperty("productStockItem.vehicleSegment"),
                configLoader.getProperty("productStockItem.UOM"), configLoader.getProperty("productStockItem.isOffer"),
                configLoader.getProperty("productStockItem.isFastmoving"),
                configLoader.getProperty("productStockItem.productBrands"));
    }

    @Then("user enter Product Code and click on search")
    public void userEnterAndClickOnSearch() {

        ProductStockItemPage.productCode(configLoader.getProperty("productStockItem.mainCategory1"),
                configLoader.getProperty("productStockItem.productBrand"));
    }

    @Then("user click on Compatibility tab")
    public void userClickOnCompatibilityTab() {

        ProductStockItemPage.CompatibilityTab();

    }

    @Then("user click on price tab")
    public void userClickOnPriceTab() {

        ProductStockItemPage.PriceTab();
    }

    @Then("user edit price tab details MRP and Discount and Max_Discount")
    public void userEditPriceTabDetailsAndAnd() {

        ProductStockItemPage.priceEdit(configLoader.getProperty("productStockItem.MRP"),
                configLoader.getProperty("productStockItem.Discount"),
                configLoader.getProperty("productStockItem.maxDiscount"));
    }

    @Then("user click on Additional MRP tab")
    public void userClickOnAdditionalMRPTab() {

        ProductStockItemPage.AdditionalMRPTab();
    }

    @Then("user click on add button and enter Material_Type and Product_Brand and MRP")
    public void userClickOnAddButtonAndEnterAndAnd() {

        ProductStockItemPage.additonalMrpData(configLoader.getProperty("productStockItem.materialType"),
                configLoader.getProperty("productStockItem.productItemBrand"),
                configLoader.getProperty("productStockItem.MRP"));
    }

    @Then("User click on Okay button.")
    public void userClickOnOkayButton() {

        ProductStockItemPage.additionalOkayButton();
    }

    @Then("user click on Alternate Items")
    public void userClickOnAlternateItems() {

        ProductStockItemPage.alternateItemTab();
    }

    @Then("user click on Add icon")
    public void userClickOnAddIcon() {

        ProductStockItemPage.alternateAdd();
    }

    @Then("user enter part number and click on search icon")
    public void userEnterPartNumberAndClickOnSearchIcon() {

        ProductStockItemPage.partnumber(configLoader.getProperty("productStockItem.partNumber"));
    }

    @Then("user select part number and click on Ok button")
    public void userSelectPartNumberAndClickOnOkButton() {

        ProductStockItemPage.alternateselectandok();
    }

    @Then("user clicks on Save button")
    public void userClicksOnSaveButton() throws InterruptedException {

        ProductStockItemPage.SaveMaterial();
    }

    @Then("user enter Vehicle_Make and Vehicle_Model and click on search")
    public void userEnterAndAndClickOnSearch() throws InterruptedException {

        ProductStockItemPage.vehicleModel(configLoader.getProperty("productStockItem.vehicleMake"),
                configLoader.getProperty("productStockItem.vehicleModel"));
    }

    @Then("user select vehicle variant and click on Ok button")
    public void userSelectVehicleVariantAndClickOnOkButton() {

        ProductStockItemPage.selectVariant();
    }

    @Then("user should enter text on search textfield")
    public void userShouldEnterTextOnSearchTextfield() {
        ProductStockItemPage.enterSearchField(configLoader.getProperty("productStockItem.Search"));
        Brand = configLoader.getProperty("productStockItem.Search");
    }

    @Then("user verify the line item")
    public void userVerifyTheLineItem() {
        Assert.assertTrue(ProductStockItemPage.verifyVendorNameList());
    }

    @Then("user verify the line items")
    public void verifiesVendorNameList() {
        Assert.assertTrue(ProductStockItemPage.verifiesVendorNameList());
    }

    @Then("user should enter text on search textfields")
    public void userShouldEnterTextOnSearchTextfields() {
        ProductStockItemPage.enterSearchField(configLoader.getProperty("productStockItem.productBrand"));
        Brands = configLoader.getProperty("productStockItem.productBrand");
    }

    @Then("user click on gallery tab")
    public void userClickOnGalleryTab() {
        ProductStockItemPage.galleryClick();

    }
}
