package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

import java.awt.*;

public class RackStockTransferPage extends BasePage {

    private final By transferQuantityErrorMessage = By.xpath("    //label[@id='productTransferQty-error']");
    private final By productTransferErrorMessage = By.xpath("//label[@id='productTransferRack-error']");
    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By rackStockTrasfer = By.xpath("//th[normalize-space()='Rack Stock Transfer']");
    private final By partCodetxtField = By.xpath("//input[@id='productCodeDl']");
    private final By searchBypart = By.xpath("//input[@value='Search By Part']");

    private final By transferItem = By.xpath("//input[@value='Transfer']");
    private final By trasnferRackNumber = By.xpath("//input[@id='productTransferRack']");
    private final By transferQuantity = By.xpath("//input[@id='productTransferQty']");
    private final By saveButton = By.xpath("(//input[@value='Save'])[1]");

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void clickRackStockTransfer() {
        clickMaterialManagement();
        clickElementUsingJS(rackStockTrasfer);
    }

    public boolean iserrorMessageDisplayed() {

        return isDisplayed(productTransferErrorMessage);
    }

    public boolean istransferQuantityErrorMessageDisplayed() {

        return isDisplayed(transferQuantityErrorMessage);
    }

    public void enterPartNumber(String partNumber) {
        enterTextOnElement(partCodetxtField, partNumber);
    }

    public void clickTransferButton() {
        clickOnElement(transferItem);
    }

    public void clickSaveButton() {
        clickOnElement(saveButton);
    }

    public void clickSearchByPart() {
        clickOnElement(searchBypart);
    }

    public void enterRackNumber(String racknumber) throws InterruptedException, AWTException {
        enterTextOnElementUsingActions(trasnferRackNumber, racknumber);
    }

    public void enterTransferQuantity(String quantity) {
        enterTextOnElement(transferQuantity, quantity);
    }

    public RackStockTransferPage(WebDriver driver) {
        super(driver);
    }

    public void prtcode(String ptcd){
        enterTextOnElement(partCodetxtField,ptcd);
    }
    public String getprtcd() {
        return getEnteredTextFromInputField(partCodetxtField);
    }
    public void TrasRacknumandQty(String T_Rack_num,String T_Qty){
        enterTextOnElement(trasnferRackNumber,T_Rack_num);
        enterTextOnElement(transferQuantity,T_Qty);
    }
    public String gettransracknum() {
        return getEnteredTextFromInputField(trasnferRackNumber);
    }
    public String gettransqty() {
        return getEnteredTextFromInputField(transferQuantity);
    }


}
