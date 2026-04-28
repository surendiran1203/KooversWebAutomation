package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

import java.awt.*;

public class StockEntryPage extends BasePage {
    private final By companyBranch = By.id("companyBranchDL");
    private final By racknumber = By.xpath("//input[@id='racknum_1']");
    private final By enterDiscount = By.xpath("(//input[@name='dis'])[2]");
    private final By addItemButton = By.xpath("//input[@id='addItem']");
    private final By vendor = By.id("vendorDL");
    private final By saveButton = By.xpath("//input[@id='saveBtn']");
    private final By grnPrintButton = By.xpath("//input[@value='GRN Print']");
    private final By editStockEntryLabel = By.xpath("//h2[normalize-space()='Edit Stock Entry']");
    private final By editIcon = By.xpath("(//td[@class='tablealign'])[1]");
    private final By vendorInvoiceNumber = By.id("vendorNum");
    private final By invoiceNumber = By.xpath("//*[@id=\"myTable\"]/tbody/tr[2]/td[2]");
    private final By searchButton = By.id("search-material");
    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By stockEnquiryLabel = By.xpath("//h2[normalize-space()='Stock Inquiry']");
    private final By stockEntry = By.xpath("//th[normalize-space()='Stock Entry']");
    private final By grnNumber = By.xpath("(//b[contains(text(),'GRN NUMBER:')])[1]");
    private final By grnNumberField = By.xpath("//input[@id='grnNo']");
    private final By vendorfeild=By.xpath("//input[@id='vendorDL']");
    private final By Vendorinvnofeild=By.xpath("//input[@id='vendorNum']");
    private final By EditGRN=By.xpath("(//td[@class='tablealign'])[1]");
    private final By Received_Qty=By.xpath("(//*[@name='itemQty'])[1]");
    private final By SEMRP=By.xpath("(//*[@name='mrp'])[1]");
    private final By SETax_amt=By.xpath("(//*[@name='Taxablamt'])[1]");
    private final By SE_PD=By.xpath("(//*[@name='dis'])[1]");

    public StockEntryPage(WebDriver driver) {
        super(driver);

    }

    public void enterVendor(String vendorname) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vendor, vendorname);

    }

    public void clickGRNPrintButton() throws InterruptedException {
        clickOnElement(grnPrintButton);
        Thread.sleep(2000);
        closeWindowHandle();

    }

    public void clickSaveButton() throws InterruptedException {
        clickOnElement(saveButton);
        waitFor();

    }

    public void selectCompanyBranchFromDropdown(int index) {
        clickOnElement(companyBranch);
        waitFor();
        selectFromDropDownByIndex(companyBranch, index);

    }

    public void clickSearchButton() throws InterruptedException {
        waitForElementToBeClickabe(searchButton);
        clickOnElement(searchButton);

    }

    public void clickEditButton() throws InterruptedException {
        clickOnElement(editIcon);

    }

    public boolean isInvoiceExists() {
        waitUntilElementIsDisplayed(invoiceNumber);
        return isElementDisplayed(invoiceNumber);
    }

    public boolean isGRNExists() {
        return isElementDisplayed(grnNumber);
    }

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void clickStockEntry() throws InterruptedException, AWTException {
        clickMaterialManagement();
        clickElementUsingJS(stockEntry);
    }

    public boolean isEditStockEnquiryLabelDisplayed() {
        return isElementDisplayed(editStockEntryLabel);

    }

    public boolean isStockEnquiryLabelDisplayed() {
        return isElementDisplayed(stockEnquiryLabel);

    }

    public void enterGrnNumber(String grnNumber) {

        enterTextOnElement(grnNumberField, grnNumber);
        waitFor();

    }

    public void enterInvoiceNumber() {

        String invoiceNo = getTextOnElement(invoiceNumber);
        enterTextOnElement(vendorInvoiceNumber, invoiceNo);

    }

    public void clickAddItemButton() {
        clickOnElement(addItemButton);
    }

    public void enterPurchaseDiscount(String discount) {
        enterTextOnElement(enterDiscount, discount);
    }

    public void enterRackNumber(String rackNumber) throws InterruptedException, AWTException {

        enterTextOnElementUsingActions(racknumber, rackNumber);
    }
    public void invaliddetails(String SMRP, String SVend,String Sven_invoice) {
        enterTextOnElement(grnNumberField,SMRP);
        enterTextOnElement(vendorfeild,SVend);
        enterTextOnElement(Vendorinvnofeild,Sven_invoice);
    }
    public String getinvgrnnum() {
        return getEnteredTextFromInputField(grnNumber);
    }
    public String getinvven() {
        return getEnteredTextFromInputField(vendorfeild);
    }
    public String getveninvno(){return getEnteredTextFromInputField(Vendorinvnofeild);}

}
