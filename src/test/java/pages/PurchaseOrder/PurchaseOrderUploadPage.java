package pages.PurchaseOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import utilities.ConfigLoader;

import java.awt.*;

public class PurchaseOrderUploadPage extends BasePage {

    private final By purchaseOrderUpload = By.xpath("//th[normalize-space()='Purchase Order Upload']");
    private final By purchaseOrder = By.xpath("//b[normalize-space()='Purchase Order']");
    private final By downloadTemplateButton = By.xpath("//input[@value='Download Template']");
    private final By vendor = By.id("vendorDL");
    private final By uploadButton = By.xpath("//input[@id='Upload']");
    private final By chooseFileButton = By.id("uploadFileSelect");
    private final By saveButton = By.xpath("//input[@id='addPurchaseOrder']");
    private final By mrpfield = By.name("txtPrice_1");
    private final By quantityfield = By.name("txtOrderQty_1");
    private final By materialTab = By.xpath("//a[@id='nav-contactsTab-tab']");

    public void clickSaveButton() {
        clickOnElement(saveButton);
    }

    public void chooseFileButton() {

        waitUntilElementIsDisplayed(chooseFileButton);
        driver.findElement(chooseFileButton)
                .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("PURCHASEORDER_ORDERUPLOAD"));
    }

    public void clickUploadButton() {
        chooseFileButton();
        clickOnElement(uploadButton);
    }

    public void enterVendor(String vendorname) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(vendor, vendorname);
    }

    public void clickDownloadTemplateButton() {
        clickOnElement(downloadTemplateButton);
    }

    public void clickPurchaseOrderUpload() {
        clickElementUsingJS(purchaseOrder);
        clickElementUsingJS(purchaseOrderUpload);
    }

    public PurchaseOrderUploadPage(WebDriver driver) {
        super(driver);
    }

    public void enterMrp(String mrp) {
        enterTextOnElement(mrpfield, mrp);
    }

    public void enterQuantity(String quantity) {
        enterTextOnElement(quantityfield, quantity);
    }

    public String verifyInvalidMrp()
    {

         return getEnteredTextFromInputField(mrpfield);
    }

    public String verifyInvalidQuantity()
    {

       return  getEnteredTextFromInputField(quantityfield);

    }

    public void clickMaterialTab()
    {
        clickOnElement(materialTab);
    }
}
