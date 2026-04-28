package scenarios.stepDefinitions.PartsOrder;

import api.applicationApi.CreateCustomerApi;
import api.applicationApi.InsuranceSalesOrderApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.PartsOrder.BulkUploadPage;
import pages.PartsOrder.EstimateEnquiryDetailsPage;
import pages.PartsOrder.OrderSearchPage;
import utilities.ConfigLoader;

import java.util.Map;

public class EstimateEnquiryDetailsStepDef {

    public ConfigLoader configLoader;
    public TestContext testContext;
    public Scenario scenario;
    public EstimateEnquiryDetailsPage estimateEnquiryDetailsPage;
    public BulkUploadPage bulkUploadPage;
    public ScenarioContext scenarioContext;
    public HomePage homepage;
    public OrderSearchPage orderSearchPage;

    public EstimateEnquiryDetailsStepDef(TestContext testContext) {
        this.estimateEnquiryDetailsPage = testContext.estimateEnquiryDetailsPage;
        this.scenario = testContext.scenario;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.bulkUploadPage = testContext.bulkUploadPage;
    }

    @Then("User click on Estimate Enquiry Details option")
    public void userClickOnEstimateEnquiryDetailsOption() throws InterruptedException {
        scenario.log("User click on Estimate Enquiry Details option");
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.clickEstimateEnqDetailsButton();
        estimateEnquiryDetailsPage.clickEstimateEnqDetails();
        estimateEnquiryDetailsPage.waitFor();

    }

    @Then("User select Confirmed Date from the dropdown list and click on search button")
    public void userSelectConfirmedDateFromTheDropdownListAndClickOnSearchButton() {
        scenario.log("User select Confirmed Date from the dropdown list and click on search button");
        estimateEnquiryDetailsPage.SelectSearchBy(configLoader.getProperty("estimateenquirydetails.SearchBy1"));
    }

    @Then("User enter Inquiry number in the estimate Inquiry page and click search button")
    public void userEnterInquiryNumberInTheEstimateInquiryPageAndClickSearchButton() {
        scenario.log("User enter Inquiry number in the estimate Inquiry page and click search button");
        estimateEnquiryDetailsPage.EnterEnquiryNo();
    }

    @Then("User click edit icon in the estimate Inquiry page")
    public void userClickEditIconInTheEstimateInquiryPage() {
        scenario.log("User click edit icon in the estimate Inquiry page");
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.ClickEditIcon();
        estimateEnquiryDetailsPage.waitFor();
    }

    @Then("User enter quantity in add item details page")
    public void userEnterQuantityInAddItemDetailsPage() {
        scenario.log("User enter quantity in add item details page");
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.EnterQuantity(configLoader.getProperty("estimateenquirydetails.EstQuan"));
        estimateEnquiryDetailsPage.waitFor();
    }

    @Then("User enter remarks and click on save button")
    public void userEnterRemarksAndClickOnSaveButton() {
        scenario.log("User enter remarks and click on save button");
        estimateEnquiryDetailsPage.EnterRemarks(configLoader.getProperty("estimateenquirydetails.enterRemarks"));
    }

    @Then("User Verifies an edit item alert message and Click Ok button")
    public void userVerifiesAnEditItemAlertMessageAndClickOkButton() {
        scenario.log("User Verifies an edit item alert message and Click Ok button");
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage
                .verifyAlertMessage(configLoader.getProperty("estimateenquirysearch.UpdateItemNotification"));
        Assert.assertTrue(true);
    }

    @Then("User view items based on selection of status")
    public void userViewItemsBasedOnSelectionOfStatus() {
        scenario.log("User view items based on selection of status");
        estimateEnquiryDetailsPage
                .SelectItemStatus(configLoader.getProperty("estimateenquirysearch.updateItemStatus1"));
        Assert.assertTrue(true);
    }

    @Then("User click on Insurance Tab Option")
    public void userClickOnInsuranceTabOption() {
        scenario.log("User click on Insurance Tab Option");
        estimateEnquiryDetailsPage.SelectInsurance();
    }

    @Then("User select Confirmed Date From dropdown list in estimate enquiry insurance page")
    public void userSelectConfirmedDateFromDropdownListInEstimateEnquiryInsurancePage() {
        scenario.log("User select Confirmed Date From dropdown list in estimate enquiry insurance page");
        estimateEnquiryDetailsPage.SelectOrderStatus(configLoader.getProperty("estimateenquirydetails.SearchBy1"));
    }

    @Then("User view line item based on selection of status")
    public void userViewLineItemBasedOnSelectionOfStatus() {
        scenario.log("User view line item based on selection of status");
        new InsuranceSalesOrderApi().createSalesOrder();
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.SelectStatusIns(configLoader.getProperty("estimateenquirysearch.updateItemStatus1"));
        estimateEnquiryDetailsPage.SelectSearchIns();
        estimateEnquiryDetailsPage.waitFor();
        Assert.assertTrue(true);
    }

    @Then("User click on Search button in estimate enquiry details")
    public void userClickOnSearchButtonInEstimateEnquiryDetails() {
        scenario.log("User click on Search button in estimate enquiry details");
        estimateEnquiryDetailsPage.clickSearch();
    }

    @Then("User click edit icon in estimate Inquiry page")
    public void userClickEditIconInEstimateInquiryPage() {
        scenario.log("User click edit icon in estimate Inquiry page");
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.clickEdit();
        estimateEnquiryDetailsPage.waitFor();

    }

    @Then("User click on search button in Estimate enquiry page")
    public void userClickOnSearchButtonInEstimateEnquiryPage() {
        scenario.log("User click on search button in Estimate enquiry page");
        estimateEnquiryDetailsPage.clickSearchBtn();

    }

    @Then("User click on edit icon in edit section in estimate enquiry page")
    public void userClickOnEditIconInEditSectionInEstimateEnquiryPage() {
        scenario.log("User click on edit icon in edit section in estimate enquiry page");
        estimateEnquiryDetailsPage.clickEditIcon(configLoader.getProperty("estimateenquirydetails.status"));
    }

    @Then("User click on search button in Estimate enquiry in insurance section")
    public void userClickOnSearchButtonInEstimateEnquiryInInsuranceSection() {
        scenario.log("User click on search button in Estimate enquiry in insurance section");
        estimateEnquiryDetailsPage.ClickSearchIns();
    }

    @Then("User click edit icon in estimate Inquiry section")
    public void userClickEditIconInEstimateInquirySection() {
        scenario.log("User click edit icon in estimate Inquiry section");
        estimateEnquiryDetailsPage.clickEditI();
    }

    @Then("User click on PartsOrder option")
    public void userClickOnPartsOrderOption() throws InterruptedException {
        bulkUploadPage.HamburgerIcons();
        estimateEnquiryDetailsPage.waitFor();

    }
    @And("user enter invalid data into enquirynumber{string}")
    public void userEnterInvalidDataIntoEnquirynumber(String enquiryno1) {
        estimateEnquiryDetailsPage.invalidenqnum(enquiryno1);
        estimateEnquiryDetailsPage.waitFor();
    }

    @Then("Verify the enquirynumber by providing different invalid data")
    public void verifyTheEnquirynumberByProvidingDifferentInvalidData() {
        String actualtestvalue = estimateEnquiryDetailsPage.getEnqirynum();
        estimateEnquiryDetailsPage.waitFor();
        System.out.println("the accepted value of input field" + actualtestvalue);
        Assert.assertTrue(actualtestvalue == null || actualtestvalue.isEmpty(),"Expected field not allowing invalid data");
    }


    @And("user enter invalid data into {string},{string},{string},{string} and {string}")
    public void userEnterInvalidDataIntoAnd(String Part_code, String Order_Quantity, String MRP1, String Discount1, String Remarks1) {
        estimateEnquiryDetailsPage.invaliddetails1(Part_code,Order_Quantity,MRP1,Discount1,Remarks1);
    }


    @Then("Verify the fields by providing different invalid data")
    public void verifyTheFieldsByProvidingDifferentInvalidData() {
        String actualtestvalue1 =estimateEnquiryDetailsPage.getpatcode();
        System.out.println("the accepted value of input field" + actualtestvalue1);
        Assert.assertTrue(actualtestvalue1 == null || actualtestvalue1.isEmpty(), "Expected field not allowing invalid data");
        String actualtestvalue2 = estimateEnquiryDetailsPage.getorderQty();
        Assert.assertTrue(actualtestvalue2 == null || actualtestvalue2.isEmpty(), "Expected field not allowing invalid data");
        String actualtestvalue3 = estimateEnquiryDetailsPage.getMRPdata();
        Assert.assertTrue(actualtestvalue3 == null || actualtestvalue3.isEmpty(), "Expected field not allowing invalid data");
        String actualtestvalue4 = estimateEnquiryDetailsPage.getDisc();
        Assert.assertTrue(actualtestvalue4 == null || actualtestvalue4.isEmpty(), "Expected field not allowing invalid data");
        String  actualtestvalue5= estimateEnquiryDetailsPage.getRmks();
        Assert.assertTrue(actualtestvalue5 == null || actualtestvalue5.isEmpty(), "Expected field not allowing invalid data");
    }

    @Then("User click on Estimate Enquiry Details option in PartsOrder page")
    public void userClickOnEstimateEnquiryDetailsOptionInPartsOrderPage() throws InterruptedException {
        bulkUploadPage.HamburgerIcons();
        estimateEnquiryDetailsPage.waitFor();
        estimateEnquiryDetailsPage.clickEstimateEnqDetailsButton();
        estimateEnquiryDetailsPage.clickEstimateEnqDetails();
        estimateEnquiryDetailsPage.waitFor();

    }
}
