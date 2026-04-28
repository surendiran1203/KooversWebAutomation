package pages.PurchaseOrder;

import api.applicationApi.DeliveryChallanAPI;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import pages.BasePage;
import utilities.ConfigLoader;

import java.awt.*;
import java.util.Set;

public class PolistManagerPage extends BasePage
{
    private final By addButton = By.xpath("(//input[@value='Add'])[1]");
    private final By orderQuantity = By.name("orderQty");
    private final By receivedQuantity = By.name("itemQty");
    private final By materialName = By.cssSelector(
            "body > div:nth-child(1) > div:nth-child(5) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(3) > div:nth-child(1) > form:nth-child(1) > table:nth-child(1) > tbody:nth-child(2) > tr:nth-child(3) > td:nth-child(5)");
    private final By category1 = By.xpath("//div[contains(text(),'CHEVROLET')]");
    private final By category2 = By.xpath("//div[contains(text(),'CHEVROLET AVEO')]");
    private final By category3 = By.xpath("//div[contains(text(),'1.4L 2009 - 2012')]");
    private final By errorMessage = By.id("msgtxt");
    private final By quantity = By.xpath("//input[@class='numberValidation']");
    private final By deleteButtoninEditPage = By.xpath("//i[@class='fa fa-times fontdelt']");
    private final By deleteButton = By.id("delete-po");
    private final By updateButton = By.xpath("//input[@value='Update']");
    private final By textOrderQuantity = By.xpath("//input[contains(@id, 'txtOrderQty_')]");
    private final By materialTab = By.xpath("//a[@id='nav-contactsTab-tab']");
    private final By editButton = By.id("update-po");
    private final By downloadCsvButton = By.xpath("//input[@id='txtcsv']");
    private final By printButton = By.xpath("//input[@id='saveButton']");
    private final By searchButton = By.xpath("//input[@id='searchPO']");
    private final By vendor = By.id("vendorDL");
    private final By viewButton = By.id("view-po");
    private final By updatePD = By.xpath("//input[@id='updatePD']");
    private final By vendorReqErrorMessage = By.xpath(" //input[@id='txtVendorInvNo']");
    private final By invoiceNo = By.xpath("//input[@id='txtVendorInvNo']");
    private final By enterQuantity = By.xpath("(//input[@type='text'])[9]");
    private final By rackNumber = By.xpath("//input[@id='rackSelected']");
    private final By rackNumberAddStock = By.xpath(" //input[@id='rackSelected']");
    private final By pdNumber = By.name("discount");
    private final By saveButton = By.xpath("//input[@id='saveButton']");
    private final By addStock = By.id("stock-po");
    private final By plsSelectAtleastOneMaterial = By.xpath("//p[@id='msgtxt']");
    private final By plsUpdatePurchaseDiscount = By.xpath("//p[text()='Please Update Purchase Discount']");
    private final By plsUpdateRackNumber = By.xpath("//p[text()='Please Update Rack Number']");
    private final By vehicleNumberfield = By.xpath("//input[@id='txtVehicleNumber']");
    private final By vehicleSearchButton = By.xpath("//span[@id='searchpaymentdetails']");
    private final By searchButtonFromPopUp = By.xpath("//span[@onclick='searchPartsItempop()']");
    private final By partNumberRadiobutton = By.xpath("//input[@id='partcoderadio']");
    private final By SelectBrand = By.xpath("//div[@onclick=\"onMakeChange('AUDI')\"]");
    private final By SelectModel = By.xpath("//div[@onclick=\"onModelChange('A3')\"]");
    private final By SelectFuelType = By.xpath("//div[@onclick=\"onfuelChange('PETROL')\"]");
    private final By SelectYear = By.xpath("//div[@onclick=\"vehcileYearChange('2008')\"]");
    private final By SelectVariant = By.xpath("//div[@onclick=\"onVariantChange('(8P7) 1.6L TFSI','4547')\"]");
    private final By purchaseOrder = By.xpath("//b[normalize-space()='Purchase Order']");
    private final By savePurchaseOrder = By.id("addPurchaseOrder");
    private final By saveButtonFromPopup = By.xpath("(//input[@value='Save'])[2]");
    private final By commonItemsRadioButton = By.xpath("//input[@id='commonItemradio']");
    private final By addMaterial = By.xpath("//input[@id='additems']");
    private final By shippingAddress = By.xpath("//textarea[@id='txtshippingaddress']");
    private final By billingAddress = By.xpath("//textarea[@id='txtbillingaddress']");
    private final By billingBranch = By.xpath("//select[@id='fromwhDL']");
    private final By shippedTo = By.xpath("//select[@id='textReqionalBrnch']");
    private final By addPurchaseOrderLabel = By.xpath("//h2[@id='addcompany']");
    private final By addPurcaseOrderButton = By.xpath("//input[@id='addStockEntry']");
    private final By polistmanager = By.xpath("//th[normalize-space()='PO List Manager']");
    private final By alternateMaterialBrand = By.xpath("//select[contains(@id, 'matbrand')]");
    private final By alternateMrp = By.xpath("//select[contains(@id, 'mrp')]");
    private final By vendorInvocieNo = By.xpath("  //input[@id='txtVendorInvNo']");
    private final By companyBranch = By.id("companyBranchDL");
    private final By partNumberField = By.xpath("//input[@id='popproductCodeDl']");
    private final By partName = By.id("popproductDL");
    private final By SearchBtn = By.xpath("(//input[@id='btnAddMaterialItem'])[1]");
    private final By SelectVehicle = By.id("vehiclesearch");
    private final By frontBrakePads = By.xpath("(//div[normalize-space()='Front Brake Pads'])[1]");
    private final By receivedquantity = By.name("itemQty");
    private final By receivedquantity2 = By.xpath("(//input[@name='itemQty'])[3]");

    public boolean isPleaseSelectAtleastOnematerialErrorMessageDisplayed() {

        return isDisplayed(plsSelectAtleastOneMaterial);
    }

    public boolean isPleaseUpdateRackNumberErrorMessageDisplayed() {

        return isDisplayed(plsUpdateRackNumber);
    }

    public void clickAddButton() {
        clickOnElement(addButton);

    }

    public boolean isPleaseUpdatePurchaseDiscountErrorMessageDisplayed() {

        return isDisplayed(plsUpdatePurchaseDiscount);
    }

    public void enterPdNumber(String pd) {
        enterTextOnElement(pdNumber, pd);
    }

    public String orderQuantity() {

        return getTextOnElement(orderQuantity);
    }

    public String receivedQuantity() throws InterruptedException {

        return getValueFromTextBox(driver.findElement(receivedQuantity));
    }

    public boolean isMaterialNameDisplayed() {
        waitUntilElementIsDisplayed(materialName);
        return isDisplayed(materialName);
    }

    public void ClickVehicleButton() {
        clickOnElement(SelectVehicle);
    }

    public void clickSearchButtonFromPopUp() {
        clickOnElement(searchButtonFromPopUp);
    }

    public void enterVehicleNumber(String vehiclenumber) {
        enterTextOnElement(vehicleNumberfield, vehiclenumber);
    }

    public void clickVehicleSearchButton() {
        clickOnElement(vehicleSearchButton);
    }

    public void clickViewButton() {
        clickOnElement(viewButton);
    }

    public void clickDeleteButtonInEditPage() {
        clickOnElement(deleteButtoninEditPage);
    }

    public void clickDeleteButton() {
        clickOnElement(deleteButton);
    }

    public void clickUpdateButton() {
        clickOnElement(updateButton);
    }

    public void changeAlternateBrand(String alternateBrand) {
        selectByVisibleText(alternateMaterialBrand, alternateBrand);
    }

    public void changeAlternatMrp(int alternatemrp) {
        selectFromDropDownByIndex(alternateMrp, alternatemrp);
    }

    public void enterOrderQuantity(String quantity) {
        enterTextOnElementWithoutClear(textOrderQuantity, quantity);
    }

    public void editQuantity(String quantity)
    {
        enterTextOnElementWithoutClear(this.quantity, quantity);
    }

    public void editQuantitywithClear(String quantity)
    {
        enterTextOnElement(this.quantity, quantity);
    }


    public void clickDonwloadCsvButton() {
        clickOnElement(downloadCsvButton);
    }

    public void enterVendorInvoiceNumber() throws InterruptedException {

        try {
            if (driver.findElement(vendorReqErrorMessage).isDisplayed()) {
                int randomnumber = generateRandomNumber();
                enterTextOnElementUsingJS(vendorInvocieNo, String.valueOf(randomnumber));
                Thread.sleep(1000);
                ConfigLoader cd = new ConfigLoader();
                cd.setProperty("polistmanager.usedVendorInvoiceNumber", String.valueOf(randomnumber));

            }
        } catch (Exception e) {
        }
    }

    public void verifyAllDetails() {

        switchToWindowHandle();
        String items = driver.findElement(By.id("txtsubTotalAmtPrint")).getText();
        Assert.assertNotNull(items);
    }

    public void clickPrintButton() {
        clickOnElement(printButton);
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);

            }
        }
    }

    public void selectVehicleDetails() {
        clickOnElement(SelectBrand);
        clickOnElement(SelectModel);
        clickOnElement(SelectFuelType);
        clickOnElement(SelectYear);
        clickOnElement(SelectVariant);
    }

    public void enterRackNumberinAddStock() throws InterruptedException, AWTException, AWTException {

        try {
            enterTextOnElementUsingActions(rackNumberAddStock, "R");
            if (driver.findElement(plsUpdateRackNumber).isDisplayed()) {
                enterTextOnElementUsingActions(rackNumberAddStock, "R");
                Thread.sleep(1000);

            }
        } catch (Exception e) {

        }
    }

    public void clickSaveInStockEntryPage() {

        waitUntilElementIsDisplayed(saveButton);
        clickOnElement(saveButton);
    }

    public void clickSaveButton() throws InterruptedException {
        clickOnElement(saveButton);
        try {
            if (driver.findElement(plsUpdateRackNumber).isDisplayed()) {
                enterTextOnElementUsingActions(rackNumber, "R");
                Thread.sleep(1000);

            }

        } catch (Exception e) {

        } finally {
            enterVendorInvoiceNumber();
            clickOnElement(saveButton);
        }
    }

    public void enterAlreadyUsedInvoiceNumber(String alreadyUsedInvoicenumber) throws InterruptedException {
        clickOnElement(saveButton);
        try {
            if (driver.findElement(errorMessage).isDisplayed()) {
                enterTextOnElementUsingActions(rackNumber, "R");
                Thread.sleep(1000);

            }

        } catch (Exception e) {

        } finally {
            enterTextOnElement(vendorInvocieNo, alreadyUsedInvoicenumber);
            clickOnElement(saveButton);
        }
    }

    public void clickEditButton() {
        clickOnElement(editButton);
    }

    public void enterInvoiceNo() {
        enterTextOnElement(invoiceNo, new DeliveryChallanAPI().deliveryChallan().get("invoicenum"));
    }

    public String getErrormessagetxt() {

        return getTextOnElement(errorMessage);
    }

    public boolean isPleaseSelectVendorErrorMessageDisplayed() {

        return isDisplayed(errorMessage);
    }

    public boolean isReceivedqtyshouldnotbemorethanorderqtyDisplayed() {

        waitUntilElementIsDisplayed(errorMessage);
        return isDisplayed(errorMessage);
    }

    public boolean isBillingBranchAutoSelected() {

        WebElement dropdownElement = driver.findElement(billingBranch);

        Select dropdown = new Select(dropdownElement);

        WebElement selectedOption = dropdown.getFirstSelectedOption();
        String selectedText = selectedOption.getText();

        if (!selectedText.isEmpty()) {

            return true;
        } else {

            return false;
        }
    }

    public void EnterPartName(String value) {
        enterTextOnElement(partName, value);
        clickElementUsingJS(SearchBtn);
    }

    public void enterPartName(String value) {
        enterTextOnElement(partName, value);

    }

    public void clickCategory() {
        try {
            clickOnElement(frontBrakePads);
            clickOnElement(category1);
            clickOnElement(category2);
            clickOnElement(category3);
        } catch (Exception e) {

        }

    }

    public void clickAddstockButton() {
        clickOnElement(addStock);
    }

    public void clickaddfromthelistButton() {
        clickOnElement(addButton);
    }

    public void enterPD(String pd) {
        enterTextOnElement(updatePD, pd);
    }

    public void clickPartNumberRadioButton() {
        clickOnElement(partNumberRadiobutton);
    }

    public void enterRackNumer(String index) throws InterruptedException, AWTException, AWTException {

        enterTextOnElementUsingActions(rackNumber, index);

    }

    public void clickSavePurchaseOrder() throws InterruptedException {
        Thread.sleep(2000);
        clickOnElement(savePurchaseOrder);
    }

    public void clickAddMaterialButton() {
        clickOnElement(addMaterial);
    }

    public void clickSaveButtonFromPopup() throws InterruptedException {

        WebElement saveButton = driver.findElement(saveButtonFromPopup);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveButton);
        saveButton.click();

    }

    public void clickCommonItemsRadioButton() {
        clickOnElement(commonItemsRadioButton);
    }

    public void clickMaterialTab() {
        clickOnElement(materialTab);
    }

    public void enterShippingAddress(String shippingaddress) {

        enterTextOnElementUsingJS(shippingAddress, shippingaddress);
    }

    public void enterBillingAddress(String billingaddress) throws InterruptedException {

        enterTextOnElementUsingJS(billingAddress, billingaddress);

    }

    public void selectCompanyBranchFromDropdown(int index) {
        selectFromDropDownByIndex(companyBranch, index);
    }

    public void selectShippredToFromDropdown(int index) {
        selectFromDropDownByIndex(shippedTo, index);
    }

    public void enterPartNumber(String partnumber) {
        enterTextOnElement(partNumberField, partnumber);
    }

    public void enterReceivedQuantity(String receivedQuantity) throws InterruptedException {

        enterTextOnElement(receivedquantity, receivedQuantity);
        try {

            enterTextOnElement(receivedquantity2, receivedQuantity);
        } catch (Exception e) {

        }

    }

    public void selectBillingBranchFromDropdown(int index) {
        selectFromDropDownByIndex(billingBranch, index);
    }

    public void clickAddPurchaseOrderButton() {
        clickOnElement(addPurcaseOrderButton);
    }

    public boolean isAddPurchaseOrderLabelDisplayed() {
        return isElementDisplayed(addPurchaseOrderLabel);
    }

    public void clicKPolistManager() {
        clickElementUsingJS(purchaseOrder);
        clickElementUsingJS(polistmanager);
    }

    public PolistManagerPage(WebDriver driver) {
        super(driver);
    }

    public void enterVendor(String vendorname) throws InterruptedException, AWTException {

        enterTextOnElementUsingJS(vendor, vendorname);

    }

    public void clickSearchButton() {

        clickOnElement(searchButton);
    }

    public void enterMoreThanOrderedQuantity() throws InterruptedException {

        String receivedQuantity = getTextOnElement(orderQuantity);
        int increasedQuantity = Integer.parseInt(receivedQuantity) + 1;
        enterTextOnElement(receivedquantity, String.valueOf(increasedQuantity));
    }

    public void enterQuantity(String quantity) {
        enterTextOnElementWithoutClear(enterQuantity, quantity);

    }

    public String getEnteredVehicleNumberText() {
        return getEnteredTextFromInputField(vehicleNumberfield);
    }

    public String getEnteredPartNameText() {
        return getEnteredTextFromInputField(partName);
    }

    public String getEnteredInvalidPartNumberText()
    {
        return getEnteredTextFromInputField(partNumberField);
    }

    public void entermaxQuantity(String quantity) throws InterruptedException {
        enterTextOnElementWithoutClear(enterQuantity, quantity);

    }

    public String getEnteredQuantity() {

        return getEnteredTextFromInputField(enterQuantity);
    }
}
