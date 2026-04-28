package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import utilities.ConfigLoader;

import java.awt.*;
import java.io.IOException;
import java.time.Duration;

public class IntraBranchStockEntryPage extends BasePage {
    private final By totalPrice = By.name("Total");
    private final By pdNumber = By.name("discount");
    private final By pdNumber2 = By.xpath("(//input[@name='discount'])[2]");
    private final By rackNumbertext = By.xpath("//th[normalize-space()='Rack Number']");
    private final By receivedquantity = By.name("itemQty");
    private final By receivedquantity2 = By.xpath("(//input[@name='itemQty'])[3]");
    private final By intraBranchStockEntry = By.xpath("//th[normalize-space()='Intra Branch Stock Entry & DC']");
    private final By companyBranch = By.id("companyBranchDL");
    private final By invoiceNumber = By.id("txtInvoiceNumber");
    private final By searchButton = By.id("search");
    private final By vendor = By.id("vendorDL");
    private final By saveButton = By.xpath("//input[@id='saveButton']");
    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By racknum = By.xpath("(//input[contains(@id,'racknum')])[1]");
    private final By packagerackNum = By.xpath("(//input[contains(@id,'racknum')])[2]");
    private final By errorMessage = By.id("msgtxt");
    private final By RackNumber=By.id("rackSelected");
    public static String num;

    public IntraBranchStockEntryPage(WebDriver driver) {
        super(driver);
    }

    public void enterInvoiceNumber(String invoicenumber) throws IOException {
        enterTextOnElement(invoiceNumber, invoicenumber);
    }

    public void enterInvoiceNumber() throws IOException {

        ConfigLoader cd = new ConfigLoader();
        cd.setProperty("IntraBranchStockEntryPage.usedVendorInvoiceNumber", String.valueOf(num));
    }

    public void enterAlreadyUsedInvoiceNumber(String alreadyUsedNumber) {

        enterTextOnElement(invoiceNumber, alreadyUsedNumber);
    }

    public String getTotalprice() {

        return getValueFromTextBoxUsingJs(totalPrice);

    }

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void enterReceivedQuantity(String receivedQuantity) throws InterruptedException {

        waitForElementToBeClickabe(receivedquantity);
        enterTextOnElement(receivedquantity, receivedQuantity);
        try {

            enterTextOnElement(receivedquantity2, receivedQuantity);
        } catch (Exception e) {

        }

    }

    public void enterPdNumber(String pd) {
        enterTextOnElement(pdNumber, pd);
        try {
            enterTextOnElement(pdNumber2, pd);
        } catch (Exception e) {

        }
    }

    public boolean iserrorMessageDisplayed() {

        return isDisplayed(errorMessage);
    }

    public void enterRackNum(String rackNumber) throws InterruptedException, AWTException {
        scrollToElement(rackNumbertext);
        enterTextOnElementUsingActions(racknum, rackNumber);
        try {

            enterTextOnElementUsingActions(packagerackNum, rackNumber);
        } catch (Exception e) {

        }

    }

    public String getInvoiceNumberValue() {
        return getValueFromTextBox(driver.findElement(invoiceNumber));
    }

    public void clickIntraBranchStockEntry() {
        clickMaterialManagement();
        clickElementUsingJS(intraBranchStockEntry);
    }

    public void clickSaveButton() {
        moveToElementAndClick(saveButton);

    }

    public void clickSearchButton() throws InterruptedException {

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(3000));
        try {
            clickOnElement(searchButton);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(searchButton));
                    if (isDisplayed(searchButton)) {
                        clickOnElement(searchButton);
                    }
                } catch (Exception e) {

                }
            }

        }

    }

    public void enterVendor(String vendorname) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vendor, vendorname);
    }

    public void selectCompanyBranchFromDropdown(int index) {
        selectFromDropDownByIndex(companyBranch, index);
    }

    public void invdt(String inv_num, String intven,String racknum ) {
        enterTextOnElement(invoiceNumber,inv_num);
        enterTextOnElement(vendor,intven);
        enterTextOnElement(RackNumber,racknum);
    }
    public String getinvnumber() {
        return getEnteredTextFromInputField(invoiceNumber);
    }
    public String getvend() {
        return getEnteredTextFromInputField(vendor);
    }
    public String getrecnum() {
        return getEnteredTextFromInputField(RackNumber);
    }

}