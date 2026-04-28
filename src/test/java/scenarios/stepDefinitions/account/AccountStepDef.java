package scenarios.stepDefinitions.account;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.MyAccount.AccountPage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

public class AccountStepDef {
    public ConfigLoader configLoader;
    public AccountPage accountpage;
    public LoginPage loginPage;
    public Scenario scenario;
    public CredsLoader credsLoader;
    public TestContext testContext;

    public AccountStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.credsLoader = testContext.credsLoader;
        this.configLoader = testContext.configLoader;
        this.loginPage = testContext.loginPage;
        this.accountpage = testContext.accountpage;
        this.scenario = testContext.scenario;
    }

    @Then("User click on Save button")
    public void userClickOnSaveButton() {
        scenario.log("user click on save button.");
        accountpage.ClickSaveBtn();
        String res = accountpage.getTextOnElement(By.id("txtCurrentPwd-error"));
        Assert.assertEquals(res, configLoader.getProperty("account.txterror"));
        System.out.println();
    }

    @Then("User enter current password and new password and confirm password in the text fields")
    public void userEnterCurrentPasswordAndNewPasswordAndConfirmPasswordInTheTextFields() {
        scenario.log("user enter change password,new password,confirm password");
        accountpage.enterPasswordDetails(configLoader.getProperty("account.currentpassword"),
                configLoader.getProperty("account.newpassword1"), configLoader.getProperty("account.confirmpassword1"));
        scenario.log("user click on save button");
        accountpage.ClickSaveBtn();
        scenario.log("user should verify the alert message");
        accountpage.verifyAlertMessage(configLoader.getProperty("account.err"));
        Assert.assertTrue(accountpage.verifyAlertMessage(configLoader.getProperty("account.err")));
    }

    @Then("User enter current password and new password and confirm password in the text field")
    public void userEnterCurrentPasswordAndNewPasswordAndConfirmPasswordInTheTextField() {
        scenario.log("User enter current password and new password and confirm password in the text field");
        accountpage.enterPasswordDetails(configLoader.getProperty("account.currentpassword"),
                configLoader.getProperty("account.newpassword2"), configLoader.getProperty("account.confirmpassword2"));
        accountpage.ClickSaveBtn();
        Assert.assertTrue(accountpage.verifyAlertMessage("Password updated."));
    }

    @Then("User click on logout button")
    public void userClickOnLogoutButton() {
        scenario.log("user click on clickLogout option.");
        accountpage.clickLogout();
        Assert.assertEquals(configLoader.getProperty("url"), testContext.driver.getCurrentUrl());
    }

    @Then("User click on My account dropdown in menu")
    public void userClickOnMyAccountDropdownInMenu() {
        scenario.log("user click on my account in the menu list.");
        accountpage.clickAccount();
    }

    @Then("User click on change Password option")
    public void userClickOnChangePasswordOption() {
        scenario.log("user click on change password option.");
        accountpage.clickConfirmPassword();
        accountpage.waitFor();
    }

    @Then("User enter correct current password and new password and wrong confirm password in the text fields")
    public void userEnterCorrectCurrentPasswordAndNewPasswordAndWrongConfirmPasswordInTheTextFields() {
        scenario.log("user enter current password and new password and wrong confirm password");
        accountpage.enterPasswordDetails(configLoader.getProperty("account.currentpassword"),
                configLoader.getProperty("account.newpassword"), configLoader.getProperty("account.confirmpassword"));
        accountpage.ClickSaveBtn();
        String error = accountpage.getTextOnElement(By.id("txtConfirmPwd-error"));
        Assert.assertEquals(error, configLoader.getProperty("account.terror"));
    }

    @Given("Log In to DMS with new credentials")
    public void logInToDMSWithNewCredentials() {
        loginPage.goTo(configLoader.getProperty("url"));
        scenario.log("user enter username and password and code");
        loginPage.loginToApplication(credsLoader.getProperty("username1"), credsLoader.getProperty("password1"),
                credsLoader.getProperty("code1"));
    }
}
