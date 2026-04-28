package pages.Purchase;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;
import scenarios.stepDefinitions.GSTFilingUpdate.GSTFilingUpdateStepDef;
import scenarios.stepDefinitions.Purchase.InvoiceList_step;

import java.util.List;
import java.util.Set;

public class NewDebitPage extends BasePage {

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By purchase_dropdown = By.xpath("//b[normalize-space()='Purchase']");
    private final By Create_Debit_note = By.xpath("//th[normalize-space()='Create Debit Note']");
    private final By CompanyBranch = By.id("companyBranchDL");
    private final By Search = By.id("search");
    private final By Search_Textfield = By.id("myInput");
    private final String DebitNoteButton = "//td[.='%s']/following-sibling::td[5]//input[@id='creditnote']";
    private final By SaveDebitButton = By.xpath("//input[@id='createBtn']");
    private final By DebitNoteEnquiry = By.xpath("//th[normalize-space()='Debit Note Enquiry']");
    private final By Vendor = By.id("vendorDL");
    private final By Vendor_invoice_number = By.xpath("(//input[@id='vendorNum'])[1]");
    private final By VendorInvoiceNumber = By.xpath("//table[@id='myTable']/tbody/tr/td[2]");
    private final By Debitnote_Number = By.id("debitnoteNum");
    private final By DebitnoteNumber = By.xpath("//table[@id='myTable']/tbody/tr/td[3]");
    private final String ViewButton = "//td[.='%s']/following-sibling::td[6]//i";
    private final By PrintButton = By.id("printInvoice");
    private final By CancelInvoice = By.id("cancelInvoice");
    private final By CancelComment = By.id("txtCancelComments");
    private final By SaveCancelInvoice = By.id("txtOrderReasonStatus");
    private final String Editclick = "//td[.='%s']/following-sibling::td[5]//i";
    private final By MaterialTypeEdit = By.xpath("//select[@value='OEM']");
    private final By EditSave = By.id("saveButton");
    private final By Invoice_status = By.xpath("//input[@id='myInput']");
    // private final By
    // DebitNoteNumber=By.xpath("//table[@id='myTable']/tbody/tr[position()=first()]/td[3]");
    private final By DebitNoteNumber = By.xpath("//td[normalize-space()='%s']");
    private final String VendorInvoiceList = "//td[text()='%s']";
    private final By DebitPrintVerify = By.xpath("//b[normalize-space()='DEBIT NOTE']");
    private final By DeleteDebitLineItem = By.id("delete-menuItem");
    private final String DebitNOteNumberDisplayed = "//td[normalize-space()='%s']";
    private final By DebitNoteText = By.xpath("//h4[normalize-space()='DEBIT NOTE']");
    private final By creditNumberField=By.xpath("//input[@testid='vendorCreditTid']");
    private final By debitNumberField=By.xpath("//input[@testid='debitnoteNumberTid']");
    private final String length="maxlength";
    private final By taxableField=By.xpath("//input[@testid='itemtaxableDataTid']");
    private final By pdField=By.xpath("//input[@testid='itemDiscountDataTid']");
    public NewDebitPage(WebDriver driver) {
        super(driver);
    }

    public void hamburgerIcon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(purchase_dropdown);
    }

    public void clickCreateDebitNote() {
        waitFor();
        clickOnElement(Create_Debit_note);
    }

    public void enterMandatoryDetails(String Company_Branch) throws InterruptedException {
        selectFromDropDown(CompanyBranch, Company_Branch);
        clickOnElement(Search);
    }

    public void enterSearchField(String Search_textfield) {
        enterTextOnElement(Search_Textfield, Search_textfield);

    }

    public void clickDebitnote(String vInvoiceNumber) {
        String dbCreate = dynamicLocators(DebitNoteButton, vInvoiceNumber);
        clickOnElement(By.xpath(dbCreate));

    }

    public void saveButtonclick() throws InterruptedException {
        clickOnElement(SaveDebitButton);
        Thread.sleep(5000);

    }

    public boolean handleAlert(String alert_message) throws InterruptedException {
        Thread.sleep(5000);
        return verifyAlertMessage(alert_message);

    }

    public void hamburgerIcon1() {
        clickElementUsingJS(DebitNoteEnquiry);
    }

    public void vendorName(String Company_Branch, String vendor) throws InterruptedException {
        selectFromDropDown(CompanyBranch, Company_Branch);
        enterTextOnElement(Vendor, vendor);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
        clickOnElement(Search);
    }

    public void vendorInvoiceNumber(String Company_Branch) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        clickOnElement(Search);
        waitFor();
        enterTextOnElement(Vendor_invoice_number, getTextOnElement(VendorInvoiceNumber));
        waitFor();
        clickOnElement(Search);

    }

    public void debitnoteNumber(String Company_Branch) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        clickOnElement(Search);
        waitFor();
        enterTextOnElement(Debitnote_Number, getTextOnElement(DebitnoteNumber));
        waitFor();
        clickOnElement(Search);
    }

    public void viewButton(String vNumber) {
        String view = dynamicLocators(ViewButton, vNumber);
        clickOnElement(By.xpath(view));
    }

    public void printButton() {
        clickOnElement(PrintButton);
    }

    public void cancelInvoice() {
        clickOnElement(CancelInvoice);
    }

    public void cancelComment(String cancelcomment) {
        enterTextOnElement(CancelComment, cancelcomment);
        clickOnElement(SaveCancelInvoice);

    }

    public boolean cancelInvoiceAlert(String alert_message) throws InterruptedException {

        return verifyAlertMessage(alert_message);
    }

    public void editclick(String vNumber) {
        String edit = dynamicLocators(Editclick, vNumber);
        clickOnElement(By.xpath(edit));
    }

    public void editMaterial(String MaterialEdit) {
        selectFromDropDown(MaterialTypeEdit, MaterialEdit);
        clickOnElement(EditSave);

    }

    public void clickOnSaveBtn() {
        clickOnElement(EditSave);
    }

    public boolean editDebitNoteAlertMessage(String Alert_Message) throws InterruptedException {
        return verifyAlertMessage(Alert_Message);
    }

    public void searchTextfield(String Invoicestatus) {
        enterTextOnElement(Invoice_status, Invoicestatus);
    }

    public void DebitNoteNumberPrint() {
        getTextOnElement(DebitNoteNumber);
    }

    public boolean DebitNoteNumberDisplayed(String debitNoteNumber) {
        String number = dynamicLocators(DebitNOteNumberDisplayed, debitNoteNumber);
        return isElementDisplayed(By.xpath(number));

    }

    public boolean DebitNoteText() {
        return isElementDisplayed(DebitNoteText);
    }

    public boolean verifyVendorInvoiceNumber() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(VendorInvoiceList, GSTFilingUpdateStepDef.Invoicenum)));
        List<WebElement> data = driver
                .findElements(By.xpath(dynamicLocators(VendorInvoiceList, GSTFilingUpdateStepDef.Invoicenum)));
        for (WebElement element : data) {
            if (element.getText().equals(GSTFilingUpdateStepDef.Invoicenum)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

    public boolean verifyVendorInvoiceNumberDiffBranch() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(VendorInvoiceList, InvoiceList_step.invoicenum)));
        List<WebElement> data = driver
                .findElements(By.xpath(dynamicLocators(VendorInvoiceList, InvoiceList_step.invoicenum)));
        for (WebElement element : data) {
            if (element.getText().equals(InvoiceList_step.invoicenum)) {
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

        if (isElementDisplayed(DebitPrintVerify)) {
            driver.close();
            driver.switchTo().window(handle);

            result = true;
        }
        return result;
    }

    public void DeleteDebitLineItem() {
        clickOnElement(DeleteDebitLineItem);
    }

    public void verifyDeleteLineitem(String Alert_Message) throws InterruptedException {
        verifyAlertMessage(Alert_Message);
    }

    public void enterValurIntoCreditNumberField(String number)
    {
        enterTextOnElement(creditNumberField,number);
    }
    public void enterValurIntoDebitNumberField(String number)
    {
        enterTextOnElement(debitNumberField,number);
    }

    public String getTextFromCreditNumberField()
    {
        String text = getEnteredTextFromInputField(creditNumberField);
        return text;
    }
    public String getTextFromDebitNumberField()
    {
        String text = getEnteredTextFromInputField(debitNumberField);
        return text;
    }
    public String getMaxLengthOfCreditNoteNumberField()
    {
        String max = getAttributeValue(creditNumberField, length);
        return max;
    }
    public String getMaxLengthOfDebitNoteNumberField()
    {
        String max = getAttributeValue(debitNumberField, length);
        return max;
    }

    public void enterValurIntoTaxableField(String number)
    {
        clearTextFromElement(taxableField);
        verifyAlertMessage("Taxable Price can not be empty or zero.");
        enterTextOnElementWithoutClear(taxableField,number);
    }
    public void enterValurIntoPdField(String pd)
    {
        Actions actions = new Actions(driver);
        clearTextFromElement(pdField);
        actions.click(driver.findElement(pdField)).perform();
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();
        enterTextOnElementWithoutClear(pdField, pd);
        waitFor();
    }

    public String getTextFromTaxableField()
    {
        String text = getEnteredTextFromInputField(taxableField);
        return text;
    }
    public String getTextFromPdField()
    {
        String text = getEnteredTextFromInputField(pdField);
        return text;
    }
    public String getMaxLengthOfTaxableField()
    {
        String max = getAttributeValue(taxableField, length);
        return max;
    }


}