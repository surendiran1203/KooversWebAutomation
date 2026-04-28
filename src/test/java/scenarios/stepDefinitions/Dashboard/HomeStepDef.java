package scenarios.stepDefinitions.Dashboard;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;

public class HomeStepDef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;
    public Scenario scenario;

    public HomeStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;
    }

    @Then("User click on Refresh Customer list Button")
    public void userClickOnRefreshCustomerListButton() {
        homepage.waitFor();
        scenario.log("user click on refresh customer list");
        homepage.clickRefreshCustomerList();
        homepage.waitFor();
        homepage.verifyAlertMessage(configLoader.getProperty("home.alertmessage"));
        Assert.assertEquals(configLoader.getProperty("home.title"), homepage.TitleVerify());
    }

    @Then("User click on Refresh Workshop list Button")
    public void userClickOnRefreshWorkshopListButton() {
        scenario.log("user click on refresh workshop list.");
        homepage.clickRefreshWorkshopList();
        homepage.waitFor();
        Assert.assertEquals(configLoader.getProperty("home.title"), homepage.TitleVerify());
    }

    @Then("User verify refresh customer list button is visible in homepage")
    public void userVerifyRefreshCustomerListButtonIsVisibleInHomepage() {
        scenario.log("User verify refresh customer list button is visible in homepage");
        homepage.waitFor();
        homepage.CustomerListDisplayed();
    }

    @Then("User verify refresh workshop list button is visible in homepage")
    public void userVerifyRefreshWorkshopListButtonIsVisibleInHomepage() {
        scenario.log("User verify refresh workshop list button is visible in homepage");
        homepage.waitFor();
        homepage.WorkshopListDisplayed();
    }

}
