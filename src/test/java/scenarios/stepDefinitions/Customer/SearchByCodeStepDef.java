package scenarios.stepDefinitions.Customer;

import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Customer.SearchByCodePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;

public class SearchByCodeStepDef {
    public ConfigLoader configLoader;
    public TestContext testContext;
    public SearchByCodePage searchByCodePage;
    public Scenario scenario;
    public CustomerPage customerPage;
    public LoginPage loginPage;
    public ScenarioContext scenarioContext;

    public SearchByCodeStepDef(TestContext testContext) {
        this.loginPage = testContext.loginPage;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.searchByCodePage = testContext.searchByCodePage;
        this.scenario = testContext.scenario;
        this.customerPage = testContext.customerPage;
        this.scenarioContext = testContext.scenarioContext;

    }

    @Then("User click on view icon in inquiry page")
    public void userClickOnViewIconInInquiryPage() {
        customerPage.waitFor();
        scenario.log("User click on view icon in inquiry page");
        customerPage.clickViewIcon(scenarioContext.getCustomerCode());
        String actualString = configLoader.getProperty("customer.clist").trim();
        customerPage.waitFor();
        Assert.assertEquals(actualString, customerPage.ClickContact().trim());
    }

    @Then("User click on Search By code option")
    public void userClickOnSearchByCodeOption() {
        scenario.log("User click on Search By code option");
        customerPage.waitFor();
        customerPage.Hamburger_icon();
        searchByCodePage.waitFor();
        searchByCodePage.clickSearchCodeButton();
        searchByCodePage.waitFor();
        searchByCodePage.clickSearchByCode();
        searchByCodePage.waitFor();
    }

    @Then("User enter Customer code in the Customer Inquiry page")
    public void userEnterCustomerCodeInTheCustomerInquiryPage() {
        scenario.log("User enter Customer code in the Customer Inquiry page");
        searchByCodePage.EnterCusCode(scenarioContext.getCustomerCode());
        searchByCodePage.waitFor();
    }

    @Then("User click on Search button")
    public void userClickOnSearchButton() {
        scenario.log("User click on Search button");
        searchByCodePage.clickSearchBtn();
    }

    @Then("User enter Customer Name in the Customer Inquiry page")
    public void userEnterCustomerNameInTheCustomerInquiryPage() {
        scenario.log("User enter Customer Name in the Customer Inquiry page");
        searchByCodePage.waitFor();
        searchByCodePage.enterCusName();
    }

    @Then("User enter Mobile Number in the Customer Inquiry page")
    public void userEnterMobileNumberInTheCustomerInquiryPage() {
        scenario.log("User enter Mobile Number in the Customer Inquiry page");
        searchByCodePage.enterCusMobile();
    }

    @Then("User enter GSTIN Number in the Customer Inquiry page")
    public void userEnterGSTINNumberInTheCustomerInquiryPage() {
        scenario.log("User enter GSTIN Number in the Customer Inquiry page");
        searchByCodePage.enterCusGst();
    }

    @Then("User enter City in the Customer Inquiry page")
    public void userEnterCityInTheCustomerInquiryPage() {
        scenario.log("User enter City in the Customer Inquiry page");
        searchByCodePage.EnterCusCode(scenarioContext.getCustomerCode());
        searchByCodePage.enterCity(scenarioContext.getCustomerCity());
    }

    @Then("User enter customer code and customer name and mobile number and GSTIN and City in the Customer Inquiry page")
    public void userEnterCustomerCodeAndCustomerNameAndMobileNumberAndGSTINAndCityInTheCustomerInquiryPage() {
        scenario.log(
                "User enter customer code and customer name and mobile number and GSTIN and City in the Customer Inquiry page");
        searchByCodePage.EnterCusCode(scenarioContext.getCustomerCode());
        searchByCodePage.enterCusName();
        searchByCodePage.enterCusGst();
        searchByCodePage.enterCusMobile();
        searchByCodePage.enterCity(scenarioContext.getCustomerCity());
    }

    @Then("User enter City in  Customer Inquiry page")
    public void userEnterCityInCustomerInquiryPage() {
        scenario.log("User enter City in  Customer Inquiry page");
        searchByCodePage.waitFor();
        searchByCodePage.enterCity(scenarioContext.getCustomerCity());
    }

    @Then("User click on  De-activate button in inquiry page")
    public void userClickOnDeActivateButtonInInquiryPage() {
        scenario.log("User click on  De-activate button in inquiry page");
        searchByCodePage.clickDeAct();
    }

    @Then("User verify the customer deactivated alert message and click ok button")
    public void userVerifyTheCustomerDeactivatedAlertMessageAndClickOkButton() {
        scenario.log("User verifies the alert message ");
        customerPage.waitFor();
        customerPage.ClickAccept();
        boolean messagetext = customerPage
                .verifyAlertMessage(configLoader.getProperty("customer.deactivatealertmessage"));
        Assert.assertTrue(messagetext);
    }

    @Then("User enter customer name in searchbar")
    public void userEnterCustomerNameInSearchbar() {
        scenario.log("User enter customer name in searchbar");
        customerPage.enterCustomerName();
    }

    @Then("User click on delete icon in the customer inquiry screen")
    public void userClickOnDeleteIconInTheCustomerInquiryScreen() {
        scenario.log("User click on delete icon in the customer inquiry screen");
        customerPage.clickDeleteIcon();
    }

    @Then("User verify the customer delete alert message and click ok button")
    public void userVerifyTheCustomerDeleteAlertMessageAndClickOkButton() {
        scenario.log("User verifies the alert message ");
        customerPage.ClickAccept();
        boolean messagetext = customerPage
                .verifyAlertMessage(configLoader.getProperty("customer.deactivatealertmessage"));
        Assert.assertTrue(messagetext);
    }

}
