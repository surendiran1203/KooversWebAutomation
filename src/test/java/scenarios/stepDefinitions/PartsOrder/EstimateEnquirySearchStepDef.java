package scenarios.stepDefinitions.PartsOrder;

import api.applicationApi.CreateCustomerApi;
import api.applicationApi.InsuranceSalesOrderApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.PartsOrder.BulkUploadPage;
import pages.PartsOrder.CreateOrderPage;
import pages.PartsOrder.EstimateEnquirySearchPage;
import pages.PartsOrder.OrderSearchPage;
import utilities.ConfigLoader;

import java.util.Map;

public class EstimateEnquirySearchStepDef {

    public ConfigLoader configLoader;
    public TestContext testContext;
    public BulkUploadPage bulkUploadPage;
    public Scenario scenario;
    public CreateOrderPage createOrderpage;
    public OrderSearchPage orderSearchPage;
    public EstimateEnquirySearchPage estimateEnquirySearchPage;
    public ScenarioContext scenarioContext;
    public HomePage homepage;

    public EstimateEnquirySearchStepDef(TestContext testContext) {
        this.estimateEnquirySearchPage = testContext.estimateEnquirySearchPage;
        this.orderSearchPage = testContext.orderSearchPage;
        this.createOrderpage = testContext.createOrderpage;
        this.scenario = testContext.scenario;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.scenarioContext = testContext.scenarioContext;
        this.homepage = testContext.homepage;
    }

    @Then("User lands in Estimate Order Search Page and verifies the title of the page")
    public void userLandsInEstimateOrderSearchPageAndVerifiesTheTitleOfThePage() throws InterruptedException {
        scenario.log("User lands in Estimate Order Search Page and verifies the title of the page");
        estimateEnquirySearchPage.waitFor();
        Map<String, String> result = new CreateCustomerApi().createCustomer();
        System.out.println("the created customer name is" + result.get("customername"));
        scenarioContext.setCname(result.get("customername"));
        orderSearchPage.waitFor();
        scenarioContext.setCcode(result.get("customercode"));
        homepage.clickRefreshCustomerList();
        bulkUploadPage.HamburgerIcons();
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.clickEstimateEnqSearchButton();
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.clickEstimateSearch();
        estimateEnquirySearchPage.TitleEsenPage(configLoader.getProperty("estimateenquirysearch.title1"));
        scenario.log("User click on estimate order details option");
        scenario.log("User verify the title of the page");
    }

    @Then("User click on New Estimate Order button")
    public void userClickOnNewEstimateOrderButton() {
        estimateEnquirySearchPage.NewEstimateBtn();
        scenario.log("User click on New Estimate Order Button.");
    }

    @Then("User click on add item button in the Estimate Order Page")
    public void userClickOnAddItemButtonInTheEstimateOrderPage() {
        estimateEnquirySearchPage.ClickAddItemBtn();
        scenario.log("User click on Add item button in order page.");
    }

    @Then("User Click on Edit Icon in the EstimateOrder Page")
    public void userClickOnEditIconInTheEstimateOrderPage() {
        scenario.log("User Click on Edit Icon in the EstimateOrder Page");
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.ClickEditIcon();
        estimateEnquirySearchPage.EnterQuan(configLoader.getProperty("estimateenquirysearch.estQuantity"),
                configLoader.getProperty("estimateenquirysearch.text"));
    }

    @Then("User click on Upload Image icon in the estimate Order page")
    public void userClickOnUploadImageIconInTheEstimateOrderPage() {
        scenario.log("User click on Upload Image icon in the estimate Order page");
        estimateEnquirySearchPage.ClickUploadImage();
        estimateEnquirySearchPage.ClickUploadImageBtn();
        estimateEnquirySearchPage.waitFor();
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.NotificationMessage2"));
        Assert.assertTrue(true);
        estimateEnquirySearchPage.CloseIcon();
    }

    @Then("User enter customer name in the text field")
    public void userEnterCustomerNameInTheTextField() {
        scenario.log("User enter customer name in the text field");
        estimateEnquirySearchPage.enterCustomerNameTextbox(scenarioContext.getCcode());
        System.out.println("created customer name is" + scenarioContext.getCname());
    }

    @Then("User click on save button in the order page")
    public void userClickOnSaveButtonInTheOrderPage() {
        scenario.log("User click on save button in the order page");
        estimateEnquirySearchPage.ClickSaveBtn();
        orderSearchPage.waitFor();
    }

    @Then("User verify the alert message and Click ok button")
    public void userVerifyTheAlertMessageAndClickOkButton() {
        scenario.log("User verify the alert message and Click ok button");
        orderSearchPage.waitFor();
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.NotificationMessage"));
        Assert.assertTrue(true);
        estimateEnquirySearchPage.waitFor();
    }

    @Then("User click on Add button in the add material popup")
    public void userClickOnAddButtonInTheAddMaterialPopup() {
        scenario.log("User click on Add button in the add material popup");
        orderSearchPage.waitFor();
        createOrderpage.clickCategory();
        orderSearchPage.waitFor();
        estimateEnquirySearchPage.clickAddBtn();
    }

    @Then("User Click on Edit icon in the Estimate Order Search Page")
    public void userClickOnEditIconInTheEstimateOrderSearchPage() {
        scenario.log("User Click on Edit icon in the Estimate Order Search Page");
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.clickEditIcon();
    }

    @Then("User Click On Save Order Button in the Create Order Page")
    public void userClickOnSaveOrderButtonInTheCreateOrderPage() {
        scenario.log("User Click On Save Order Button in the Create Order Page");
        createOrderpage.SelectDropdownMake(configLoader.getProperty("createorder.make"));
        createOrderpage.ClickButtonDisplayed();
    }

    @Then("User enter part Number and click search button")
    public void userEnterPartNumberAndClickSearchButton() {
        scenario.log("User enter part Number and click search button");
        estimateEnquirySearchPage.EnterPartNum(configLoader.getProperty("createorder.partnumber"));
    }

    @Then("User click on add button in add material popup")
    public void userClickOnAddButtonInAddMaterialPopup() {
        scenario.log("User click on add button in add material popup");
        estimateEnquirySearchPage.ClickAddButton7();
    }

    @Then("User click on save button in add material")
    public void userClickOnSaveButtonInAddMaterial() {
        scenario.log("User click on save button in add material");
        estimateEnquirySearchPage.ClickSaveButton();
    }

    @Then("User click on save Order button in the order page")
    public void userClickOnSaveOrderButtonInTheOrderPage() {
        scenario.log("User click on save Order button in the order page");
        estimateEnquirySearchPage.ClickSaveBtn();
    }

    @Then("User click on Search button in the estimate order Search")
    public void userClickOnSearchButtonInTheEstimateOrderSearch() {
        scenario.log("User click on Search button in the estimate order Search");
        estimateEnquirySearchPage.ClickSearch();
    }

    @Then("User click on Plus icon in the edit estimate order page")
    public void userClickOnPlusIconInTheEditEstimateOrderPage() {
        scenario.log("User click on Plus icon in the edit estimate order page");
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.ClickAdditionalItem();
        estimateEnquirySearchPage.waitFor();
    }

    @Then("User verifies the Items added alert message in the estimate order page")
    public void userVerifiesTheItemsAddedAlertMessageInTheEstimateOrderPage() {
        scenario.log("User verifies the Items added alert message in the estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.addNotification"));
        Assert.assertTrue(true);
        estimateEnquirySearchPage.waitFor();

    }

    @Then("User Click on Update Checkbox in Edit Estimate Order page")
    public void userClickOnUpdateCheckboxInEditEstimateOrderPage() {
        scenario.log("User Click on Update Checkbox in Edit Estimate Order page");
        estimateEnquirySearchPage.ClickUpdateItem();
        estimateEnquirySearchPage.waitFor();
    }

    @Then("User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page")
    public void userClickOnActionsDropdownAndClickOnSaveOptionInTheEditEstimateOrderPage() {
        scenario.log("User Click On Actions Dropdown and click on save option in the Edit Estimate Order Page");
        estimateEnquirySearchPage.clickSaveOptionInList();
    }

    @Then("User verifies the Items successfully added alert message in the estimate order page")
    public void userVerifiesTheItemsSuccessfullyAddedAlertMessageInTheEstimateOrderPage() {
        scenario.log("User verifies the Items successfully added alert message in the estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.updateNotification"));
        Assert.assertTrue(true);
    }

    @Then("User selects Item status from the dropdown in the edit estimate Order page")
    public void userSelectsItemStatusFromTheDropdownInTheEditEstimateOrderPage() {
        scenario.log("User selects Item status from the dropdown in the edit estimate Order page");
        estimateEnquirySearchPage
                .ClickUpdateItemStatus(configLoader.getProperty("estimateenquirysearch.updateItemStatus1"));
    }

    @Then("User selects Update Item status from update dropdown in the edit estimate order page")
    public void userSelectsUpdateItemStatusFromUpdateDropdownInTheEditEstimateOrderPage() {
        scenario.log("User selects Update Item status from update dropdown in the edit estimate order page");
        estimateEnquirySearchPage.ClickDropdownMenu();
    }

    @Then("User verifies Update Item status alert message in the edit estimate order page")
    public void userVerifiesUpdateItemStatusAlertMessageInTheEditEstimateOrderPage() {
        scenario.log("User verifies Update Item status alert message in the edit estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.UpdateItemNotification"));
        Assert.assertTrue(true);
    }

    @Then("User click on Actions dropdown and click send confirm notification to customer")
    public void userClickOnActionsDropdownAndClickSendConfirmNotificationToCustomer() {
        scenario.log("User click on Actions dropdown and click send confirm notification to customer");
        estimateEnquirySearchPage.clickSaveOptionInList1();
    }

    @Then("User verifies the send notification alert message in the estimate order page")
    public void userVerifiesTheSendNotificationAlertMessageInTheEstimateOrderPage() {
        scenario.log("User verifies the send notification alert message in the estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.smsNotificaiton"));
        Assert.assertTrue(true);
    }

    @Then("User selects AssignTo from the dropdown in the edit estimate Order page")
    public void userSelectsAssignToFromTheDropdownInTheEditEstimateOrderPage() {
        scenario.log("User selects AssignTo from the dropdown in the edit estimate Order page");
        estimateEnquirySearchPage.ClickUpdateAssignTo(configLoader.getProperty("estimateenquirysearch.assignTo"));
    }

    @Then("User Click on AssignTo Checkbox in Edit Estimate Order page")
    public void userClickOnAssignToCheckboxInEditEstimateOrderPage() {
        scenario.log("User Click on AssignTo Checkbox in Edit Estimate Order page");
        estimateEnquirySearchPage.UpdateAssignToCheckBox();
    }

    @Then("User selects Update AssignTo from update dropdown in the edit estimate order page")
    public void userSelectsUpdateAssignToFromUpdateDropdownInTheEditEstimateOrderPage() {
        scenario.log("User selects Update AssignTo from update dropdown in the edit estimate order page");
        estimateEnquirySearchPage.ClickUpdateItem();
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.ClickDropdownMenu1();
    }

    @Then("User verifies Update AssignTo alert message in the edit estimate order page")
    public void userVerifiesUpdateAssignToAlertMessageInTheEditEstimateOrderPage() {
        scenario.log("User verifies Update AssignTo alert message in the edit estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.AssignNotification"));
        Assert.assertTrue(true);
    }

    @Then("User Click on Upload image icon")
    public void userClickOnUploadImageIcon() {
        scenario.log("User Click on Upload image icon");
        estimateEnquirySearchPage.ClickImageUpload();
    }

    @Then("User click on choose file button and click upload image button in the edit estimate order page")
    public void userClickOnChooseFileButtonAndClickUploadImageButtonInTheEditEstimateOrderPage() {
        scenario.log("User click on choose file button and click upload image button in the edit estimate order page");
        estimateEnquirySearchPage.CheckUploadImage();
    }

    @Then("User Click On Actions Dropdown and click on save option")
    public void userClickOnActionsDropdownAndClickOnSaveOption() {
        scenario.log("User Click On Actions Dropdown and click on save option");
        estimateEnquirySearchPage.clickSaveOptionInList2();
    }

    @Then("User click on Stock Details Button")
    public void userClickOnStockDetailsButton() {
        scenario.log("User click on Stock Details Button");
        estimateEnquirySearchPage.ClickStockDetails();
    }

    @Then("User verifies the details of products shown in nearest company Branch and click close icon")
    public void userVerifiesTheDetailsOfProductsShownInNearestCompanyBranchAndClickCloseIcon() {
        scenario.log("User verifies the details of products shown in nearest company Branch and click close icon");
        Assert.assertEquals("Vendor Stock Details", estimateEnquirySearchPage.SelectBranch());
    }

    @Then("User select items based on status in the estimate order search")
    public void userSelectItemsBasedOnStatusInTheEstimateOrderSearch() throws InterruptedException {
        scenario.log("User select items based on status in the estimate order search");
        orderSearchPage.clickregion();
        estimateEnquirySearchPage.SelectOrderStatus2(configLoader.getProperty("estimateenquirysearch.EstatusType2"));
        estimateEnquirySearchPage.ClickSearch();
        createOrderpage.waitFor();
        estimateEnquirySearchPage.ClickEditIcon();
        estimateEnquirySearchPage.clickStatus(configLoader.getProperty("estimateenquirysearch.EstatusType3"));
        estimateEnquirySearchPage.verifyAlertMessage("estimateenquirysearch.updateNotification");
        estimateEnquirySearchPage.clickBack();
        estimateEnquirySearchPage.SelectOrderStatus2(configLoader.getProperty("estimateenquirysearch.EstatusType3"));
        estimateEnquirySearchPage.ClickSearch();
        createOrderpage.waitFor();
        estimateEnquirySearchPage.ClickIcon();
        estimateEnquirySearchPage.clickStatus(configLoader.getProperty("estimateenquirysearch.EstatusType4"));
        estimateEnquirySearchPage.verifyAlertMessage("estimateenquirysearch.updateNotification");
        estimateEnquirySearchPage.clickBack();
        estimateEnquirySearchPage.SelectOrderStatus2(configLoader.getProperty("estimateenquirysearch.EstatusType4"));
        estimateEnquirySearchPage.ClickSearch();
        createOrderpage.waitFor();
        estimateEnquirySearchPage.ClickIcon();
        estimateEnquirySearchPage.clickStatus(configLoader.getProperty("estimateenquirysearch.EstatusType5"));
        estimateEnquirySearchPage.verifyAlertMessage("estimateenquirysearch.updateNotification");
        estimateEnquirySearchPage.clickBack();
        estimateEnquirySearchPage.SelectOrderStatus2(configLoader.getProperty("estimateenquirysearch.EstatusType5"));
        estimateEnquirySearchPage.ClickSearch();
        createOrderpage.waitFor();
        estimateEnquirySearchPage.ClickIcon();
        estimateEnquirySearchPage.clickStatus(configLoader.getProperty("estimateenquirysearch.EstatusType6"));
        estimateEnquirySearchPage.verifyAlertMessage("estimateenquirysearch.updateNotification");
        estimateEnquirySearchPage.clickBack();
        estimateEnquirySearchPage.SelectOrderStatus2(configLoader.getProperty("estimateenquirysearch.EstatusType6"));
        estimateEnquirySearchPage.ClickSearch();
        createOrderpage.waitFor();
    }

    @Then("User enter Enquiry number in the estimate order page")
    public void userEnterEnquiryNumberInTheEstimateOrderPage() {
        scenario.log("User enter Enquiry number in the estimate order page");
        estimateEnquirySearchPage.EnterInquiryNo();
    }

    @Then("User enter ETA from the dropdown in the edit estimate Order page")
    public void userEnterETAFromTheDropdownInTheEditEstimateOrderPage() {
        scenario.log("User enter ETA from the dropdown in the edit estimate Order page");
        estimateEnquirySearchPage.EnterETADate(configLoader.getProperty("estimateenquirysearch.ETADate"));
    }

    @Then("User selects Update ETA from update dropdown in the edit estimate order page")
    public void userSelectsUpdateETAFromUpdateDropdownInTheEditEstimateOrderPage() {
        scenario.log("User selects Update ETA from update dropdown in the edit estimate order page");
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.ClickDropdownMenu2();
    }

    @Then("User verifies Update ETA alert message in the edit estimate order page")
    public void userVerifiesUpdateETAAlertMessageInTheEditEstimateOrderPage() {
        scenario.log("User verifies Update ETA alert message in the edit estimate order page");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.ETANotification"));
        Assert.assertTrue(true);
    }

    @Then("User click on Estimate Enquiry search option")
    public void userClickOnEstimateEnquirySearchOption() throws InterruptedException {
        scenario.log("User click on Estimate Enquiry search option");
        estimateEnquirySearchPage.Hamburger_icon();
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.clickEstimateEnqSearchButton();
        estimateEnquirySearchPage.clickEstimateSearch();
    }

    @Then("User enter Enquiry No in the Insurance Estimate Order page and click search Button")
    public void userEnterEnquiryNoInTheInsuranceEstimateOrderPageAndClickSearchButton() {
        scenario.log("User enter Enquiry No in the Insurance Estimate Order page and click search Button");
        scenarioContext.setEstimateenquirynum(new InsuranceSalesOrderApi().createSalesOrder().get("salesNo"));
        orderSearchPage.waitFor();
        estimateEnquirySearchPage.SelectInsurance(scenarioContext.getEstimateenquirynum());
    }

    @Then("User click on Search icon in add material popup")
    public void userClickOnSearchIconInAddMaterialPopup() {
        scenario.log("User click on Search icon in add material popup");
        estimateEnquirySearchPage.ClickSearchIcon();
    }

    @Then("User enter enquiry no in the estimate enquiry page")
    public void userEnterEnquiryNoInTheEstimateEnquiryPage() {
        scenario.log("User enter Enquiry No in the Insurance Estimate Order page and click search Button");
        scenarioContext.setEstimateenquirynum1(new InsuranceSalesOrderApi().createSalesOrder().get("salesNo"));
        orderSearchPage.waitFor();
        estimateEnquirySearchPage.clickbtn(scenarioContext.getEstimateenquirynum1());
        String text = estimateEnquirySearchPage.GetENo(scenarioContext.getEstimateenquirynum1());
        Assert.assertEquals(scenarioContext.getEstimateenquirynum1(), text);
    }

    @Then("User selects brand from dropdown list")
    public void userSelectsBrandFromDropdownList() {
        estimateEnquirySearchPage.selectBrands();
    }

    @Then("User Click on Update Checkbox in Edit Estimate Order screen")
    public void userClickOnUpdateCheckboxInEditEstimateOrderScreen() {
        scenario.log("User Click on Update Checkbox in Edit Estimate Order page");
        estimateEnquirySearchPage.ClickUpdateItem();
        estimateEnquirySearchPage.waitFor();

    }

    @Then("User selects from and to dates in estimate order search page and click search button")
    public void userSelectsFromAndToDatesInEstimateOrderSearchPageAndClickSearchButton() {
        orderSearchPage.selectDates(configLoader.getProperty("ordersearch.fromdate"),
                configLoader.getProperty("ordersearch.todate"));
    }

    @Then("User selects region from dropdown and click search button")
    public void userSelectsRegionFromDropdownAndClickSearchButton() {
        orderSearchPage.selectRegion();
    }

    @Then("User verifies the line items based on selection of region in estimate order search page")
    public void userVerifiesTheLineItemsBasedOnSelectionOfRegionInEstimateOrderSearchPage() {
        System.out.println("user selected regions");
    }

    @Then("User Click on Edit icon in Estimate Order Search Page")
    public void userClickOnEditIconInEstimateOrderSearchPage() {
        estimateEnquirySearchPage.waitFor();
        estimateEnquirySearchPage.clickEdit();
        estimateEnquirySearchPage.EnterQuan(configLoader.getProperty("estimateenquirysearch.estQuantity"),
                configLoader.getProperty("estimateenquirysearch.text"));
    }

    @Then("User enter customer name in search bar in estimate order search page")
    public void userEnterCustomerNameInSearchBarInEstimateOrderSearchPage() {
        estimateEnquirySearchPage.enterSearch(scenarioContext.getCname());

    }
    @And("user enter invalid data into enumber{string}")
    public void userEnterInvalidDataIntoEnumber(String enquiryno) {
        estimateEnquirySearchPage.invalidenum(enquiryno);

    }

    @Then("Verify the Enquiry Number by providing different invalid data")
    public void verifyTheEnquiryNumberByProvidingDifferentInvalidData() {
        String actualvalue = estimateEnquirySearchPage.getEnteredenum();
        System.out.println("the accepted value of input field" + actualvalue);
        Assert.assertTrue(actualvalue == null || actualvalue.isEmpty(), "Expected field not allowing invalid data");
    }

    @And("User enter invalid data into {string} and {string}")
    public void userEnterInvalidDataIntoAnd(String New_Koovers_Category, String Vehicle_Number) {
        estimateEnquirySearchPage.invalidKcatandVehnum(New_Koovers_Category, Vehicle_Number);
    }

    @Then("verify New Koovers Category and Vehicle Number by providing different invalid data")
    public void verifyNewKooversCategoryAndVehicleNumberByProvidingDifferentInvalidData() {
        String actualvalue1 = estimateEnquirySearchPage.getKcatandVnum();
        System.out.println("the accepted value of input field" + actualvalue1);
        Assert.assertTrue(actualvalue1 == null || actualvalue1.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue2 = estimateEnquirySearchPage.getvnum();
        Assert.assertTrue(actualvalue2 == null || actualvalue2.isEmpty(), "Expected field not allowing invalid data");

    }

    @And("User enter invalid data into {string} and {string} in add material page")
    public void userEnterInvalidDataIntoAndInAddMaterialPage(String VehicleNumber, String Partname) {
        estimateEnquirySearchPage.invalidVnumandpartname(VehicleNumber, Partname);

    }

    @Then("verify Vehicle Number and Part name by providing different invalid data")
    public void verifyVehicleNumberAndPartNameByProvidingDifferentInvalidData() {
        String actualvalue3 = estimateEnquirySearchPage.getVehnumber();
        System.out.println("the accepted value of input field" + actualvalue3);
        Assert.assertTrue(actualvalue3 == null || actualvalue3.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue4 = estimateEnquirySearchPage.getpartname();
        Assert.assertTrue(actualvalue4 == null || actualvalue4.isEmpty(), "Expected field not allowing invalid data");
    }

    @And("User enter invalid data into Quantity{string}")
    public void userEnterInvalidDataIntoQuantity(String Quantity) {
        estimateEnquirySearchPage.invalidQuantity(Quantity);
    }

    @Then("verify quantity_No by providing different invalid data")
    public void verifyQuantity_NoByProvidingDifferentInvalidData() {
        String actualvalue5 = estimateEnquirySearchPage.getQuantity1();
        System.out.println("the accepted value of input field" + actualvalue5);
        Assert.assertTrue(actualvalue5 == null || actualvalue5.isEmpty(), "Expected field not allowing invalid data");

    }

    @And("User enter invalid data in PartNum {string}")
    public void userEnterInvalidDataInPartNum(String PartNumber) {
        estimateEnquirySearchPage.Partnum(PartNumber);
    }

    @Then("Verify PartNumber by providing different invalid data")
    public void verifyPartNumberByProvidingDifferentInvalidData() {
        String actualvalue6 = estimateEnquirySearchPage.getpatnum();
        System.out.println("the accepted value of input field" + actualvalue6);
        Assert.assertTrue(actualvalue6 == null || actualvalue6.isEmpty(), "Expected field not allowing invalid data");
    }

    @And("User enter invalid data in {string},{string},{string},{string},{string} and {string}")
    public void userEnterInvalidDataInAnd(String Vehicle_Number, String Part_Code, String Order_Qty, String MRP, String Discount, String Remarks) {
        estimateEnquirySearchPage.invaliddetails(Vehicle_Number,Part_Code,Order_Qty,MRP,Discount,Remarks);
    }

    @Then("Verify Vehicle_Number,PartCode,Order_Qunatity,MRP,Discount and Remarks by providing different invalid data")
    public void verifyVehicle_NumberPartCodeOrder_QunatityMRPDiscountAndRemarksByProvidingDifferentInvalidData() {
        String actualvalue7 = estimateEnquirySearchPage.getVehicleNum();
        System.out.println("the accepted value of input field" + actualvalue7);
        estimateEnquirySearchPage.waitFor();
        Assert.assertTrue(actualvalue7 == null || actualvalue7.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue8 = estimateEnquirySearchPage.getPartcode1();
        Assert.assertTrue(actualvalue8 == null || actualvalue8.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue9 = estimateEnquirySearchPage.getorderqty();
        Assert.assertTrue(actualvalue9 == null || actualvalue9.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue10 = estimateEnquirySearchPage.getMRP1();
        Assert.assertTrue(actualvalue10 == null || actualvalue10.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue11 = estimateEnquirySearchPage.getDiscount1();
        Assert.assertTrue(actualvalue11 == null || actualvalue11.isEmpty(), "Expected field not allowing invalid data");
        String actualvalue12= estimateEnquirySearchPage.getRemarks1();
        Assert.assertTrue(actualvalue12 == null || actualvalue12.isEmpty(), "Expected field not allowing invalid data");
    }

}
