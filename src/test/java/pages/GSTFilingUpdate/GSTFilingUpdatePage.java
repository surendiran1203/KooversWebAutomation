package pages.GSTFilingUpdate;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import pages.BasePage;
import utilities.ConfigLoader;

import java.time.Duration;
import java.util.ArrayList;

public class GSTFilingUpdatePage extends BasePage {

    private final By userNameTextBox = By.xpath("//input[@id='txtLoginId']");
    private final By passwordTextBox = By.id("txtLgPassword");
    private final By txtCode = By.id("txtCode");
    private final By loginButton = By.id("btnSubmit");
    private final By gtsFilingUpdateMdl = By.xpath("//b[.='GST Filling Update']");
    private final By gtsFilingUpdateStatusMdl = By.xpath("//th[.='Update GST Filling Status']");
    private final By fromDate = By.xpath("//input[@id='searchDateFrom']");
    private final By toDate = By.xpath("//input[@id='searchDateTo']");
    private final By companyBranch = By.xpath("//select[@id='companyBranchDL']");
    private final By sltype = By.xpath("//select[@id='sltype']");
    private final By searchinvNo = By.xpath("//input[@id='searchinvNo']");
    private final By searchgrnNo = By.xpath("//input[@id='searchgrnNo']");
    private final By updateFileButton = By.xpath("//input[@id='updateFilledStatus']");
    private final By grnEditBtn = By.xpath("//i[@id='update-material']");
    private final By grnNumber = By.xpath("//input[@id='grnNo']");
    private final By vNumber = By.xpath("//input[@id='vendorNum']");
    private final By searchButton = By.xpath("//input[@id='search-material']");
    private final By searchButtonPurchaseInInvoiceList = By.xpath("//input[@id='search']");
    private final By editButtonPurchaseInvoiceList = By
            .xpath("(//i[contains(@class, 'fa-pencil') and contains(@class, 'fontpenc')])[1]");
    private final By deleteInPurchaseInvoiceLitButton = By.xpath("//i[@id='delete-menuItem']");
    private String viewIcon = "//td[.='%s']/following-sibling::td[8]";
    private String viewInvoiceIcon = "//td[.='%s']/following-sibling::td[9]";
    private final By updateButton = By.xpath("(//input[@value='Update'])[1]");
    private final By sleReturnType = By.xpath("//select[@id='returnType']");
    private final By rQty = By.xpath("//input[@id='returnItemQty']");
    private final By rackNo = By.xpath("//select[@id='racknumber']");
    private final By comment = By.xpath("//textarea[@id='txtReturnComments']");
    private final By saveBtn = By.xpath("//input[@id='txtinvoiceItemReturn']");
    private final By InvoiceNum = By.xpath("//input[@id='InvoiceNum']");
    private final String checkAll = "//b[contains(.,'%S')]/../../../../../preceding-sibling::td[1]//input[@type='checkbox']";
    private final String approveBtn = "//b[contains(.,'%S')]/../../../../../following-sibling::td[1]//input[@value='Approve']";
    private final By approveRemark = By.xpath("//textarea[@id='approveRemark']");
    private final By okBtn = By.xpath("//input[@id='okButton']");
    private final By cancelInvoiceBtn = By.xpath("//input[@id='cancelInvoice']");
    private final By debitNoteEnquiry = By.xpath("//th[.='Debit Note Enquiry']");
    private final By invoiceMdl = By.xpath("//b[.='Invoice']");
    private final By consolidatedInvoiceList = By.xpath("//th[.='Consolidated Invoice List ']");
    private final By invoiceNumberField = By.xpath("//input[@id='inqnum1']");
    private final By myAccountMdl = By.xpath("//b[.='My Account']");
    private final By logout = By.xpath("//th[.='Logout']");
    private final By materialDispatch = By.xpath("//b[.='Material Dispatch']");
    private final By enterDispatchDetails = By.xpath("//th[.='Enter Dispatch Details']");
    private final By consolidatedCreditNote = By.xpath("//th[.='Consolidated Credit Note']");
    private final By searchInput = By.xpath("//input[@id='myInput']");
    private String viewIconCreditNote = "(//td[.='%s']/following-sibling::td[7])[1]";
    private final By companyDropdown = By.xpath("//div[@id='companyBranchMultiSelect']");
    private final By allBrnchCheckBox = By.xpath("//input[@id='branch_ALL']");

    public GSTFilingUpdatePage(WebDriver driver) {
        super(driver);
    }

    public void loginToApplication(String username, String password, String code) {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(5000));
        wait.until(ExpectedConditions.urlToBe(new ConfigLoader().getProperty("url")));
        enterTextOnElement(userNameTextBox, username);
        enterTextOnElement(passwordTextBox, password);
        enterTextOnElement(txtCode, code);
        clickOnElement(loginButton);
    }

    public void clickOnGSTModule() {
        waitFor();
        clickOnElement(gtsFilingUpdateMdl);
        waitFor();
        waitForElementVisible(gtsFilingUpdateStatusMdl);
        waitFor();
        clickOnElement(gtsFilingUpdateStatusMdl);
    }

    public void selectingBranchAndType(String branchName, String type) {
        waitFor();
        selectByVisibleText(companyBranch, branchName);
        selectByVisibleText(sltype, type);
    }

    public void enterVendorInvoiceNo(String vendorInvoiceNo) {
        enterTextOnElement(searchinvNo, vendorInvoiceNo);
    }

    public void enterGRNNo(String GRNNo) {
        enterTextOnElement(searchgrnNo, GRNNo);
    }

    public void clickOnUpdateStatusBtn(String alertMessage) {
        clickOnElement(updateFileButton);
        verifyAlertMessage(alertMessage);
    }

    public void editBtnlockIsDisplayed() {
        waitFor();
        boolean edit = isDisplayed(grnEditBtn);
        Assert.assertFalse(edit);
    }

    public void editBtnunlockIsDisplayed() {
        waitFor();
        boolean edit = isDisplayed(grnEditBtn);
        Assert.assertTrue(edit);
    }

    public void grnSearchInStockEntry(String grn) {
        waitFor();
        enterTextOnElement(grnNumber, grn);
        clickOnElement(searchButton);
        waitFor();
    }

    public void vendorInvoiceSearchInStockEntry(String vInvoiceNumber) {
        waitFor();
        enterTextOnElement(vNumber, vInvoiceNumber);
        clickOnElement(searchButton);
        waitFor();
    }

    public void selectBranchAndSearchInPurchaseList(String branch) {
        selectByVisibleText(companyBranch, branch);
        clickOnElement(searchButtonPurchaseInInvoiceList);
    }

    public void verifyEditAndDeleteButtonGSTFilingLocked() {
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertFalse(edit);
        boolean deleteButton = isDisplayed(deleteInPurchaseInvoiceLitButton);
        Assert.assertFalse(deleteButton);
    }

    public void verifyEditAndDeleteButtonGSTFilingUNLocked() {
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertTrue(edit);
        boolean deleteButton = isDisplayed(deleteInPurchaseInvoiceLitButton);
        Assert.assertTrue(deleteButton);
    }

    public void clickOnViewIcon(String invoiceNum) {
        enterTextOnElement(vNumber, invoiceNum);
        clickOnElement(searchButtonPurchaseInInvoiceList);
        waitFor();
        clickOnElement(By.xpath(dynamicLocators(viewIcon, invoiceNum)));
        waitFor();
    }

    public void returnDetails(String textMessage) {
        clickOnElement(updateButton);
        selectByVisibleText(sleReturnType, "DAMAGE");
        enterTextOnElement(rQty, "1");
        selectByIndex(rackNo, 2);
        enterTextOnElement(comment, "Test Comment");
        clickOnElement(saveBtn);
        verifyAlertMessage(textMessage);
    }

    public void returnApproval(String invoiceNo, String textMessage) {
//        enterTextOnElement(InvoiceNum, invoiceNo);
        clickOnElement(companyDropdown);
        clickOnElement(allBrnchCheckBox);
        clickOnElement(searchButtonPurchaseInInvoiceList);
        waitFor();
        String check = dynamicLocators(checkAll, invoiceNo);
        scrollToElement(By.xpath(check));
        clickOnElement(By.xpath(check));
        String approve = dynamicLocators(approveBtn, invoiceNo);
        clickOnElement(By.xpath(approve));
        waitFor();
        enterTextOnElement(approveRemark, "Test approve remark");
        waitFor();
        clickOnElement(okBtn);
        verifyAlertMessage(textMessage);
    }

    public void clickOnDebitNoteEnquiry() {
        clickOnElement(debitNoteEnquiry);
    }

    public void verifyEditPurchaseLock(String invoiceNum) {
        enterTextOnElement(vNumber, invoiceNum);
        clickOnElement(searchButtonPurchaseInInvoiceList);
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertFalse(edit);
    }

    public void verifycancelBtn(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewIcon, invoiceNum)));
        waitFor();
        boolean edit = isDisplayed(cancelInvoiceBtn);
        Assert.assertFalse(edit);

    }

    public void verifyEditPurchaseUnLock(String invoiceNum) {
        enterTextOnElement(vNumber, invoiceNum);
        clickOnElement(searchButtonPurchaseInInvoiceList);
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertTrue(edit);
    }

    public void verifycancelBtnUnlock(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewIcon, invoiceNum)));
        waitFor();
        boolean cancel = isDisplayed(cancelInvoiceBtn);
        Assert.assertTrue(cancel);
    }

    public void clickOnInvoiceMdl() {
        waitFor();
        clickOnElement(invoiceMdl);
    }

    public void clickOnConsolidateInvoiceList() {
        clickOnElement(consolidatedInvoiceList);
    }

    public void enterInvoiceNumber(String invoiceNumber) {
        waitFor();
        enterTextOnElement(invoiceNumberField, invoiceNumber);
    }

    public void clickOnSerach() {
        clickOnElement(searchButtonPurchaseInInvoiceList);
    }

    public void verifyCancelBtnInvoiceLock(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewInvoiceIcon, invoiceNum)));
        waitFor();
        boolean cancel = isDisplayed(cancelInvoiceBtn);
        Assert.assertFalse(cancel);
    }

    public void verifyCancelBtnInvoiceUnlock(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewInvoiceIcon, invoiceNum)));
        waitFor();
        boolean cancel = isDisplayed(cancelInvoiceBtn);
        Assert.assertTrue(cancel);
    }

    public void verifyEditButtonInvoiceLoked() {
        boolean edit = isDisplayed(cancelInvoiceBtn);
        Assert.assertFalse(edit);
    }

    public void verifyEditButtonInvoiceUnloked() {
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertTrue(edit);
    }

    public void logoutTheApplication() {
        clickOnElement(myAccountMdl);
        clickOnElement(logout);
    }

    public void clickOnMaterialDispatch() {
        waitFor();
        clickOnElement(materialDispatch);
    }

    public void clickOnEnterDispatchDetails() {
        waitFor();
        clickOnElement(enterDispatchDetails);
    }

    public void clickOnConsolidateCreditNote() {
        clickOnElement(consolidatedCreditNote);
    }

    public void searchField(String invoiceNum) {
        enterTextOnElement(searchInput, invoiceNum);
    }

    public void verifyEditButtonInCreditNoteEnquiryPage() {
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertFalse(edit);
    }

    public void verifyEditButtonInCreditNoteViewPage(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewIconCreditNote, invoiceNum)));
        waitFor();
        boolean cancel = isDisplayed(cancelInvoiceBtn);
        Assert.assertFalse(cancel);
    }

    public void verifyEditButtonInCreditNoteEnquiryPageUnlock() {
        waitFor();
        boolean edit = isDisplayed(editButtonPurchaseInvoiceList);
        Assert.assertTrue(edit);
    }

    public void verifyEditButtonInCreditNoteViewPageUnlock(String invoiceNum) {
        clickOnElement(By.xpath(dynamicLocators(viewIconCreditNote, invoiceNum)));
        waitFor();
        boolean cancel = isDisplayed(cancelInvoiceBtn);
        Assert.assertTrue(cancel);
    }

    public void openNewWindow() {
        ((JavascriptExecutor) driver).executeScript("window.open();");
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
        ((JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }
}
