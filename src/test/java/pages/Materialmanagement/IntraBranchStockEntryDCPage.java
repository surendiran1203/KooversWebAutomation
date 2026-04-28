package pages.Materialmanagement;

import api.applicationApi.DeliveryChallanAPI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import pages.BasePage;

public class IntraBranchStockEntryDCPage extends BasePage {

    private final By procuredBy = By.xpath("//select[@id='kEmpName']");
    private final By materialManagement = By.xpath("//b[text()='Material Management']");
    private final By intraBranchStockEntryDC = By.xpath("//th[normalize-space()='Intra Branch Stock Entry (DC)']");
    private final By invoiceNumber = By.id("txtInvoiceNumber");
    private final By searchButton = By.id("search");
    String num;

    public void clickSearchButton() {
        clickOnElement(searchButton);
    }

    public void enterInvoiceNumber(String DeliveryChallanNumber) {
        enterTextOnElement(invoiceNumber, DeliveryChallanNumber);
    }

    public void clickMaterialManagement() {
        clickElementUsingJS(materialManagement);
    }

    public void clickIntraBranchStockEntryDC() {
        clickMaterialManagement();
        clickElementUsingJS(intraBranchStockEntryDC);
    }

    public IntraBranchStockEntryDCPage(WebDriver driver) {
        super(driver);
    }

    public void selectProcuredByFromDropdown() {
        selectFromDropDownByIndex(procuredBy, 1);
    }
}
