package pages.Materialmanagement;

import api.applicationApi.InvoiceApi;
import api.applicationApi.StockEntryByPartCodeAPI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;

import java.awt.*;
import java.util.List;
import java.time.Duration;

import static utilities.Helper.generateRandomInvoiceNumber;

public class StockEntryByPartCodePage extends BasePage {

    private String grnNumber = null;
    private String invoiceNumber;
    private final By downloadTemplate = By.xpath("//input[@value='Download Template']");
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By stockEntryByPartCode = By.xpath("//th[normalize-space()='Stock Entry By Partcode']");
    private final By addItemButton = By.xpath("//input[@value='Add Item']");
    private final By commonItemsRadioButton = By.xpath("//input[@id='commonItemradio']");
    private final By addButton = By.xpath("(//input[@value='Add'])[1]");
    private final By enterQuantity = By.xpath("//input[contains(@id,'txtitemQty')]");
    private final By saveButtonFromPopup = By.xpath("//input[@onclick='addSelectedItem()']");
    private final By wareHouse = By.xpath("//select[@id='fromwhDL']");
    private final By procuredBy = By.xpath("//select[@id='kEmpName']");
    private final By vendor = By.id("vendorDL");
    private final By errorMessage = By.id("msgtxt");
    private final By deleteItem = By.xpath("//i[@id='delete-item']");
    private final By productBrand = By.xpath("//select[@id='matbrand-0']");
    private final By invoiceNO = By.xpath("//input[@id='invoice']");
    private final By pdNumber = By.name("discount");
    private final By rackNumbertext = By.xpath("//th[normalize-space()='Rack Number']");
    private final By rackNumberField = By.id("racknum_0");
    private final By saveButton = By.xpath("//input[@id='saveButton']");
    private final By actualInvoiceNo = By.tagName("td");
    private final By carSparesRadioButton = By.xpath("//label[@id='carsparelable']");
    private final By vehicleDetails = By.xpath("//input[@id='vehicleDetailsDl']");
    private final By materialName = By.xpath("//input[@id='popproductDL']");
    private final By searchItemButton = By.id("btnAddMaterialItem");
    private final By partNumberRadioButton = By.xpath("//input[@id='partcoderadio']");
    private final By partNumberField = By.xpath("//input[@id='popproductCodeDl']");
    private final By searchPartButton = By.xpath("//span[@class='searchmobilebutton']");
    private final By uploadButton = By.xpath("//input[@id='Upload']");

    public StockEntryByPartCodePage(WebDriver driver) {

        super(driver);
        this.invoiceNumber = generateRandomInvoiceNumber();

    }

    public void Hamburger_icon() throws InterruptedException, AWTException {

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(3000));
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(stockEntryByPartCode));
                    if (isDisplayed(stockEntryByPartCode)) {
                        break;
                    }
                } catch (Exception e) {
                    clickElementUsingJS(icon);
                }
            }
        }

    }

    public void clickDeleteButton() {
        clickOnElement(deleteItem);
    }

    public boolean isPleaseUpdateQuantityMessageDisplayed() {

        return isDisplayed(errorMessage);
    }

    public void clicksearchPartButton() {
        clickOnElement(searchPartButton);
    }

    public void enterPartNumber(String partnumber) {
        enterTextOnElement(partNumberField, partnumber);
    }

    public void clickCarsSparesRadioButton() {
        clickOnElement(carSparesRadioButton);
    }

    public void clickUploadButton() throws InterruptedException {
        clickOnElement(uploadButton);
        Thread.sleep(3000);
    }

    public void clickDownloadTemplateButton() {
        clickOnElement(downloadTemplate);
    }

    public void clickPartNumberRadioButton() {
        clickOnElement(partNumberRadioButton);
    }

    public void clickCommonItemsRadioButton() {
        clickOnElement(commonItemsRadioButton);
    }

    public void clickSearchButton() {
        clickOnElement(searchItemButton);
    }

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void clickStockEntryByPartCode() {
        clickMaterialManagement();
        clickElementUsingJS(stockEntryByPartCode);
    }

    public void clickAddItem() {
        clickOnElement(addItemButton);
    }

    public void clickAddButton() {
        clickOnElement(addButton);

    }

    public void enterQuantity(String quantity) {
        // enterTextOnElement(enterQuantity, quantity);

    }

    public void clickSaveButtonFromPopup() {
        clickOnElement(saveButtonFromPopup);
    }

    public void selectWareHouseFromDropdown() {
        selectFromDropDownByIndex(wareHouse, 1);
    }

    public void selectProcuredByFromDropdown() {
        selectFromDropDownByIndex(procuredBy, 1);
    }

    public void enterVendor(String vendorName) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vendor, vendorName);
    }

    public void selectProductBrand() throws InterruptedException, AWTException {
        selectFromDropDownByIndex(productBrand, 1);
    }

    public void enterInvoiceNumber() {

        enterTextOnElement(invoiceNO, invoiceNumber);
    }

    public void enterPdNumber(String pd) {
        enterTextOnElement(pdNumber, pd);
    }

    public void enterRackNumer(String racknumber) throws InterruptedException, AWTException {

        scrollToElement(rackNumbertext);
        enterTextOnElementUsingActions(rackNumberField, racknumber);
    }

    public void enterVehicleDetails(String VehicleDetails) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vehicleDetails, VehicleDetails);
    }

    public void clickSaveButton() {
        clickOnElement(saveButton);
    }

    public void enterMaterial(String material) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(materialName, material);
    }

    public boolean verifyifInvoiceexists() {

        return verifyIfTextExists(actualInvoiceNo, invoiceNumber);
    }

}
