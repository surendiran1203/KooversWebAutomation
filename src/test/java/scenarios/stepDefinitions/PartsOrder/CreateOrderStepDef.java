package scenarios.stepDefinitions.PartsOrder;

import api.applicationApi.CreateCustomerApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Dashboard.HomePage;
import pages.PartsOrder.BulkUploadPage;
import pages.PartsOrder.CreateOrderPage;
import utilities.ConfigLoader;

import java.util.List;
import java.util.Map;

public class CreateOrderStepDef {
    private final DbExecutor dbExecutor;
    public ConfigLoader configLoader;
    public CreateOrderPage createOrderpage;
    public BulkUploadPage bulkUploadPage;
    public CustomerPage customerPage;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    public HomePage homepage;

    public CreateOrderStepDef(TestContext testContext) {
        this.scenario = testContext.scenario;
        this.customerPage = testContext.customerPage;
        this.dbExecutor = testContext.dbExecutor;
        this.configLoader = testContext.configLoader;
        this.createOrderpage = testContext.createOrderpage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.scenarioContext = testContext.scenarioContext;
        this.homepage = testContext.homepage;
    }

    @Then("User lands in Create Order Page and verifies the title of the page")
    public void userLandsInCreateOrderPageAndVerifiesTheTitleOfThePage() throws InterruptedException {
        scenario.log("User lands in Create Order Page and verifies the title of the page");
        Map<String, String> result = new CreateCustomerApi().createCustomer();
        System.out.println("the created customer name is" + result.get("customername"));
        scenarioContext.setCname(result.get("customername"));
        scenarioContext.setCcode(result.get("customercode"));
        System.out.println("the created customer code is" + result.get("customercode"));
        homepage.clickRefreshCustomerList();
        homepage.waitFor();
        bulkUploadPage.HamburgerIcons();
        createOrderpage.clickCreateOrderButton();
        createOrderpage.waitFor();
        createOrderpage.clickCreateOrder();
        createOrderpage.TitlePageOrder(configLoader.getProperty("createorder.title"));
    }

    @Then("User click on add item button with out entering mandatory details")
    public void userClickOnAddItemButtonWithOutEnteringMandatoryDetails() {
        scenario.log("User click on add item button with out entering mandatory details");
        createOrderpage.addItem();
    }

    @Then("User verify  error-messages of mandatory fields")
    public void userVerifyErrorMessagesOfMandatoryFields() {
        scenario.log("User verify  error-messages of mandatory fields");
        Assert.assertEquals(createOrderpage.ErrorMessage(), configLoader.getProperty("createorder.errormessage"));
        System.out.println(createOrderpage.ErrorMessage());
    }

    @Then("User selects customer name from the auto suggestions")
    public void userSelectsCustomerNameFromTheAutoSuggestions() {
        scenario.log("User selects customer name from the auto suggestions");
        createOrderpage.enterNameTextbox(scenarioContext.getCcode());
        createOrderpage.waitFor();
        System.out.println("created customer code is" + scenarioContext.getCcode());
    }

    @Then("User selects assign To from dropdown field")
    public void userSelectsAssignToFromDropdownField() {
        scenario.log("User selects assign To from dropdown field");
        createOrderpage.SelectDropdown(configLoader.getProperty("createorder.assign"));
    }

    @Then("User enter enquiryNo and click search icon")
    public void userEnterEnquiryNoAndClickSearchIcon() {
        scenario.log("User enter enquiryNo and click search icon");
        createOrderpage.ClickSearchIcons();
    }

    @Then("User click on Add item button in the order page")
    public void userClickOnAddItemButtonInTheOrderPage() {
        scenario.log("User click on Add item button in the order page");
        createOrderpage.addItem();
    }

    @And("User clicks Common Items Radio Button")
    public void userClicksCommonItemsRadioButton() {
        scenario.log("User clicks Common Items Radio Button");
        createOrderpage.ClickCommonItems();

    }

    @Then("User click on save button in the add material popup")
    public void userClickOnSaveButtonInTheAddMaterialPopup() {
        scenario.log("User click on save button in the add material popup");
        createOrderpage.ClickSaveBtn();
    }

    @Then("User click on Search icon")
    public void userClickOnSearchIcon() {
        scenario.log("User click on Search icon");
        createOrderpage.waitFor();
        createOrderpage.ClickSearchIcons();

    }

    @Then("User clicks  add button in add material popup")
    public void userClicksAddButtonInAddMaterialPopup() {
        scenario.log("User clicks  add button in add material popup");
        createOrderpage.ClickAddBtn();
    }

    @Then("User enter quantity for selected parts in the add material popup")
    public void userEnterQuantityForSelectedPartsInTheAddMaterialPopup() {
        scenario.log("User enter quantity for selected parts in the add material popup");
        createOrderpage.EnterQuantity(configLoader.getProperty("createorder.quantity1"));
        createOrderpage.waitFor();
    }

    @Then("User click on save button in add material popup")
    public void userClickOnSaveButtonInAddMaterialPopup() {
        scenario.log("User click on save button in add material popup");
        createOrderpage.waitFor();
        createOrderpage.ClickSave();

    }

    @Then("User click on save order button in the order page")
    public void userClickOnSaveOrderButtonInTheOrderPage() {
        scenario.log("User click on save order button in the order page");
        createOrderpage.waitFor();
        createOrderpage.ClickButtonDisplayed();
    }

    @Then("User verifies the alert message and click ok button")
    public void userVerifiesTheAlertMessageAndClickOkButton() {
        scenario.log("User verifies the alert message and click ok button");
        createOrderpage.verifyAlertMessage(configLoader.getProperty("createorder.notificationmessage"));
        List<Map<String, String>> orderResultC = dbExecutor.getOrderDetails("CUSTOMER_ID");
        System.out.println(orderResultC.get(0).get("CUSTOMER_ID"));
        scenarioContext.setCommonItemsCreatedOrderNum(orderResultC.get(0).get("ORDER_NUM"));
        Assert.assertNotNull(orderResultC);
    }

    @Then("User verify the alert message and click ok button")
    public void userVerifyTheAlertMessageAndClickOkButton() {
        scenario.log("User verify the alert message and click ok button");
        createOrderpage.verifyAlertMessage(configLoader.getProperty("createorder.notificationmessage"));
        List<Map<String, String>> orderResultC = dbExecutor.getOrderDetails("CUSTOMER_ID");
        System.out.println(orderResultC.get(0).get("CUSTOMER_ID"));
        System.out.println("the created order number is" + orderResultC.get(0).get("ORDER_NUM")
                + "using common items in add material section");
        Assert.assertNotNull(orderResultC);
    }

    @Then("User clicks on Add item button in the order page for creating order using vehicle number")
    public void userClicksOnAddItemButtonInTheOrderPageForCreatingOrderUsingVehicleNumber() {
        scenario.log("User clicks on Add item button in the order page for creating order using vehicle number");
        createOrderpage.addItem();
    }

    @Then("User enter vehicle number in the add material popup")
    public void userEnterVehicleNumberInTheAddMaterialPopup() {
        scenario.log("User enter vehicle number in the add material popup");
        createOrderpage.EnterVehicleNumber(configLoader.getProperty("createorder.vehiclenumber"));
    }

    @Then("User enter Part name and click search button in page")
    public void userEnterPartNameAndClickSearchButtonInPage() {
        scenario.log("User enter Part name and click search button");
        createOrderpage.EnterPartName(configLoader.getProperty("createorder.partName"));
        createOrderpage.clickCategories();

    }

    @Then("User clicks on add button in the add material popup")
    public void userClicksOnAddButtonInTheAddMaterialPopup() {
        scenario.log("User clicks on add button in the add material popup");
        createOrderpage.waitFor();
        createOrderpage.ClickBtn();
    }

    @Then("User verify alert message and click Ok button")
    public void userVerifyAlertMessageAndClickOkButton() {
        scenario.log("User verify alert message and click Ok button");
        createOrderpage.verifyAlertMessage(configLoader.getProperty("createorder.notificationmessage"));
        List<Map<String, String>> orderResult = dbExecutor.getVehicleOrderDetails("CUSTOMER_CODE");
        System.out.println("the created order number is" + orderResult.get(0).get("ORDER_NUM"));
        System.out.println(
                "the order created using" + orderResult.get(0).get("VEHICLE_NUMBER") + "following vehicle number");
        Assert.assertNotNull(orderResult);
    }

    @Then("User clicks on Add item button in the order page for creating order using part number")
    public void userClicksOnAddItemButtonInTheOrderPageForCreatingOrderUsingPartNumber() {
        scenario.log("User clicks on Add item button in the order page for creating order using part number");
        createOrderpage.addItem();
    }

    @Then("User click on part number option in add material popup")
    public void userClickOnPartNumberOptionInAddMaterialPopup() {
        scenario.log("User click on part number option in add material popup");
        createOrderpage.ClickPartNumber();
    }

    @Then("User enters part number and click search button")
    public void userEntersPartNumberAndClickSearchButton() {
        scenario.log("User enters part number and click search button");
        createOrderpage.EnterPartNumber(configLoader.getProperty("createorder.partnumber"));
        createOrderpage.ClickSearchIconPartNumber();
        createOrderpage.clickAddBtn1();
    }

    @Then("User click on save button in the add material")
    public void userClickOnSaveButtonInTheAddMaterial() {
        scenario.log("User click on save button in the add material");
        createOrderpage.ClickSaveBtn();
        createOrderpage.waitFor();
        createOrderpage.SelectDropdownMake(configLoader.getProperty("createorder.make"));
    }

    @Then("User verify an alert message and Click ok button")
    public void userVerifyAnAlertMessageAndClickOkButton() {
        scenario.log("User verify an alert message and Click ok button");
        createOrderpage.verifyAlertMessage(configLoader.getProperty("createorder.notificationmessage"));
        List<Map<String, String>> orderResult = dbExecutor.getVehiclePartNumberOrderDetails("CUSTOMER_CODE");
        System.out.println("the created order number is" + orderResult.get(0).get("ORDER_NUM"));
        System.out.println("the order created using" + orderResult.get(0).get("MAT_CODE") + " of following partnumber");
        System.out.println("the partcode of the Material Name is " + orderResult.get(0).get("MAT_NAME"));
        Assert.assertNotNull(orderResult);
    }

    @Then("User verify the alert message of customer creation and click ok button in order page")
    public void userVerifyTheAlertMessageOfCustomerCreationAndClickOkButtonInOrderPage() {
        // mandatory fields
        scenario.log("User verify the alert message of customer creation and click ok button in order page");
        boolean result1 = customerPage.verifyAlertMessage(configLoader.getProperty("customer.alertmessage"));
        scenario.log("User verifies the alert message " + result1);
        Assert.assertTrue(result1);
    }

    @Then("User click on Search icon in popup")
    public void userClickOnSearchIconInPopup() {
        scenario.log("User click on Search icon in popup");
        createOrderpage.clickIcon();
    }

    @Then("User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup in page")
    public void userSelectBrandAndSelectModelAndSelectFuelTypeAndSelectYearAndSelectVariantFromSelectVehiclePopupInPage() {
        scenario.log(
                "User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup");
        createOrderpage.selectVehicleDetails();
    }

    @Then("User click on Select Vehicle button in add material popup in page")
    public void userClickOnSelectVehicleButtonInAddMaterialPopupInPage() {
        scenario.log("User click on Select Vehicle button in add material popup");
        createOrderpage.ClickVehicleButton();
    }

    @Then("User click on add button in  add material popup in page")
    public void userClickOnAddButtonInAddMaterialPopupInPage() {
        scenario.log("User click on add button in  add material popup");
        createOrderpage.clickAddBtn();
        createOrderpage.waitFor();

    }

    @Then("User select brand from dropdown list")
    public void userSelectBrandFromDropdownList() {
        scenario.log("User selects brand from dropdown");
        createOrderpage.selectbrand();
    }

    @And("User enter invalid {string} and {string} and {string} and {string}")
    public void userEnterInvalidAndAndAnd(String Customercategory, String vehiclenumber, String enquirynumber,
                                          String ordercomments) {
        createOrderpage.EnterInvaliddatacat(Customercategory, vehiclenumber, enquirynumber, ordercomments);

    }

    @Then("verify if the invalid text exists")
    public void verifyIfTheInvalidTextExists() {
        String actualValue = createOrderpage.getEnteredinvaliddatacreate();
        Assert.assertTrue(actualValue == null || actualValue.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualValue1 = createOrderpage.getEnteredinvaliddatavnum();
        Assert.assertTrue(actualValue1 == null || actualValue1.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualValue2 = createOrderpage.getEnteredinvaliddataenu();
        Assert.assertTrue(actualValue2 == null || actualValue2.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualValue3 = createOrderpage.getEnteredinvaliddataocom();
        Assert.assertTrue(actualValue3 == null || actualValue3.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

    }

    @And("User enter invalid {string} and {string} in the create order page")
    public void userEnterInvalidAndInTheCreateOrderPage(String partcode, String quan) {
        createOrderpage.enterinvalidquapcode(partcode, quan);

    }

    @Then("user Verify if the invalid quantity and partcode text exists in create order page")
    public void userVerifyIfTheInvalidQuantityAndPartcodeTextExistsInCreateOrderPage() {
        String actualValue6 = createOrderpage.getEnteredinvalidquant();
        Assert.assertTrue(actualValue6 == null || actualValue6.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
        String actualValue9 = createOrderpage.getEnteredinvalidpcode();
        Assert.assertTrue(actualValue9 == null || actualValue9.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
    }

    @And("user enter invalid {string} and {string} in material popup")
    public void userEnterInvalidAndInMaterialPopup(String vnumber, String partname) {
        createOrderpage.enterinvalidvehnumpname(vnumber, partname);
    }

    @Then("user verify if the invalid vnumber and partname text exists in the fields")
    public void userVerifyIfTheInvalidVnumberAndPartnameTextExistsInTheFields() {
        String actualv = createOrderpage.getEnteredinvalidvn();
        Assert.assertTrue(actualv == null || actualv.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualva = createOrderpage.getEnteredinvalidpname();
        Assert.assertTrue(actualva == null || actualva.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

    }

    @And("User enter invalid {string} in the material popup")
    public void userEnterInvalidInTheMaterialPopup(String partnumber) {
        createOrderpage.enterinvalidpartnumber(partnumber);
    }

    @Then("User verify if the invalid partnumber text exists in field")
    public void userVerifyIfTheInvalidPartnumberTextExistsInField() {
        String actuala = createOrderpage.getEnteredinvalidpnum();
        Assert.assertTrue(actuala == null || actuala.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
    }

    @And("User enter invalid {string} in the material popup page")
    public void userEnterInvalidInTheMaterialPopupPage(String quantity) {
        createOrderpage.enterQty(quantity);
        createOrderpage.waitFor();
        // createOrderpage.enterinvalidqty(quantity);
    }

    @Then("Verify if the invalid quantity text exists")
    public void verifyIfTheInvalidQuantityTextExists() {
        String actualValue4 = createOrderpage.getEnteredinvalidqty();
        Assert.assertTrue(actualValue4 == null || actualValue4.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
    }






}
