package pages.Invoice;

import api.RestResource;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

import java.util.Map;

public class ProformaInvoicePage extends BasePage {

    private final By proformInvoiceButton = By.xpath("//th[text()='Proforma Invoice']");
    private final By proformPageTitle = By.xpath("//h4[text()='PRFORMA INVOICE']");
    private final By customerName = By.xpath("//input[@name=\"customerDL\"]");
    private final By invoiceType = By.xpath("//select[@id=\"invoiceTypeSelect\"]");
    private String cgst = "CGST-SGST";
    private String igst = "IGST";
    private final By newInvoice = By.xpath("//input[@value=\"New Invoice\"]");
    private final By invoiceTypeDropDown = By.xpath("//select[@id=\"invoiceTypeSelect\"]");
    private final By billingBranchDropDown = By.xpath("//select[@id=\"fromwhDL\"]");
    private final By paymentType = By.xpath("//select[@id=\"paymentType\"]");
    private final By transportationMode = By.xpath("//select[@id=\"transportMode\"]");
    private final By proformaInvoiceTitle = By.xpath("//h4[text()='Proforma Invoice']");
    private final By saveButton = By.xpath("//input[@value=\"Save\"]");
    private final By invoiceNumber = By.xpath("//input[@id=\"txtInvId\"]");
    private final By searchTextbox = By.xpath("//input[@id=\"myInput\"]");
    private final String invoiceSearchResult = "//td[text()='%s']";

    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By taxDropDown = By.xpath("//select[contains(@id,'igsttax')]");
    private final By actionButton = By.xpath("//a[contains(text(),'Action')]");
    private final By saveLink = By.xpath("//a[@id=\"saveButton\"]");

    public ProformaInvoicePage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyProformaButton() {
        return isDisplayed(proformInvoiceButton);
    }

    public void clickProformaButton() {
        clickOnElement(proformInvoiceButton);
    }

    public boolean selectCGST_IGSTFromDropDown() {
        boolean result = isDisplayed(invoiceTypeDropDown);
        selectFromDropDown(invoiceTypeDropDown, "CGST-SGST");
        return result;
    }

    public boolean selectIGSTFromDropDown() {
        boolean result = isDisplayed(invoiceTypeDropDown);
        selectFromDropDown(invoiceTypeDropDown, "IGST");
        return result;
    }

    public boolean enterProformaInvoiceDetails_Igst() throws InterruptedException {
        boolean result = false;
        selectFromDropDown(billingBranchDropDown, "KRSV Innovative Auto Solutions Pvt. Ltd");
        selectFromDropDown(paymentType, "COD");
        selectFromDropDown(transportationMode, "AUTO(4-WHEEL)");
        selectFromDropDown(taxDropDown, "5");
        clickOnElement(actionButton);
        clickOnElement(actionButton);
        clickOnElement(saveLink);
        Thread.sleep(1000);
        wait.until(ExpectedConditions.alertIsPresent());
        System.out.println(driver.switchTo().alert().getText());
        if (driver.switchTo().alert().getText().contains("Invoice successfully created.")) {
            driver.switchTo().alert().accept();
            result = true;

        }
        return result;
    }

    public boolean enterProformaInvoiceDetails() throws InterruptedException {
        boolean result = false;
        selectFromDropDown(billingBranchDropDown, "KRSV Innovative Auto Solutions Pvt. Ltd");
        selectFromDropDown(paymentType, "COD");
        selectFromDropDown(transportationMode, "AUTO(4-WHEEL)");

        clickOnElement(saveButton);
        Thread.sleep(1000);
        wait.until(ExpectedConditions.alertIsPresent());
        System.out.println(driver.switchTo().alert().getText());
        if (driver.switchTo().alert().getText().contains("Invoice successfully created.")) {
            driver.switchTo().alert().accept();
            result = true;

        }
        return result;
    }

    public boolean searchInvoiceAndVerifyInvoice() {
        Map<String, String> data = new DbExecutor().fetchProformaInvoiceNumber();
        datePicker(fromDate, new RestResource().dbDateFormatter(data.get("invoiceDate").split(" ")[0]));
        datePicker(toDate, getTodayDate());

        enterTextOnElement(searchTextbox, data.get("invoiceNo").trim());
        clickOnElement(searchButton);
        if (isDisplayed(By.xpath(dynamicLocators(invoiceSearchResult, data.get("invoiceNo").trim())))) {
            return true;
        }
        return false;
    }

    public boolean searchProformaIgstInvoiceAndVerifyInvoice(Scenario scenario) throws InterruptedException {
        Map<String, String> data = new DbExecutor().fetchProformaIgstInvoiceNumber();
        scenario.log("The proforma invoice data is " + data);
        datePicker(fromDate, new RestResource().dbDateFormatter(data.get("invoiceDate").split(" ")[0]));
        datePicker(toDate, getTodayDate());

        clickOnElement(searchButton);
        Thread.sleep(1000);
        enterTextOnElement(searchTextbox, data.get("invoiceNo").trim());
        Thread.sleep(2000);
        if (isDisplayed(By.xpath(dynamicLocators(invoiceSearchResult, data.get("invoiceNo").trim())))) {
            return true;
        }
        return false;
    }
}
