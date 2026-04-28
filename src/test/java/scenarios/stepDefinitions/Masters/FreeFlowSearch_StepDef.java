package scenarios.stepDefinitions.Masters;

import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import pages.Login.LoginPage;
import pages.Masters.FreeFlowSearchPage;

import utilities.ConfigLoader;

public class FreeFlowSearch_StepDef {

    private final pages.Masters.FreeFlowSearchPage FreeFlowSearchPage;
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    private Scenario scenario;
    private DbExecutor dbExecutor;

    public FreeFlowSearch_StepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.dbExecutor = testContext.dbExecutor;
        this.FreeFlowSearchPage = testContext.FreeFlowSearchPage;
    }

    @Then("User click on Free Flow Search")
    public void userClickOnFreeFlowSearch() {
        FreeFlowSearchPage.FreeFlowSearch();

    }

    @Then("User enter data on Part Code and click on search")
    public void userEnterDataOnPartCodeAndClickOnSearch() {
        FreeFlowSearchPage.materialCode(configLoader.getProperty("freeflowsearch.materialCode"));
    }
}
