package pages.Purchase;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;
import scenarios.stepDefinitions.Purchase.GRN_Step;

import java.util.List;
import java.util.Set;

public class GRNPage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By purchase_dropdown = By.id("ui-id-12");
    private final By grnClick = By.id("menubarrow_ktest/webapp_kb/templates/inventory/grninq.html");
    private final By CompanyBranch = By.xpath("//select[@id='companyBranchDL']");
    private final By Search = By.id("search-material");
    private final By GRNnumber = By.id("grnNo");
    private final By GrnNumber = By.xpath("(//table[@id='myTable']/tbody/tr/td[2])[1]");
    private final By Vendor = By.id("vendorDL");
    private final By Random = By.id("myInput");
    private final By savebutton = By.xpath(
            "//body[1]/div[3]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[2]/td[9]/table[1]/tbody[1]/tr[1]/td[3]/input[1]");
    private final By printicon = By.xpath(
            "//body[1]/div[3]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[5]/td[9]/table[1]/tbody[1]/tr[1]/td[1]/i[1]");
    private final By VendorInvoice = By.xpath(
            "//body[1]/div[3]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[2]/td[9]/table[1]/tbody[1]/tr[1]/td[2]/input[1]");
    private final By VendorInvoice_Save = By.xpath(
            "//body[1]/div[1]/div[3]/div[1]/form[1]/table[2]/tbody[1]/tr[2]/td[6]/table[1]/tbody[1]/tr[1]/td[2]/input[1]");
    private final String VendorInvoiceList = "//b[text()='%s']";
    private final By Search_Textfield = By.id("myInput");
    private final By GRNPRINT = By.xpath("//b[normalize-space()='GRN PRINT']");
    private final By InvoiceText = By.xpath(("(//label[contains(text(),'Invoice No:')])[1]"));

    public GRNPage(WebDriver driver) {
        super(driver);
    }

    public void hamburgerIcon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(purchase_dropdown);
    }

    public void grnInquiryClick() {
        clickElementUsingJS(grnClick);
    }

    public void enterMandatoryDetails(String Company_Branch) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        waitFor();
        clickOnElement(Search);
    }

    public void grnDetails(String Company_Branch) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        clickOnElement(Search);
        enterTextOnElement(GRNnumber, getTextOnElement(GrnNumber));

        waitFor();
        clickOnElement(Search);
    }

    public void vendorName(String Company_Branch, String vendor_name) throws InterruptedException {
        selectFromDropDown(CompanyBranch, Company_Branch);
        enterTextOnElement(Vendor, vendor_name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
        clickOnElement(Search);
    }

    public void searchTextfield(String random) {
        enterTextOnElement(Random, random);
    }

    public void saveClick() throws InterruptedException {
        clickOnElement(savebutton);
        Thread.sleep(30000);
    }

    public void printClick() {
        clickOnElement(printicon);
    }

    public void vendorInvoiceButton() {
        clickOnElement(VendorInvoice);
    }

    public void vendorInvoiceSavebutton() {
        clickOnElement(VendorInvoice_Save);
    }

    public void enterSearchField(String Search_textfield) {
        enterTextOnElement(Search_Textfield, Search_textfield);
    }

    public boolean verifyVendorInvoiceNumber() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(VendorInvoiceList, GRN_Step.invoicenum)));
        List<WebElement> data = driver.findElements(By.xpath(dynamicLocators(VendorInvoiceList, GRN_Step.invoicenum)));
        for (WebElement element : data) {
            if (element.getText().equals(GRN_Step.invoicenum)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

    public boolean printVerify() {
        boolean result = false;
        String handle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String window : handles) {
            if (!handle.equals(window)) {
                driver.switchTo().window(window);
            }
        }

        if (isElementDisplayed(GRNPRINT)) {
            driver.close();
            driver.switchTo().window(handle);

            result = true;
        }
        return result;
    }

    public boolean InvoiceText() {
        return isElementDisplayed(InvoiceText);
    }
}
