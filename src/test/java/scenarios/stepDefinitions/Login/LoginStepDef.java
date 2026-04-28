package scenarios.stepDefinitions.Login;

import api.applicationApi.InvoiceApi;
import constants.Environment;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class LoginStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public Scenario scenario;
    public ScenarioContext scenarioContext;
    public CredsLoader credsLoader;
    public static Map<String, String> igstCreditLockCustomer = new HashMap<>();
    public static Map<String, String> igstNoCreditLockCustomer = new HashMap<>();
    public HomePage homePage;

    public LoginStepDef(TestContext testContext) {
        this.credsLoader = testContext.credsLoader;
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.scenarioContext = testContext.scenarioContext;
        this.homePage = testContext.homepage;
    }

    @Given("Log In to DMS")
    public void logInToDMS() {
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS")
    public void logInToKDMS() throws IOException {

        scenarioContext.setIgstCreditLockCustomer(new InvoiceApi().createCustomerWithCreditLock_Igst());
        scenarioContext.setIgstNoCreditLockCustomer(new InvoiceApi().createCustomerNoCreditLock_IGST());
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS with Koover Branch user type > Without CreditLock > IGST")
    public void logInToKDMSKooversBranch_Without_creditLock_IGST() throws IOException {

        scenarioContext.setIgstNoCreditLockCustomer(
                new InvoiceApi().createCustomerKooversBranch_IGST(InvoiceApi.CreditLockData.WITHOUT_CREDIT_LOCK));
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to DMS and create customer with outstanding credit and days limit")
    public void logInToDMSAndCreateCustomerWithOutStandingCreditAndDaysLimit() throws IOException {
        scenario.log("creating customer with outstanding credit and days limit");
        InvoiceApi invoiceApi = new InvoiceApi();
        Map<String, String> customerWithStandingData = invoiceApi.createCustomerWithOutStandingAmountAndDays("10000",
                "5");
        scenarioContext.setCustomerWithStandingData(customerWithStandingData);
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS with Koover Branch user type > With CreditLock > IGST")
    public void logInToKDMSKooversBranch_With_creditLock_IGST() throws IOException {

        scenarioContext.setIgstCreditLockCustomer(
                new InvoiceApi().createCustomerKooversBranch_IGST(InvoiceApi.CreditLockData.WITH_CREDIT_LOCK));
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS with Koover Branch user type >No CreditLock > CGST")
    public void logInToKDMSKooversBranch_No_CreditLock_CGST() throws IOException {

        scenarioContext.setCgstNoCreditLockCustomer(new InvoiceApi()
                .createCustomerKooversBranch_CGST(InvoiceApi.CreditLockData.WITHOUT_CREDIT_LOCK, false));

        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");

        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS with Koover Branch user type with TCS >No CreditLock > CGST")
    public void logInToKDMSKooversBranch_with_TCS_And_No_CreditLock_CGST() throws IOException {

        scenarioContext.setCgstNoCreditLockCustomer(
                new InvoiceApi().createCustomerKooversBranch_CGST(InvoiceApi.CreditLockData.WITHOUT_CREDIT_LOCK, true));
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to KDMS with Koover Branch user type >With CreditLock > CGST")
    public void logInToKDMSKooversBranch_With_CreditLock_CGST() throws IOException {

        scenarioContext.setCgstCreditLockCustomer(
                new InvoiceApi().createCustomerKooversBranch_CGST(InvoiceApi.CreditLockData.WITH_CREDIT_LOCK, false));
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> loginPage.loginToApplication(credsLoader.getProperty("username1"),
                    credsLoader.getProperty("password1"), credsLoader.getProperty("code"));
            case TEST -> loginPage.loginToApplication(credsLoader.getProperty("username"),
                    credsLoader.getProperty("password"), credsLoader.getProperty("code"));

        }
    }

    @Given("Log In to Invoice Sales Analyst")
    public void logInToInvoiceSlaesAnalyst() {
        scenario.log("user into Sales Analyst.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        loginPage.loginToApplication(credsLoader.getProperty("sales_username"),
                credsLoader.getProperty("sales_password"), credsLoader.getProperty("code"));
    }

    @When("User clicks submit button")
    public void userClicksSubmitButton() {
        scenario.log("user click on submit button.");
        loginPage.clickSubmit();
    }

    @Given("Log In to DMS with Invalid credentials")
    public void logInToDMSWithInvalidCredentials() {
        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        loginPage.loginToApplication(configLoader.getProperty("login.Username"), credsLoader.getProperty("password"),
                credsLoader.getProperty("code"));

    }

    @When("User click on submit button")
    public void userClickOnSubmitButton() {
        scenario.log("user click on submit button.");
        loginPage.clickSubmit();

    }

    @Given("Log In to DMS with empty credentials")
    public void logInToDMSWithEmptyCredentials() {
        scenario.log("Log In to DMS with empty credentials");
        loginPage.goTo(configLoader.getProperty("url"));
    }

    @Then("User opens new tab")
    public void userOpensNewTab() {
        scenario.log("User opens new tab");
        loginPage.waitFor();
        testContext.driver.switchTo().newWindow(WindowType.TAB);
    }

    @Then("User verifies simultaneously login same browser twice")
    public void userVerifiesSimultaneouslyLoginSameBrowserTwice() {
        scenario.log("User verifies simultaneously login same browser twice");
        loginPage.switchToNewTabAndClose();
        Assert.assertTrue(loginPage.verifyUrl(configLoader.getProperty("Home_url")));

    }

    @When("User click the submit button")
    public void userClickTheSubmitButton() {
        scenario.log("user click on submit button.");
        loginPage.clickSubmit();

    }

    @Then("User lands on home screen")
    public void userLandsOnHomeScreen() {
        scenario.log("User lands on home screen");
        loginPage.waitFor();
        Assert.assertTrue(loginPage.verifyUrl(configLoader.getProperty("Home_url")));

    }

    @Then("User verifies error messages")
    public void userVerifiesErrorMessages() {
        scenario.log("User verifies error messages");
        loginPage.waitFor();
        String text1 = loginPage.getTextOnElement(By.id("msgtxt"));
        Assert.assertEquals(text1, configLoader.getProperty("login.txtloginerror"));

    }

    @Then("User verify field level error messages")
    public void userVerifyFieldLevelErrorMessages() {
        scenario.log("User verify field level error messages");
        loginPage.waitFor();
        String text = loginPage.getTextOnElement(By.id("txtLoginId-error"));
        Assert.assertEquals(text, configLoader.getProperty("login.txtcodeerror"));

    }

    @Given("Log In to DMS with Koovers Branch user type")
    public void logInToKDMSKooversBranch() throws IOException {

        scenarioContext.setCgstNoCreditLockCustomer(new InvoiceApi()
                .createCustomerKooversBranch_CGST(InvoiceApi.CreditLockData.WITHOUT_CREDIT_LOCK, false));

        scenario.log("user into login page.");
        loginPage.goTo(configLoader.getProperty("url"));

        scenario.log("user enter username and password and code");

        String environment = System.getProperty("env", String.valueOf(Environment.STAGE));
        String userRole = System.getProperty("userRole").trim().toLowerCase();

        switch (Environment.valueOf(environment.toUpperCase())) {

            case STAGE -> {
                String username = credsLoader.getProperty("username." + userRole + ".stage");
                String password = credsLoader.getProperty("password." + userRole + ".stage");
                String code = credsLoader.getProperty("code");

                if (username == null || password == null) {
                    throw new RuntimeException("Missing credentials for role '" + userRole + "' in STAGE environment");
                }

                loginPage.loginToApplication(username, password, code);
            }

            case TEST -> {
                String username = credsLoader.getProperty("username." + userRole + ".test");
                String password = credsLoader.getProperty("password." + userRole + ".test");
                String code = credsLoader.getProperty("code");

                if (username == null || password == null) {
                    throw new RuntimeException("Missing credentials for role '" + userRole + "' in TEST environment");
                }

                loginPage.loginToApplication(username, password, code);
            }
        }
    }

}
