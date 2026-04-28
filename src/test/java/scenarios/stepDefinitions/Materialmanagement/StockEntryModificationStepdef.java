package scenarios.stepDefinitions.Materialmanagement;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Materialmanagement.StockEntryModificationPage;
import utilities.ConfigLoader;

public class StockEntryModificationStepdef {
    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public StockEntryModificationPage stockEntryModificationPage;
    public Scenario scenario;

    public StockEntryModificationStepdef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.scenario = testContext.scenario;
        this.stockEntryModificationPage = testContext.stockEntryModificationPage;

    }

    @And("User clicks on common items radio button in stock entry popup")
    public void userClicksOnCommonItemsRadioButtonInStockEntryPopup() {
        scenario.log("User clicks on common items radio button in stock entry popup");
        stockEntryModificationPage.clickCommontItems();
        stockEntryModificationPage.getPartcodeList();

    }

    @Then("User click on stock entry modification page")
    public void userClickOnStockEntryModificationPage() {
        scenario.log("User click on stock entry modification page");
        stockEntryModificationPage.clickStockModification();
    }

    @Then("User enter material code and click search button")
    public void userEnterMaterialCodeAndClickSearchButton() {
        scenario.log("User enter material code and click search button");
        stockEntryModificationPage.entermatcode();
    }

    @Then("User verifies the Material code in the list of Stockentry edit page")
    public void userVerifiesTheMaterialCodeInTheListOfStockentryEditPage() {
        scenario.log("User verifies the Material code in the list of Stockentry edit page");
        stockEntryModificationPage.getstockdate();
        Assert.assertEquals(stockEntryModificationPage.getmatcode(), StockEntryModificationPage.pcode);
    }

    @Then("User select company branch from the dropdown list in stock entry edit page")
    public void userSelectCompanyBranchFromTheDropdownListInStockEntryEditPage() {
        scenario.log("User select company branch from the dropdown list in stock entry edit page");
        stockEntryModificationPage.SelectCompanyBranch();
    }

    @Then("User enter GRN Number in the search Textfield in stock entry edit page")
    public void userEnterGRNNumberInTheSearchTextfieldInStockEntryEditPage() {
        scenario.log("User enter GRN Number in the search Textfield in stock entry edit page");
        stockEntryModificationPage.EntertText();
    }

    @Then("User click on Edit icon in stock entry edit page")
    public void userClickOnEditIconInStockEntryEditPage() {
        scenario.log("User click on Edit icon in stock entry edit page");
        stockEntryModificationPage.clickEditicon();

    }

    @Then("User verifies the Material Details pop up in stock entry edit page")
    public void userVerifiesTheMaterialDetailsPopUpInStockEntryEditPage() {
        scenario.log("User verifies the Material Details pop up in stock entry edit page");
        String text = stockEntryModificationPage.HeaderTitle();
        Assert.assertEquals(text, configLoader.getProperty("stockedit.title"));
    }

    @Then("User click on cancel button in stock entry edit popup")
    public void userClickOnCancelButtonInStockEntryEditPopup() {
        scenario.log("User click on cancel button in stock entry edit popup");
        stockEntryModificationPage.ClickCancel();
    }

    @Then("User enter MRP and Purchase Discount and CGST and click save button")
    public void userEnterMRPAndPurchaseDiscountAndCGSTAndClickSaveButton() {
        scenario.log("User enter MRP and Purchase Discount and CGST and click save button");
        stockEntryModificationPage.ModifyMaterialDetails(configLoader.getProperty("stockedit.MRP"),
                configLoader.getProperty("stockedit.pd"));
    }

    @Then("User verifies the alert message of stock modification details")
    public void userVerifiesTheAlertMessageOfStockModificationDetails() {
        scenario.log("User verifies the alert message of stock modification details");
        Assert.assertTrue(stockEntryModificationPage.verifyAlertMessage(configLoader.getProperty("stockedit.alert")));

    }
}
