package scenarios.stepDefinitions.Customer;

import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;

import java.util.List;
import java.util.Map;

public class CustomerStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public CustomerPage customerPage;
    private final Scenario scenario;
    private final DbExecutor dbExecutor;
    public HomePage homepage;
    public ScenarioContext scenarioContext;

    public CustomerStepDef(TestContext testContext) {

        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.customerPage = testContext.customerPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.homepage = testContext.homepage;
        this.scenarioContext = testContext.scenarioContext;

    }

    @Then("User enter Address and state and pin code and phone number and vehicleSegment and status")
    public void userEnterAddressAndStateAndPinCodeAndPhoneNumberAndVehicleSegmentAndStatus() {
        scenario.log("User enter Address and state and pin code and phone number and vehicleSegment and status");
        customerPage.enterMandatoryAddressDetails(configLoader.getProperty("customer.address"),
                configLoader.getProperty("customer.state1"), configLoader.getProperty("customer.pincode"),
                configLoader.getProperty("customer.vehiclsegment"), configLoader.getProperty("customer.status1"));
        scenarioContext.setCustomerStatus(configLoader.getProperty("customer.status1"));
    }

    @Then("User click on Customer option")
    public void userClickOnCustomerOption() {
        customerPage.waitFor();
        customerPage.Hamburger_icon();
        customerPage.waitFor();
        customerPage.clickCustomerButton();
        customerPage.clickCustomer();
        scenario.log("user click on customer tab");
        customerPage.goTo(configLoader.getProperty("Customer_url"));
        scenario.log("User clicks on customer new option");
    }

    @Then("User click on Add customer Button")
    public void userClickOnAddCustomerButton() {
        customerPage.waitFor();
        customerPage.customerBtn();
        scenario.log("user clicks on add customer button");
    }

    @Then("User enters Name and Koovers Category and Contact Number and New koovers Category and City")
    public void userEntersNameAndKooversCategoryAndContactNumberAndNewKooversCategoryAndCity() {
        scenario.log("User enters Name and Koovers Category and Contact Number and New koovers Category and City");
        customerPage.enterMandatoryBasicDetails(configLoader.getProperty("customer.kooverscategory"),
                configLoader.getProperty("customer.newkooverscategory"), configLoader.getProperty("customer.city"));
    }

    @Then("User clicks on same as billing address checkbox")
    public void userClicksOnSameAsBillingAddressCheckbox() {
        scenario.log("User clicks on same as billing address checkbox");
        customerPage.clickCheckbox();
    }

    @And("User clicks on Contacts Tab")
    public void userClicksOnContactsTab() {
        customerPage.clickContactButton();
        customerPage.verifyContactButton();
        Assert.assertTrue(customerPage.verifyContactButton());
        scenario.log("User clicks on contact tab.");
    }

    @And("User clicks on Contacts plus icon")
    public void userClicksOnContactsPlusIcon() {
        customerPage.clickContactIcon();
        scenario.log("user clicks on contact plus icon");
    }

    @Then("User enters first_name and mobile number")
    public void userEntersFirst_nameAndMobileNumber() {
        scenario.log("User enters first_name and mobile number");
        scenarioContext.setConatctName(configLoader.getProperty("customer.firstname"));
        customerPage.enterContactMandatoryDetails(configLoader.getProperty("customer.firstname"),
                configLoader.getProperty("customer.mnumber"));
    }

    @And("User clicks on Ok button")
    public void userClicksOnOkButton() {
        customerPage.addButton();
        Assert.assertTrue(customerPage.verifyContactTableTitle());
        scenario.log("User click ok button.");
    }

    @Then("User click on save button in a page")
    public void userClickOnSaveButtonInAPage() {
        customerPage.clickSave();
        scenario.log("User click on save button.");
    }

    @Then("User verify the alert message of customer creation and click ok button")
    public void userVerifyTheAlertMessageOfCustomerCreationAndClickOkButton() {
        // mandatory fields
        boolean result1 = customerPage.verifyAlertMessage(configLoader.getProperty("customer.alertmessage"));
        scenario.log("User verifies the alert message " + result1);
        System.out.println(result1);
        Assert.assertTrue(result1);
        List<Map<String, String>> customerResultM = dbExecutor.getCustomerDetails(CustomerPage.randomCustomerNameM);
        Assert.assertEquals(customerResultM.get(0).get("NAME"), CustomerPage.randomCustomerNameM);
        Assert.assertNotNull(customerResultM.get(0).get("ID"));
        Assert.assertNotNull(customerResultM.get(0).get("CUSTOMER_CODE"));
        scenario.log("User lands in home dash board page");
        homepage.clickRefreshCustomerList();
        homepage.waitFor();
    }

    @Then("User enters Name and Customer Category and Koovers Category and Description and contact Number")
    public void userEntersNameAndCustomerCategoryAndKooversCategoryAndDescriptionAndContactNumber() {
        scenario.log("User enters Name and Customer Category and Koovers Category and Description and contact Number");
        customerPage.enterBasicDetails(configLoader.getProperty("customer.customercategory"),
                configLoader.getProperty("customer.kooverscategory"), configLoader.getProperty("customer.description"));
    }

    @Then("User enter new koovers category and Primary Service Offered and Secondary Service Offered")
    public void userEnterNewKooversCategoryAndPrimaryServiceOfferedAndSecondaryServiceOffered() {
        scenario.log("User enter new koovers category and Primary Service Offered and Secondary Service Offered");
        customerPage.enterServicesDetails(configLoader.getProperty("customer.newkooverscategory"),
                configLoader.getProperty("customer.primaryserviceoffered"),
                configLoader.getProperty("customer.secondaryservicesoffered"));
    }

    @Then("User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id")
    public void userEntersGSTINAndCityAndRegionAndRouteAndCashOutstandingLimitAndCashOutstandingDaysAndEmailId() {
        scenario.log(
                "User enters GSTIN and city and region and route and Cash Outstanding Limit and Cash Outstanding Days and email id");
        customerPage.enterAddressDetails(configLoader.getProperty("customer.city"),
                configLoader.getProperty("customer.region1"), configLoader.getProperty("customer.route"),
                configLoader.getProperty("customer.cashoutstandinglimit"),
                configLoader.getProperty("customer.cashoutstandingdays"));
    }

    @Then("User enter Credit Outstanding Limit and Credit Outstanding Days")
    public void userEnterCreditOutstandingLimitAndCreditOutstandingDays() {
        scenario.log("User enter Credit Outstanding Limit and Credit Outstanding Days");
        customerPage.enterCreditDetails(configLoader.getProperty("customer.creditoutstandinglimit"),
                configLoader.getProperty("customer.creditoutstandingdays"));
    }

    @Then("User enters Address and state and pin code and  vehicleSegment and status")
    public void userEntersAddressAndStateAndPinCodeAndVehicleSegmentAndStatus() {
        scenario.log("User enters Address and state and pin code and  vehicleSegment and status");
        customerPage.enterMandatoryAddressDetails1(configLoader.getProperty("customer.address"),
                configLoader.getProperty("customer.state1"), configLoader.getProperty("customer.pincode"),
                configLoader.getProperty("customer.vehiclsegment"), configLoader.getProperty("customer.status1"));
        scenarioContext.setCustomerStatus(configLoader.getProperty("customer.status1"));
    }

    @Then("User enters first name and last name and email and Telephone number and mobile number")
    public void userEntersFirstNameAndLastNameAndEmailAndTelephoneNumberAndMobileNumber() {
        scenario.log("User enters first name and last name and email and Telephone number and mobile number");
        customerPage.enterContactDetails(configLoader.getProperty("customer.firstname"),
                configLoader.getProperty("customer.lastname"), configLoader.getProperty("customer.tnumber"),
                configLoader.getProperty("customer.mnumber"));
    }

    @Then("User verify the alert message of customer creation of all fields and click ok button")
    public void userVerifyTheAlertMessageOfCustomerCreationOfAllFieldsAndClickOkButton() {
        scenario.log("User verify the alert message of customer creation of all fields and click ok button");
        // all fields
        boolean result = customerPage.verifySuccessAlertMessage1(configLoader.getProperty("customer.alertmessage"));
        scenario.log("User verifies the alert message " + result);
        System.out.println(result);
        Assert.assertTrue(result);
        List<Map<String, String>> customerResult = dbExecutor.getCustomerDetails(CustomerPage.randomCustomerNameA);
        System.out.print(customerResult.get(0).get("NAME"));
        Assert.assertEquals(customerResult.get(0).get("NAME"), CustomerPage.randomCustomerNameA);
        Assert.assertNotNull(customerResult.get(0).get("ID"));
        Assert.assertNotNull(customerResult.get(0).get("CUSTOMER_CODE"));
        Assert.assertEquals(customerResult.get(0).get("STATUS"), scenarioContext.getCustomerStatus());
        scenarioContext.setCustomerID(customerResult.get(0).get("ID"));
        scenarioContext.setCustomerCode(customerResult.get(0).get("CUSTOMER_CODE"));
        System.out.println();
        scenarioContext.setCustomerCity(customerResult.get(0).get("CITY"));
        scenario.log("User lands in home dash board page");
        homepage.waitFor();
    }

    @Then("User clicks on save button and able to view error message")
    public void userClicksOnSaveButtonAndAbleToViewErrorMessage() {
        scenario.log("User clicks on save button and able to view error message");
        customerPage.clickSave();
        scenario.log("User click on save button.");
        customerPage.waitFor();
        String textt = customerPage.getTextOnElement(By.id("msgtxt"));
        Assert.assertEquals(textt, configLoader.getProperty("customer.txterror"));
        System.out.println(customerPage.getTextOnElement(By.id("msgtxt")));
        scenario.log("user view error message of contact");
        customerPage.waitFor();
    }

    @Then("User clicks on save button and able to view error messages in the fields")
    public void userClicksOnSaveButtonAndAbleToViewErrorMessagesInTheFields() {
        scenario.log("User clicks on save button and able to view error messages in the fields");
        customerPage.clickSave();
        scenario.log("User click on save button.");
        System.out.println(customerPage.getTextOnElement(By.id("txtName-error")));
        String terror = customerPage.getTextOnElement(By.id("txtName-error"));
        Assert.assertEquals(terror, configLoader.getProperty("account.txterror"));
        scenario.log("user view error messages of each fields");
    }

    @Then("User enter customer name in the searchbar")
    public void userEnterCustomerNameInTheSearchbar() {
        customerPage.waitFor();
        scenario.log("user enter customer name in the search bar");
        customerPage.enteredCustomerName(scenarioContext.getCustomerCode());
        customerPage.waitFor();
    }

    @Then("User click on view icon and verify customer details")
    public void userClickOnViewIconAndVerifyCustomerDetails() {
        scenario.log("user click on view icon and view details");
        customerPage.clickViewIcon(scenarioContext.getCustomerCode());
        customerPage.waitFor();
        Assert.assertEquals(configLoader.getProperty("customer.clist"), customerPage.ClickContact());
    }

    @Then("User enter customer name in the searchbar in the inquiry screen")
    public void userEnterCustomerNameInTheSearchbarInTheInquiryScreen() {
        scenario.log("User enter customer name in the searchbar in the inquiry screen");
        customerPage.waitFor();
        customerPage.enterCustomerName();
    }

    @Then("User click on edit icon in the customer inquiry screen")
    public void userClickOnEditIconInTheCustomerInquiryScreen() {
        scenario.log("user click on edit icon");
        customerPage.waitFor();
        customerPage.clickIconEdit();
        customerPage.waitFor();
    }

    @Then("User click on GST File tab in the add customer page")
    public void userClickOnGSTFileTabInTheAddCustomerPage() {
        customerPage.ClickGstTab();
        scenario.log("User click on GST Tab");
    }

    @Then("User select Document Type from the dropdown list")
    public void userSelectDocumentTypeFromTheDropdownList() {
        scenario.log("User select Document Type from the dropdown list");
        customerPage.ClickDocTypeDropdown(configLoader.getProperty("customer.documentType"));
    }

    @And("User click on choose file button and click upload image button")
    public void userClickOnChooseFileButtonAndClickUploadImageButton() {
        scenario.log("User click on choose file button and click upload image button");
        customerPage.uploadImageFile();
    }

    @Then("User verify the update alert message and click ok button")
    public void userVerifyTheUpdateAlertMessageAndClickOkButton() {
        scenario.log("User verify the update alert message and click ok button");
        boolean result = customerPage
                .verifySuccessAlertMessage(configLoader.getProperty("customer.updatealertmessage"));
        scenario.log("User verifies the alert message " + result);
        System.out.println(result);
        Assert.assertTrue(result);
    }

    @And("User click on View icon in the add customer page for viewing uploaded GST")
    public void userClickOnViewIconInTheAddCustomerPageForViewingUploadedGST() {
        scenario.log("User click on View icon in the add customer page for viewing uploaded GST");
        customerPage.clickIcon();
        customerPage.switchToNewTabAndClose();
    }

    @Then("User verify the customer update alert message and click ok button")
    public void userVerifyTheCustomerUpdateAlertMessageAndClickOkButton() {
        scenario.log("User verify the customer update alert message and click ok button");
        boolean result = customerPage
                .verifySuccessAlertMessage(configLoader.getProperty("customer.cupdatealertmessage"));
        scenario.log("User verifies the alert message " + result);
        System.out.println(result);
        Assert.assertTrue(result);
    }

    @Then("User click on Refresh Customer list Button in customer")
    public void userClickOnRefreshCustomerListButtonInCustomer() {
        scenario.log("User click on Refresh Customer list Button in customer");
        customerPage.waitFor();
        customerPage.clickRefreshCustomerList();

    }

    @Then("User click on Refresh Customer list Button in customer page")
    public void userClickOnRefreshCustomerListButtonInCustomerPage() {
        scenario.log("User click on Refresh Customer list Button in customer page");
        customerPage.waitFor();
        homepage.clickRefreshCustomerList();
    }
}
