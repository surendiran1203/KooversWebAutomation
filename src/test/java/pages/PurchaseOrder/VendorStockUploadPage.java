package pages.PurchaseOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import utilities.ConfigLoader;

import java.awt.*;

public class VendorStockUploadPage extends BasePage {
    private final By materialTab = By.xpath("//a[@id='nav-contactsTab-tab']");
    private final By deleteButtoninEditPage = By.xpath("//i[@class='fa fa-times fontdelt']");
    private final By vendorStockUpload = By.xpath("//th[normalize-space()='Vendor Stock Upload']");
    private final By purchaseOrder = By.xpath("//b[normalize-space()='Purchase Order']");
    private final By downloadTemplateButton = By.xpath("//input[@value='Download Template']");
    private final By vendor = By.id("vendorDL");
    private final By uploadButton = By.xpath("//input[@id='Upload']");
    private final By chooseFileButton = By.id("uploadFileSelect");
    private final By saveButton = By.xpath("//input[@id='saveBtn']");
    private final By mrpfield = By.name("txtPrice_1");
    private final By quantityfield = By.name("txtOrderQty_1");
    private final By pd = By.name("txtPd_1");

    public void clickMaterialTab() {
        clickOnElement(materialTab);
    }

    public void clickSaveButton() {
        clickOnElement(saveButton);
    }

    public void chooseFileButton() {

        waitUntilElementIsDisplayed(chooseFileButton);
        driver.findElement(chooseFileButton).sendKeys(
                System.getProperty("user.dir") + new ConfigLoader().getProperty("PURCHASEORDER_VENDORUPLOAD"));
    }

    public void enterVendor(String vendorname) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vendor, vendorname);
    }

    public void clickUploadButton() {
        chooseFileButton();
        clickOnElement(uploadButton);
    }

    public void clickDownloadTemplateButton() {
        clickOnElement(downloadTemplateButton);
    }

    public void clickVendorStockUpload() {
        clickElementUsingJS(purchaseOrder);
        clickElementUsingJS(vendorStockUpload);
    }

    public void clickDeleteButtonInEditPage() {
        clickOnElement(deleteButtoninEditPage);
    }

    public void enterMrp(String mrp) {
        enterTextOnElement(mrpfield, mrp);
    }

    public void enterPd(String pdvalue) {
        enterTextOnElement(pd, pdvalue);
    }


    public void enterQuantity(String quantity) {
        enterTextOnElement(quantityfield, quantity);
    }

    public String verifyInvalidPD()
    {
        return getEnteredTextFromInputField(pd);
    }

    public String verifyInvalidMrp()
    {

        return getEnteredTextFromInputField(mrpfield);
    }

    public String verifyInvalidQuantity()
    {

        return  getEnteredTextFromInputField(quantityfield);

    }

    public VendorStockUploadPage(WebDriver driver) {
        super(driver);
    }
}
