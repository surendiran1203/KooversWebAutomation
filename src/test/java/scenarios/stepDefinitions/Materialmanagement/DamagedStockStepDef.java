package scenarios.stepDefinitions.Materialmanagement;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Dashboard.HomePage;
import pages.Login.LoginPage;
import pages.Materialmanagement.DamagedStockPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import utilities.ConfigLoader;

public class DamagedStockStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;
    public HomePage homepage;
    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;
    public DamagedStockPage damagedStockPage;

    public DamagedStockStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.homepage = testContext.homepage;
        this.scenario = testContext.scenario;
        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;
        this.damagedStockPage = testContext.damagedStockPage;

    }

    @And("User clicks on Damaged stock   under Material Management")
    public void userClicksOnDamagedstockUnderMaterialManagement() {
        damagedStockPage.clickDamagedStock();
    }

    @And("User enters partcode in Damaged stock page")
    public void userEntersInDamagedStockPage() {
        damagedStockPage.enterPartNumber(new ConfigLoader().getProperty("damagedStockPage.partcode"));
    }

    @And("User clicks on searchByPart button in Damaged stock page")
    public void userClickOnSearchByPartButtonInDamagedstockPage() {
        damagedStockPage.clickSearchByPart();
    }

    @And("User enter damaged quantity")
    public void userEnterDamagedQuantityAs() {
        damagedStockPage.enterDamagedQuantity("1");
    }

    @And("user clicks on update button")
    public void userClickOnUpdateButton() {
        damagedStockPage.clickUpdateButton();
    }

    @And("User enter comments")
    public void userEnterComments() {
        damagedStockPage.enterComments(" Damaged stock ");
    }

    @And("User selects company from dropdown in Damaged stock page")
    public void userSelectsCompanyFromDropdownInDamagedstockPage() {
        damagedStockPage.selectCompanyBranchFromDropdown(1);
    }

    @Then("User enters Damage_Qty {string} and Comments {string}")
    public void userEntersDamage_QtyAndComments(String Damange_Qty, String Comments) {
        damagedStockPage.dmgandcmd(Damange_Qty,Comments);


    }

    @And("Verify Damage_Qty and Comments by entering invalid details")
    public void verifyDamage_QtyAndCommentsByEnteringInvalidDetails() {
        String avalue = damagedStockPage.getdmg();
        System.out.println("the accepted value of input field" + avalue);
        Assert.assertTrue(avalue == null || avalue.isEmpty(), "Expected field not allowing invalid data");
        String avalue1 = damagedStockPage.getcmd();
        Assert.assertTrue(avalue1 == null || avalue1.isEmpty(), "Expected field not allowing invalid data");
    }
}
