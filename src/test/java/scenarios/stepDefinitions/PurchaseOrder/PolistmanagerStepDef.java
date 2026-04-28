package scenarios.stepDefinitions.PurchaseOrder;

import api.applicationApi.CreatePurchaseApi;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.poi.ddf.EscherColorRef;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.Login.LoginPage;
import pages.Materialmanagement.DamagedStockPage;
import pages.Materialmanagement.IntraBranchStockEntryDCPage;
import pages.Materialmanagement.StockEntryPage;
import pages.PartsOrder.BulkUploadPage;
import pages.PurchaseOrder.PolistManagerPage;
import utilities.ConfigLoader;

import java.awt.*;

public class PolistmanagerStepDef {

    public TestContext testContext;
    public ConfigLoader configLoader;
    public WebDriver driver;
    public LoginPage loginPage;

    public StockEntryPage stockEntryPage;
    public Scenario scenario;
    public BulkUploadPage bulkUploadPage;
    public IntraBranchStockEntryDCPage intraBranchStockEntryDCPage;
    public DamagedStockPage damagedStockPage;
    public PolistManagerPage polistManagerPage;
    public ScenarioContext scenarioContext;

    public PolistmanagerStepDef(TestContext testContext) {
        this.testContext = testContext;
        this.configLoader = testContext.configLoader;
        this.driver = testContext.driver;
        this.loginPage = testContext.loginPage;
        this.scenario = testContext.scenario;
        this.stockEntryPage = testContext.stockEntryPage;
        this.bulkUploadPage = testContext.bulkUploadPage;
        this.intraBranchStockEntryDCPage = testContext.intraBranchStockEntryDCPage;
        this.damagedStockPage = testContext.damagedStockPage;
        this.polistManagerPage = testContext.polistManagerPage;
        this.scenarioContext = testContext.scenarioContext;

    }

    @And("User clicks on Polistmanager under purchased order")
    public void userClicksOnPolistmanagerUnderPurchasedOrder()
    {
        scenarioContext.setAddPurchaseOrderNum(new CreatePurchaseApi().createPurchaseOrder().get("ponum"));
        polistManagerPage.clicKPolistManager();
    }

    @And("User selects company from dropdown in polistmanager page")
    public void userSelectsCompanyFromDropdownInDamagedstockPage() {

        polistManagerPage.selectCompanyBranchFromDropdown(1);
    }

    @And("User enters partnumber in polistmanager page")
    public void userEntersPartnumberInPolistmanagerPage() {
        polistManagerPage.enterPartNumber(new ConfigLoader().getProperty("polistmanager.partnumber"));

    }

    @And("User clicks on AddpurchaseOrder Button")
    public void userClicksOnAddpurchaseOrderButton() {
        polistManagerPage.clickAddPurchaseOrderButton();
    }

    @Then("User should navigate to Addpurchaseorder page")
    public void userShouldNavigateToAddpurchaseorderPage() {
        Assert.assertTrue(polistManagerPage.isAddPurchaseOrderLabelDisplayed());
    }

    @And("User selects Billing branch from dropdown in Addpurchaseorder page")
    public void userSelectsBillingBranchFromDropdownInAddpurchaseorderPage() {
        polistManagerPage.selectBillingBranchFromDropdown(1);
    }

    @And("User selects shipped to  branch from dropdown in Addpurchaseorder page")
    public void userSelectsShippedToBranchFromDropdownInAddpurchaseorderPage() {
        polistManagerPage.selectShippredToFromDropdown(1);
    }

    @And("user enters Billing address")
    public void userEntersBillingAddress() throws InterruptedException {
        polistManagerPage.enterBillingAddress(new ConfigLoader().getProperty("polistmanager.billingaddress"));
    }

    @And("User enters shipping address")
    public void userEntersShippingAddress() {
        polistManagerPage.enterShippingAddress(new ConfigLoader().getProperty("polistmanager.shippingaddress"));
    }

    @And("User click on material tab")
    public void userClickOnMaterialTab() {
        polistManagerPage.clickMaterialTab();
    }

    @And("User edit the quantity in material page")
    public void userEditTheQuantityInMaterialPage() {
        polistManagerPage.editQuantity("10");
    }

    @And("User click on Add material")
    public void userClickOnAddMaterial() {
        polistManagerPage.clickAddMaterialButton();
    }

    @And("User selects commonitems radio button in Addpurchaseorder page")
    public void userSelectsCommonitemsRadioButtonInAddpurchaseorderPage() {
        polistManagerPage.clickCommonItemsRadioButton();
    }

    @And("User clicks on save button from the pop up")
    public void userClicksOnSaveButtonFromThePopUp() throws InterruptedException {
        polistManagerPage.clickSaveButtonFromPopup();
    }

    @And("User click on save in Addpurchaseorder page")
    public void userClickOnSaveInAddpurchaseorderPage() throws InterruptedException {
        polistManagerPage.clickSavePurchaseOrder();
    }

    @Then("User should see alert pop up and verify  success message")
    public void userShouldSeeAlertPopUpAndVerifySuccessMessage() throws InterruptedException {
        Assert.assertTrue(polistManagerPage
                .verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.createordesuccess")));
    }

    @Then("User click on Select Vehicle button in add material popup")
    public void userClickOnSelectVehicleButtonInAddMaterialPopup() {
        polistManagerPage.ClickVehicleButton();
    }

    @Then("User select Brand and select Model and select Fuel Type and Select Year and select variant from select vehicle popup")
    public void userSelectBrandAndSelectModelAndSelectFuelTypeAndSelectYearAndSelectVariantFromSelectVehiclePopup() {
        polistManagerPage.selectVehicleDetails();
    }

    @Then("User enter Part name and click search button")
    public void userEnterPartNameAndClickSearchButton() {
        polistManagerPage.EnterPartName(configLoader.getProperty("polistmanager.partName"));
    }

    @Then("User click on add button in  add material popup")
    public void userClickOnAddButtonInAddMaterialPopup() {
        polistManagerPage.clickCategory();
        // polistManagerPage.clickAddBtn();

    }

    @And("User select Partnumber radio button")
    public void userSeelctPartnumberRadioButton() {
        polistManagerPage.clickPartNumberRadioButton();
    }

    @And("User enters partnumber in the pop up")
    public void userEntersPartnumberInThePopUp() {
        polistManagerPage.enterPartNumber(new ConfigLoader().getProperty("polistmanager.partnumber"));
    }

    @And("User clicks on search button in the pop up")
    public void userClicksOnSearchButtonInThePopUp() {
        polistManagerPage.clickSearchButtonFromPopUp();
    }

    @And("User enter vehicle number in the pop up")
    public void userEnterVehicleNumberInThePopUp() {
        polistManagerPage.enterVehicleNumber(new ConfigLoader().getProperty("vehiclenumber"));
    }

    @And("user click on search button in the pop up")
    public void userClickOnSearchButtonInThePopUp() {
        polistManagerPage.clickVehicleSearchButton();
    }

    @Then("User should see Please select the vendor  message")
    public void userShouldSeeBillingErrorMessage() {
        Assert.assertEquals(polistManagerPage.getErrormessagetxt(),
                new ConfigLoader().getProperty("polistmanager.billingerrormessage"));
    }

    @Then("User should see Please add atleast one item to create a Purchase Order. error message")
    public void userShouldSeeErrorMessage() {
        Assert.assertEquals(polistManagerPage.getErrormessagetxt(),
                new ConfigLoader().getProperty("polistmanager.atleastoneitem"));
    }

    @And("User clicks on add stock")
    public void userClicksOnAddStock() {

        scenarioContext.setAddPurchaseOrderNum(new CreatePurchaseApi().createPurchaseOrder().get("ponum"));
        driver.navigate().refresh();
        polistManagerPage.clickAddstockButton();
    }

    @And("User clicks on save button in polistmanager page")
    public void userClicksOnSaveButtonInPolistmanagerPage() throws InterruptedException {
        polistManagerPage.clickSaveButton();
    }

    @Then("User should see stock entry details success message in polistmanager page")
    public void userShouldSeeStockEntryDetailsSuccessMessageInPolistmanagerPage() throws InterruptedException {
        Assert.assertTrue(polistManagerPage
                .verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.stockentrysuccessfull")));
    }

    @And("User enters rack number in polistmanager page")
    public void userEntersRackNumberInPolistmanagerPage() throws InterruptedException, AWTException {
        polistManagerPage.enterRackNumer("R");
    }

    @And("User enters invoiceNo in polistmanager page")
    public void userEntersInvoiceNoInPolistmanaerPage() {
        polistManagerPage.enterInvoiceNo();
    }

    @And("User clicks on view in polistmanager page")
    public void userClicksOnViewInPolistmanagerPage() {
        polistManagerPage.clickViewButton();
    }

    @And("User enters vendor name in polistmanager page")
    public void userEntersVendorNameInPolistmanagerPage() throws InterruptedException, AWTException {
        polistManagerPage.enterVendor(new ConfigLoader().getProperty("vendorName"));
    }

    @And("User click on search button in polistmanager page")
    public void userClickOnSearchButtonInPolistmanagerPage() {
        polistManagerPage.clickSearchButton();
    }

    @Then("verify the url of purchaseorder window")
    public void verifyTheUrlOfPurchaseorderWindow() {
        Assert.assertTrue(polistManagerPage.verifyUrlPath(new ConfigLoader().getProperty("PurchaseOrderPrintURl"),
                driver.getCurrentUrl()));
    }

    @And("User clicks on DownloadCsv button")
    public void userClicksOnDownloadCsvButton() {
        polistManagerPage.clickDonwloadCsvButton();
    }

    @And("User clicks on Print button")
    public void userClicksOnPrintButton() {
        polistManagerPage.clickPrintButton();
    }

    @And("User clicks on edit button  in polistmanager page")
    public void userClicksOnEditButtonInPolistmanagerPage()
    {

        polistManagerPage.clickEditButton();
    }

    @And("User clicks on material tab")
    public void userClicksOnMaterialTab() {
        polistManagerPage.clickMaterialTab();
    }

    @And("User enters Order quantity")
    public void userEntersOrderQuantity() {

        polistManagerPage.enterOrderQuantity("10");

    }

    @And("User clicks on Update button")
    public void userClicksOnUpdateButton() {
        polistManagerPage.clickUpdateButton();
    }

    @Then("User should see the purchase order details successfully updated")
    public void userShouldSeeThePurchaseOrderDetailsSuccessfullyUpdated() throws InterruptedException {
        Assert.assertTrue(polistManagerPage
                .verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.updatesuccessfull")));
    }

    @And("User clicks on delete button  in polistmanager page")
    public void userClicksOnDeleteButtonInPolistmanagerPage() {
        polistManagerPage.clickDeleteButton();
    }

    @Then("User should see the Are you sure you want to delete the Order?")
    public void userShouldSeeTheAreYouSureYouWantToDeleteTheOrder() throws InterruptedException {
        Assert.assertTrue(
                polistManagerPage.verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.deleteAlert")));
    }

    @Then("User should see the purchase order details successfully deleted")
    public void userShouldSeeThePurchaseOrderDetailsSuccessfullyDeleted() throws InterruptedException {
        Assert.assertTrue(
                polistManagerPage.verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.deleteSuccess")));
    }

    @And("User clicks on delete button  in edit purchaseOrder  page")
    public void userClicksOnDeleteButtonInEditPurchaseOrderPage() {
        polistManagerPage.clickDeleteButtonInEditPage();
    }

    @Then("User should see the Are you sure you want to delete the item?")
    public void userShouldSeeTheAreYouSureYouWantToDeleteTheItem() throws InterruptedException {

        Assert.assertTrue(
                polistManagerPage.verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.deleteitem")));
    }

    @Then("User should see the purchase item details successfully deleted")
    public void userShouldSeeThePurchaseItemDetailsSuccessfullyDeleted() throws InterruptedException {
        Assert.assertTrue(polistManagerPage
                .verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.deleteitemSuccess")));
    }

    @And("User enters received quantity in polistmanager page")
    public void userEntersReceivedQuantityInPolistmanagerPage() throws InterruptedException {
        polistManagerPage.enterReceivedQuantity("1");
    }

    @And("User enters rack number in AddStock page")
    public void userEntersRackNumberInAddStockPage() throws InterruptedException, AWTException {
        polistManagerPage.enterRackNumberinAddStock();
    }

    @And("User enters purchase discount in Stock entry page")
    public void userEntersPurchaseDiscountInStockEntryPage() {
        polistManagerPage.enterPD(new ConfigLoader().getProperty("PurchaseDiscount"));
    }

    @Then("Verify all the details are displayed on print screen")
    public void verifyAllTheDetailsAreDisplayedOnPrintScreen() {
        polistManagerPage.verifyAllDetails();
    }

    @And("User changes the alternateBrand and alternateMRP")
    public void userChangesTheAlternateBrandAndAlternateMRP() {

        polistManagerPage.changeAlternateBrand(new ConfigLoader().getProperty("polistmanager.alternateBrand"));
        polistManagerPage.changeAlternatMrp(1);
    }

    @Then("User should see the  purchase item details successfully updated")
    public void userShouldSeeThePurchaseItemDetailsSuccessfullyUpdated() {
        Assert.assertTrue(
                polistManagerPage.verifyAlertMessage(new ConfigLoader().getProperty("purchaseOrder.updatesuccess")));
    }

    @Then("User should see the Please add atleast one item to create a Purchase Order error message")
    public void userShouldSeeThePleaseAddAtleastOneItemToCreateAPurchaseOrderErrorMessage() {
        Assert.assertTrue(polistManagerPage.isPleaseSelectAtleastOnematerialErrorMessageDisplayed());
    }

    @Then("User should see the Please select the vendor error message")
    public void userShouldSeeThePleaseSelectTheVendorErrorMessage() {
        Assert.assertTrue(polistManagerPage.isPleaseSelectVendorErrorMessageDisplayed());
    }

    @Then("User Should see the billing branch dropdown auto selected")
    public void userShouldSeeTheBillingBranchDropdownAutoSelected() {
        Assert.assertTrue(polistManagerPage.isBillingBranchAutoSelected());
    }

    @And("User Should see the partname under material tab")
    public void userShouldSeeThePartnameUnderMaterialTab() {
        Assert.assertTrue(polistManagerPage.isMaterialNameDisplayed());
    }

    @Then("Ordered quantity and received quantity should be same")
    public void orderedQuantityAndReceivedQuantityShouldBeSame() throws InterruptedException {

        Assert.assertEquals(polistManagerPage.orderQuantity(), polistManagerPage.receivedQuantity());
    }

    @And("User updates the Received Quantity")
    public void userUpdatesTheReceivedQuantity() throws InterruptedException {
        polistManagerPage.enterReceivedQuantity("1");
    }

    @And("User enters more than  the ordered Quantity")
    public void userEntersMoreThanTheOrderedQuantity() throws InterruptedException {
        polistManagerPage.enterMoreThanOrderedQuantity();
    }

    @Then("User should see error message Received qty should not be more than order qty")
    public void userShouldSeeErrorMessageReceivedQtyShouldNotBeMoreThanOrderQty() {
        Assert.assertTrue(polistManagerPage.isReceivedqtyshouldnotbemorethanorderqtyDisplayed());
    }

    @And("User enters the already used invoiced number and click on save button in polistmanager page")
    public void userEntersTheAlreadyUsedInvoicedNumberAndClickOnSaveButtonInPolistmanagerPage()
            throws InterruptedException {
        polistManagerPage
                .enterAlreadyUsedInvoiceNumber(new ConfigLoader().getProperty("polistmanager.usedVendorInvoiceNumber"));
    }

    @Then("User should see error message Stock has been already taken for this invoice")
    public void userShouldSeeErrorMessageStockHasBeenAlreadyTakenForThisInvoice() {
        Assert.assertTrue(polistManagerPage
                .verifyAlertMessage(new ConfigLoader().getProperty("polistmanager.alreadyStocktaken")));
    }

    @And("User click on save button in add Stock entry page")
    public void userClickOnSaveButtonInAddStockEntryPage() throws InterruptedException {
        polistManagerPage.clickSaveInStockEntryPage();
    }

    @Then("User should see please Update purchase discount error message")
    public void userShouldSeePleaseUpdatePurchaseDiscount() {
        Assert.assertTrue(polistManagerPage.isPleaseUpdatePurchaseDiscountErrorMessageDisplayed());
    }

    @And("User enters purchase discount")
    public void userEnterPurchaseDiscount() {
        polistManagerPage.enterPdNumber(new ConfigLoader().getProperty("PurchaseDiscount"));
    }

    @Then("User should see please Update rack number error message")
    public void userShouldSeePleaseUpdateRackNumberErrorMessage() {
        Assert.assertTrue(polistManagerPage.isPleaseUpdateRackNumberErrorMessageDisplayed());
    }

    @Then("User should see Please select the billing branch message")
    public void userShouldSeePleaseSelectTheBillingBranchMessage() {
        Assert.assertEquals(polistManagerPage.getErrormessagetxt(),
                new ConfigLoader().getProperty("polistmanager.billingerrormessage"));
    }

    @And("User clicks add item from the list")
    public void userClicksAddItemFromTheList() {

        polistManagerPage.clickaddfromthelistButton();
    }

    @And("User enters the quantity")
    public void userEntersThe() throws InterruptedException {
        Thread.sleep(2000);

        polistManagerPage.enterQuantity(new ConfigLoader().getProperty("Quantity"));

    }


    @And("verify if the invalid vehicle number and partname text exists")
    public void verifyIfTheTextExists() {
        Assert.assertNotEquals(polistManagerPage.getEnteredPartNameText(),
                new ConfigLoader().getProperty("polistmanager.invalidPartName"));
        Assert.assertNotEquals(polistManagerPage.getEnteredVehicleNumberText(),
                new ConfigLoader().getProperty("polistmanager.invalidVehicleNumber"));
    }

    @And("User enter invalid partname in the pop up")
    public void userEnterInvalidPartnameInThePopUp() {
        polistManagerPage.enterPartName(configLoader.getProperty("polistmanager.invalidPartName"));
    }


    @And("User enters invalid partnumber in the pop up")
    public void userEntersInvalidPartnumberInThePopUp() {
        polistManagerPage.enterPartNumber(new ConfigLoader().getProperty("polistmanager.invalidPartNumber"));
    }


    @And("User enters invalid {string} in the pop up")
    public void userEntersInvalidInThePopUp(String partnumber) {
        polistManagerPage.enterPartNumber(partnumber);
    }

    @Then("verify if the invalid {string} text exists")
    public void verifyIfTheInvalidTextExists(String expectedText) {
        String actualText = polistManagerPage.getEnteredInvalidPartNumberText();
        Assert.assertNotEquals(actualText, expectedText);
    }

    @And("User enters more than five digits in the {string} field")
    public void userEntersMoreThanFiveDigitsInTheField(String quantity) throws InterruptedException {
        polistManagerPage.entermaxQuantity(quantity);
    }

    @Then("verify the entered {string} is more than five digits")
    public void verifyTheEnteredIsMoreThanFiveDigits(String expectedquantity) {
        String actualQuantity = polistManagerPage.getEnteredQuantity();
        Assert.assertNotEquals(actualQuantity, expectedquantity);
    }


    @And("User enter  invalid {string} number in the pop up")
    public void userEnterInvalidNumberInThePopUp(String vehicleNumber) {
        polistManagerPage.enterVehicleNumber(vehicleNumber);

    }

    @And("User enter  invalid {string} in the pop up")
    public void userEnterInvalidInThePopUp(String vehicleNumber) {
        polistManagerPage.enterVehicleNumber(vehicleNumber);
        System.out.println("vehicleNumber : " + vehicleNumber);
    }


    @Then("verify if the invalid {string} and invalid {string}  exists")
    public void verifyIfTheInvalidAndInvalidExists(String expectedVehicleNumber, String expectedPartName) {
        String actualpartname = polistManagerPage.getEnteredPartNameText();
        Assert.assertNotEquals(actualpartname, expectedPartName);


        String actualVehicleNUmber = polistManagerPage.getEnteredVehicleNumberText();
        Assert.assertNotEquals(actualVehicleNUmber, expectedVehicleNumber);

    }

    @And("User enter invalid {string} in  pop up")
    public void userEnterInvalidInPopUp(String partname) {
        polistManagerPage.enterPartName(partname);

    }


}
