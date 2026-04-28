package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class DamagedStockPage extends BasePage {

    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By damagedStock = By.xpath("//th[normalize-space()='Damaged Stock']");
    private final By companyBranch = By.id("companyBranchDL");
    private final By partCodetxtField = By.xpath("//input[@id='productCodeDl']");
    private final By searchBypart = By.xpath("//input[@value='Search By Part']");
    private final By damagedQty = By.xpath("//input[@class='numberValidation']");
    private final By textArea = By.xpath("//textarea[contains(@id,'txtarea')]");
    private final By updateButton = By.xpath("//input[@value='Update']");

    public DamagedStockPage(WebDriver driver) {
        super(driver);
    }

    public void selectCompanyBranchFromDropdown(int index) {
        selectFromDropDownByIndex(companyBranch, index);
    }

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void clickDamagedStock() {
        clickMaterialManagement();
        clickElementUsingJS(damagedStock);
    }

    public void enterPartNumber(String partNumber) {
        enterTextOnElement(partCodetxtField, partNumber);
    }

    public void clickUpdateButton() {
        clickOnElement(updateButton);
    }

    public void enterComments(String comments) {
        clickOnElement(textArea);
        enterTextOnElement(textArea, comments);
    }

    public void enterDamagedQuantity(String damagedQuantity) {
        enterTextOnElement(damagedQty, damagedQuantity);
    }

    public void clickSearchByPart() {
        clickOnElement(searchBypart);
    }

    public void dmgandcmd(String Dmg_Qty, String cmts) {
        enterTextOnElement(damagedQty,Dmg_Qty);
        enterTextOnElement(textArea,cmts);
    }
    public String getdmg() {
        return getEnteredTextFromInputField(damagedQty);
    }
    public String getcmd() {
        return getEnteredTextFromInputField(textArea);
    }
}
