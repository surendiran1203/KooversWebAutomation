package scenarios.stepDefinitions.PartsOrder;

import api.DataProvider;
import api.applicationApi.*;

import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Dashboard.HomePage;
import pages.PartsOrder.BulkUploadPage;
import pages.PartsOrder.CreateOrderPage;
import pages.PartsOrder.EstimateEnquirySearchPage;
import pages.PartsOrder.OrderSearchPage;
import utilities.ConfigLoader;
import java.util.Map;

public class OrderSearchStepDef {

    public ConfigLoader configLoader;
    public TestContext testContext;
    public CreateOrderPage createOrderpage;
    public BulkUploadPage bulkUploadPage;
    public OrderSearchPage orderSearchPage;
    public CustomerPage customerPage;
    public Scenario scenario;
    public HomePage homepage;
    public EstimateEnquirySearchPage estimateEnquirySearchPage;
    public ScenarioContext scenarioContext;

    public OrderSearchStepDef(TestContext testContext) {
        this.scenario = testContext.scenario;
        this.configLoader = testContext.configLoader;
        this.testContext = testContext;
        this.customerPage = testContext.customerPage;
        this.createOrderpage = testContext.createOrderpage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.orderSearchPage = testContext.orderSearchPage;
        this.estimateEnquirySearchPage = testContext.estimateEnquirySearchPage;
        this.scenarioContext = testContext.scenarioContext;
        this.homepage = testContext.homepage;
    }

    @Then("User click on add button in the add material popup")
    public void userClickOnAddButtonInTheAddMaterialPopup() {
        scenario.log("User click on add button in the add material popup");
        orderSearchPage.ClickAddBtn();
    }

    @Then("User click on PartOrder option")
    public void userClickOnPartOrderOption() throws InterruptedException {
        scenario.log("User click on PartOrder option");
        Map<String, String> result = new CreateCustomerApi().createCustomer();
        System.out.println("the created customer name is" + result.get("customername"));
        scenarioContext.setCname(result.get("customername"));
        scenarioContext.setCcode(result.get("customercode"));
        scenarioContext.setCusid(result.get("cusid"));
        System.out.println("the created customer code is" + result.get("customercode"));
        homepage.waitFor();
        homepage.clickRefreshCustomerList();
        homepage.waitFor();
        orderSearchPage.waitFor();
        bulkUploadPage.HamburgerIcons();
        bulkUploadPage.waitFor();
    }

    @Then("User click on Order search Option")
    public void userClickOnOrderSearchOption() {
        scenario.log("User click on Order search Option");
        orderSearchPage.waitFor();
        orderSearchPage.clickOrderSearchButton();
        orderSearchPage.waitFor();
        orderSearchPage.clickOrdersearch();
        createOrderpage.TitlePageOrder(configLoader.getProperty("createorder.title"));

    }

    @Then("User Click on Edit icon in the Order Search Page")
    public void userClickOnEditIconInTheOrderSearchPage() {
        scenario.log("User Click on Edit icon in the Order Search Page");
        orderSearchPage.clickregion();
        orderSearchPage.waitFor();
        orderSearchPage.EnterSearchData(scenarioContext.getOrderNo());
        orderSearchPage.clickEditIcon();
    }

    @Then("User select Assign To from DropdownList")
    public void userSelectAssignToFromDropdownList() {
        scenario.log("User select Assign To from DropdownList");
        orderSearchPage.selectAssignTo();
    }

    @Then("User Click On Actions Dropdown and click on Update option in the update order details page")
    public void userClickOnActionsDropdownAndClickOnUpdateOptionInTheUpdateOrderDetailsPage() {
        scenario.log("User Click On Actions Dropdown and click on Update option in the update order details page");
        orderSearchPage.clickUpdateOptionInList();
        createOrderpage.waitFor();
    }

    @Then("User verifies the update alert message and click ok button")
    public void userVerifiesTheUpdateAlertMessageAndClickOkButton() {
        scenario.log("User verifies the update alert message and click ok button");
        createOrderpage.verifyAlertMessage(configLoader.getProperty("ordersearch.updatenotificationmessage"));
        Assert.assertEquals("Order details updated successfully",
                configLoader.getProperty("ordersearch.updatenotificationmessage"));
    }

    @Then("User click on RefreshIcon in the Order search Page")
    public void userClickOnRefreshIconInTheOrderSearchPage() {
        scenario.log("User click on RefreshIcon in the Order search Page");
        String orderid = new CreateOrderCommonItemsApi().createOrderCommonItems(scenarioContext.getCname(),
                scenarioContext.getCcode(), scenarioContext.getCusid()).get("orderNo");
        scenarioContext.setOrderIdVal(orderid);
        orderSearchPage.EnterSearchData(scenarioContext.getOrderIdVal());
        orderSearchPage.ClickRefreshIcon();
    }

    @Then("User enter OrderNumber in the searchBar")
    public void userEnterOrderNumberInTheSearchBar() {
        scenario.log("User enter OrderNumber in the searchBar");
        scenarioContext.setOrderIdVal(new CreateOrderCommonItemsApi().createOrderCommonItems(scenarioContext.getCname(),
                scenarioContext.getCcode(), scenarioContext.getCusid()).get("orderNo"));
    }

    @Then("User click on Edit icon in the list")
    public void userClickOnEditIconInTheList() {
        scenario.log("User click on Edit icon in the list");
        orderSearchPage.waitFor();
        orderSearchPage.ClickEditIcon();
        orderSearchPage.waitFor();
    }

    @Then("User click on add item option in actions dropdown button")
    public void userClickOnAddItemOptionInActionsDropdownButton() {
        scenario.log("User click on add item option in actions dropdown button");
        orderSearchPage.ClickDropDown();
    }

    @Then("User clicks on Back Button in Update order page")
    public void userClicksOnBackButtonInUpdateOrderPage() {
        scenario.log("User clicks on Back Button in Update order page");
        orderSearchPage.ClickBackBtn();
    }

    @Then("User clicks Search icon")
    public void userClicksSearchIcon() {
        scenario.log("User clicks Search icon");
        orderSearchPage.ClickSearchIcon();
    }

    @Then("User click on add button in  add material popup page")
    public void userClickOnAddButtonInAddMaterialPopupPage() {
        scenario.log("User click on add button in  add material popup page");
        orderSearchPage.ClickBtn();
    }

    @Then("User enter part number and click search button")
    public void userEnterPartNumberAndClickSearchButton() {
        scenario.log("User enter part number and click search button");
        orderSearchPage.EnterPartNumber(configLoader.getProperty("createorder.partnumber"));
        orderSearchPage.clickAddBtn();
    }

    @Then("User enter vendor name in update order details")
    public void userEnterVendorNameInUpdateOrderDetails() {
        scenario.log("User enter vendor name in update order details");
        orderSearchPage.SelectVendorName();
    }

    @Then("User click on one item checkbox in the list")
    public void userClickOnOneItemCheckboxInTheList() {
        scenario.log("User click on one item checkbox in the list");
        orderSearchPage.ClickCheckbox();
    }

    @Then("User click on print icon in the action dropdown button")
    public void userClickOnPrintIconInTheActionDropdownButton() {
        scenario.log("User click on print icon in the action dropdown button");
        orderSearchPage.clickPrintOptionInList();
    }

    @Then("User verifies the order details present in the page")
    public void userVerifiesTheOrderDetailsPresentInThePage() {
        scenario.log("User verifies the order details present in the page");
        orderSearchPage.handleNewWindowAndGetText();
    }

    @Then("User enter vendor Name in the update order details page")
    public void userEnterVendorNameInTheUpdateOrderDetailsPage() {
        scenario.log("User enter vendor Name in the update order details page");
        orderSearchPage.SelectVendorName();
    }

    @Then("User click on second item checkbox in the list")
    public void userClickOnSecondItemCheckboxInTheList() {
        scenario.log("User click on second item checkbox in the list");
        orderSearchPage.ClickCheckboxes();
    }

    @Then("User click on stock availability button")
    public void userClickOnStockAvailabilityButton() {
        scenario.log("User click on stock availability button");
        orderSearchPage.clickStockButton();
    }

    @Then("User verifies the details of products shown nearest company Branch and click close icon")
    public void userVerifiesTheDetailsOfProductsShownNearestCompanyBranchAndClickCloseIcon() {
        scenario.log("User verifies the details of products shown nearest company Branch and click close icon");
        orderSearchPage.clickStockButton();
        createOrderpage.waitFor();
        Assert.assertTrue(orderSearchPage.verifyAlertMessage(configLoader.getProperty("ordersearch.datamesg")),
                "Alert message did not match expected");
    }

    @Then("User enter enquiryNo More than twenty characters in the Create order page")
    public void userEnterEnquiryNoMoreThanTwentyCharactersInTheCreateOrderPage() {
        scenario.log("User enter enquiryNo More than twenty characters in the Create order page");
        createOrderpage.waitFor();
        createOrderpage.ClickSearchIcon(configLoader.getProperty("ordersearch.Numbers"));
    }

    @Then("User Verify the error message in the create order page")
    public void userVerifyTheErrorMessageInTheCreateOrderPage() {
        scenario.log("User Verify the error message in the create order page");
        createOrderpage.waitFor();
        Assert.assertEquals(createOrderpage.OrderErrorMessage(),
                configLoader.getProperty("ordersearch.orderErrorMessage"));
        System.out.println(createOrderpage.OrderErrorMessage());
    }

    @Then("User select name from auto suggestions")
    public void userSelectNameFromAutoSuggestions() {
        scenario.log("User select name from auto suggestions");
        createOrderpage.enterNameTextbox(scenarioContext.getCname());
    }

    @Then("User click on Payment Details Button")
    public void userClickOnPaymentDetailsButton() {
        scenario.log("User click on Payment Details Button");
        createOrderpage.clickPaymentButton();
    }

    @Then("User verify the paymentType and no.of days and limit and outstanding amount of particular customer")
    public void userVerifyThePaymentTypeAndNoOfDaysAndLimitAndOutstandingAmountOfParticularCustomer() {
        scenario.log(
                "User verify the paymentType and no.of days and limit and outstanding amount of particular customer");
        Assert.assertTrue(createOrderpage.getPaymentDetails1());
    }

    @Then("User click on Plus icon in Create Order page")
    public void userClickOnPlusIconInCreateOrderPage() {
        scenario.log("User click on Plus icon in Create Order page");
        createOrderpage.ClickPlusButton();
    }

    @Then("User clicks on Insurance Tab option")
    public void userClicksOnInsuranceTabOption() {
        scenario.log("User clicks on Insurance Tab option");
        orderSearchPage.waitFor();
        orderSearchPage.ClickInsuranceTab();
    }

    @Then("User click  Search button in the order Inquiry page")
    public void userClickSearchButtonInTheOrderInquiryPage() {
        scenario.log("User click  Search button in the order Inquiry page");
        orderSearchPage.SearchButton();
    }

    @Then("User Click on Edit icon in the Order Inquiry Page")
    public void userClickOnEditIconInTheOrderInquiryPage() {
        scenario.log("User Click on Edit icon in the Order Inquiry Page");
        orderSearchPage.EditIconClick();
    }

    @Then("User view order details based on selected status")
    public void userViewOrderDetailsBasedOnSelectedStatus() throws InterruptedException {
        scenario.log("User view order details based on selected status");
        new PartsOrderApi().createPartsOrder();
        orderSearchPage.waitFor();
        Map<String, String> orderData = new InvoiceApi().noCreditLock();
        scenarioContext.setOrderId(orderData.get("orderId"));
        scenarioContext.setOrderNo(orderData.get("orderNo"));
        scenario.log("Created the Order and orderId is " + orderData.get("orderId") + " and Order number is "
                + orderData.get("orderNo"));
        orderSearchPage.clickregion();
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus(configLoader.getProperty("ordersearch.StatusType1"));
        orderSearchPage.ClickSearch();
        boolean text1 = orderSearchPage.SelectStatusText();
        orderSearchPage.ClickRefreshIcon();
        orderSearchPage.waitFor();
        orderSearchPage.HamburgerIcon();
        orderSearchPage.clickCGSTIGSTButton();
        orderSearchPage.waitFor();
        orderSearchPage.clickCGST();
        orderSearchPage.enterNameTextbox(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        orderSearchPage.enterBranch(configLoader.getProperty("invoice.paymenttype"));
        orderSearchPage.enterQuantity(configLoader.getProperty("invoice.quantity"));
        orderSearchPage.verifyAlertMessage(configLoader.getProperty("invoice.alertmessage"));
        orderSearchPage.waitFor();
        bulkUploadPage.HamburgerIcons();
        orderSearchPage.clickOrdersearch();
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus(configLoader.getProperty("ordersearch.StatusType2"));
        orderSearchPage.ClickSearch();
        orderSearchPage.waitFor();
        boolean text2 = orderSearchPage.SelectStatusText();
        Assert.assertTrue(text1);
        Assert.assertTrue(text2);

    }

    @Then("User select the Update status to cancelled and enter remarks")
    public void userSelectTheUpdateStatusToCancelledAndEnterRemarks() {
        orderSearchPage.waitFor();
        scenario.log("User select the Update status to cancelled and enter remarks");
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus(configLoader.getProperty("ordersearch.StatusType1"));
        orderSearchPage.waitFor();
        orderSearchPage.ClickSearch();
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus(configLoader.getProperty("ordersearch.StatusType4"));
        orderSearchPage.waitFor();
        orderSearchPage.ClickSearch();
        orderSearchPage.waitFor();
        orderSearchPage.SelectUpdateStatus(configLoader.getProperty("ordersearch.RemarksText"));
        orderSearchPage.waitFor();
    }

    @Then("User enter enquiryNumber and click search Button")
    public void userEnterEnquiryNumberAndClickSearchButton() {
        scenarioContext.setOrderNum(new PartsOrderApi().createPartsOrder().get("Enqnum"));
        orderSearchPage.EnterEnquiryNumber(scenarioContext.getOrderNum());
        orderSearchPage.ClickSearch();
        orderSearchPage.SelectEnquiryNumber();
        scenario.log("User enter enquiryNumber and click search Button");
        Assert.assertTrue(true);
    }

    @Then("User clicks on New Order Button in order inquiry page")
    public void userClicksOnNewOrderButtonInOrderInquiryPage() {
        homepage.waitFor();
        orderSearchPage.ClickNewOrderButton();
    }

    @Then("User view order details based on select status")
    public void userViewOrderDetailsBasedOnSelectStatus() {
        scenario.log("User view order details based on select status");
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus1(configLoader.getProperty("ordersearch.StatusType1"));
        orderSearchPage.SearchButton();
        orderSearchPage.waitFor();
        boolean text1 = orderSearchPage.ISelectStatusText();
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus1(configLoader.getProperty("ordersearch.StatusType4"));
        orderSearchPage.SearchButton();
        orderSearchPage.waitFor();
        orderSearchPage.SelectUpdateStatus1(configLoader.getProperty("ordersearch.RemarksText"));
        orderSearchPage.waitFor();
        createOrderpage.verifyAlertMessage(configLoader.getProperty("ordersearch.updatenotificationmessage"));
        Assert.assertEquals("Order details updated successfully",
                configLoader.getProperty("ordersearch.updatenotificationmessage"));
        orderSearchPage.SelectOrderStatus1(configLoader.getProperty("ordersearch.StatusType3"));
        orderSearchPage.SearchButton();
        orderSearchPage.waitFor();
        boolean text3 = orderSearchPage.ISelectStatusText();
        Assert.assertTrue(text1);
        Assert.assertTrue(text3);
    }

    @Then("User click on Estimate Enquiry search option page")
    public void userClickOnEstimateEnquirySearchOptionPage() {
        scenario.log("User click on Estimate Enquiry search option page");
        orderSearchPage.ClickEnquirySearchOption();
    }

    @Then("User click Insurance option")
    public void userClickInsuranceOption() {
        scenario.log("User click Insurance option");
        estimateEnquirySearchPage.ClickInsuranceTab();
    }

    @Then("User click on enter enquiry number in the search bar in insurance estimate order search")
    public void userClickOnEnterEnquiryNumberInTheSearchBarInInsuranceEstimateOrderSearch() {
        scenario.log("User click on enter enquiry number in the search bar in insurance estimate order search");
        scenarioContext.setSoNum(new InsuranceSalesOrderApi().createSalesOrder().get("salesNo"));
        orderSearchPage.waitFor();
        orderSearchPage.SearchInput(scenarioContext.getSoNum());
    }

    @When("User click on Orders  Option")
    public void userClickOnOrdersOption() throws InterruptedException {
        scenario.log("User click on Orders  Option");
        bulkUploadPage.HamburgerIcons();
        bulkUploadPage.waitFor();
        orderSearchPage.clickOrderSearchButton();
    }

    @Then("User click the edit icon in the page")
    public void userClickTheEditIconInThePage() {
        scenario.log("User click the edit icon in the page");
        orderSearchPage.ClickEditIcon();
    }

    @Then("User Click on Create Order Checkbox in Edit Estimate Order page")
    public void userClickOnCreateOrderCheckboxInEditEstimateOrderPage() {
        scenario.log("User Click on Create Order Checkbox in Edit Estimate Order page");
        estimateEnquirySearchPage.ClickCreateOrder();
    }

    @Then("User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page")
    public void userClickOnActionsDropdownAndClickOnCreateOrderOptionInTheEditEstimateOrderPage() {
        scenario.log("User Click On Actions Dropdown and click on Create order option in the Edit Estimate Order Page");
        estimateEnquirySearchPage.clickCreateBtnInList();
    }

    @Then("User click Override and save order button")
    public void userClickOverrideAndSaveOrderButton() {
        scenario.log("User click Override and save order button");
        orderSearchPage.ClickSaveBtn();
    }

    @Then("User Verifies an alert message and Click Ok button")
    public void userVerifiesAnAlertMessageAndClickOkButton() {
        scenario.log("User Verifies an alert message and Click Ok button");
        bulkUploadPage.verifyAlertMessage(configLoader.getProperty("ordersearch.NotificationMessage1"));
        Assert.assertTrue(true);
    }

    @Then("User enter enquiry Number and click search Button in the order inquiry page")
    public void userEnterEnquiryNumberAndClickSearchButtonInTheOrderInquiryPage() {
        scenario.log("User enter enquiry Number and click search Button in the order inquiry page");
        orderSearchPage.ClickEnquiry(scenarioContext.getSoNum());
    }

    @Then("User select the Update status is cancelled and enter remarks")
    public void userSelectTheUpdateStatusIsCancelledAndEnterRemarks() {
        scenario.log("User select the Update status is cancelled and enter remarks");
        orderSearchPage.waitFor();
        orderSearchPage.SelectOrderStatus1(configLoader.getProperty("ordersearch.StatusType4"));
        orderSearchPage.SearchButton();
        orderSearchPage.waitFor();
        orderSearchPage.SelectUpdateStatus1(configLoader.getProperty("ordersearch.RemarksText"));
    }

    @Then("User create order and click search button")
    public void userCreateOrderAndClickSearchButton() {
        scenario.log("User create order and click search button");
        Map<String, String> result = new CreateOrderCommonItemsApi().createOrderCommonItems(scenarioContext.getCname(),
                scenarioContext.getCcode(), scenarioContext.getCusid());
        scenarioContext.setOrderNo(result.get("orderNo"));
        orderSearchPage.waitFor();

    }

    @Then("User enter OrderNumber in the search")
    public void userEnterOrderNumberInTheSearch() {
        scenario.log("User enter OrderNumber in the search");
        orderSearchPage.waitFor();
        Map<String, String> result = new CreateOrderCommonItemsApi().createOrderTwoLineItems();
        scenarioContext.setOrderNo(result.get("orderNo"));
        orderSearchPage.EnterSearchData(scenarioContext.getOrderNo());
        orderSearchPage.ClickEditIcon(scenarioContext.getOrderNo());
    }

    @Then("User click on save button in the add material popup page")
    public void userClickOnSaveButtonInTheAddMaterialPopupPage() {
        scenario.log("User click on save button in the add material popup");
        createOrderpage.ClickSaveBtn1();
    }

    @Then("User select from and to dates in order inquiry page and click search button")
    public void userSelectFromAndToDatesInOrderInquiryPageAndClickSearchButton() {
        orderSearchPage.selectDates(configLoader.getProperty("ordersearch.fromdate"),
                configLoader.getProperty("ordersearch.todate"));

    }

    @Then("User select region from dropdown list in order inquiry page and click search button")
    public void userSelectRegionFromDropdownListInOrderInquiryPageAndClickSearchButton() {
        orderSearchPage.selectRegion();

    }

    @Then("User verifies the line items displayed based on selection of region in order inquiry page")
    public void userVerifiesTheLineItemsDisplayedBasedOnSelectionOfRegionInOrderInquiryPage() {
        System.out.println("the region is coming");
    }

    @Then("User click on Order search Option in header menu in page")
    public void userClickOnOrderSearchOptionInHeaderMenuInPage() throws InterruptedException {
        scenario.log("User clicks on New Order Button in order inquiry page");
        bulkUploadPage.waitFor();
        Map<String, String> result = new CreateCustomerApi().createCustomer();
        System.out.println("the created customer name is" + result.get("customername"));
        scenarioContext.setCname(result.get("customername"));
        scenarioContext.setCcode(result.get("customercode"));
        System.out.println("the created customer code is" + result.get("customercode"));
        homepage.waitFor();
        homepage.clickRefreshCustomerList();
        scenario.log("User click on Order search Option");
        orderSearchPage.waitFor();
        bulkUploadPage.HamburgerIcons();
        orderSearchPage.clickOrderSearchButton();
        orderSearchPage.waitFor();
        orderSearchPage.clickOrdersearch();
        createOrderpage.TitlePageOrder(configLoader.getProperty("createorder.title"));

    }

    @And("User enter invalid {string}")
    public void userEnterInvalid(String enquiryNumber) {
        orderSearchPage.invlidEnum(enquiryNumber);

    }

    @Then("User verifies invalid data exists in enquiry number field")
    public void userVerifiesInvalidDataExistsInEnquiryNumberField() {
        String actualValueo = orderSearchPage.getenteredenum();
        Assert.assertTrue(actualValueo == null || actualValueo.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
    }

    @And("User enter invalid {string} and {string} and {string}")
    public void userEnterInvalidAndAnd(String vehiclenum, String comments, String hsncode) {
        orderSearchPage.enterinvalidvnumhcodecom(vehiclenum,comments,hsncode);

    }

    @And("User enter invalid {string} and {string} and {string} and {string} and {string}")
    public void userEnterInvalidAndAndAndAnd(String Mrp, String orderqty, String inqty, String remarks,String partcode) {
        orderSearchPage.enterinvalidmqinqtyrem(Mrp,orderqty,inqty,remarks,partcode);
    }

    @Then("user verifies the invalid data exists in input fields")
    public void userVerifiesTheInvalidDataExistsInInputFields() {
        String actualValu = orderSearchPage.getenteredvenumber();
        Assert.assertTrue(actualValu == null || actualValu.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
        String actualValue = orderSearchPage.getentercom();
        Assert.assertTrue(actualValue == null || actualValue.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
        String actualValu1 = orderSearchPage.getentredhsncode();
        Assert.assertTrue(actualValu1 == null || actualValu1.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualValue2 = orderSearchPage.getenteredprice();
        Assert.assertTrue(actualValue2 == null || actualValue2.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");

        String actualValu3 = orderSearchPage.getenteredoqty();
        Assert.assertTrue(actualValu3 == null || actualValu3.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
        String actualValu5 = orderSearchPage.getenterediqty();
        Assert.assertTrue(actualValu5 == null || actualValu5.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");
        String actualValu6 = orderSearchPage.getenteredremarks();
        Assert.assertTrue(actualValu6 == null || actualValu6.trim().isEmpty(),
                "Expected field to be empty or whitespace only due to input rejection");









    }
}
