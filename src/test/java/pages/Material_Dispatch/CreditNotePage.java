package pages.Material_Dispatch;

import api.RestResource;
import com.github.javafaker.Faker;
import context.ScenarioContext;
import io.cucumber.java.Scenario;
import org.apache.poi.ss.formula.functions.T;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;

import java.util.ArrayList;
import java.util.List;

public class CreditNotePage extends BasePage {

    private final By creditNoteButton = By.xpath("//th[text()='Credit Note(New Credit M)']");
    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By invoiceList = By.xpath("//table[@id=\"myTable\"]//td[2]");
    private final By invoiceSearchTextbox = By.xpath("//input[@id=\"myInput\"]");
    private String viewInvoice = "//tr[@testid='%s']//td//i[contains(@onclick,'viewInvoice')]";
    // private final By viewInvoice =
    // By.xpath("//table[@id=\"myTable\"]//tr[1]//td[10]");
    private final String updateButton = "(//a[contains(text(),'Update')])[%s]";
    private final By returnOption = By.xpath("//a[text()='RETURNED']");
    public LoginPage loginPage;
    public ConfigLoader configLoader;
    public final By approveRemark = By.xpath("//textarea[@id=\"approveRemark\"]");
    public final By approveOkButton = By.xpath("//input[@testid=\"approveSave\"]");
    public final By rejectRemarks = By.xpath("//textarea[@id=\"rejectRemark\"]");
    public final By rejectOkButton = By.xpath("//input[@testid=\"reject_ok\"]");

    public final String approveButton = "//td[contains(text(),'%s')]/../../../../following-sibling::td[1]//input";
    public final String rejectButton = "//td[contains(text(),'%s')]/../../../../following-sibling::td[2]//input";
    private final By creditNoteRemark = By.xpath("//textarea[@id=\"creditComment\"]");
    private final String createNoteButton = "//td[text()='%s']/following-sibling::td//input";
    private final By creditNoteInvoiceNumber = By.xpath("//*[@id=\"invoiceNumber\"]");
    private final By saveButton = By.xpath("//input[@value=\"Save\"]");
    private final By remarkTextBox=By.xpath("//textarea[@id=\"creditComment\"]");
    private final By createCNButton = By.xpath("//a[@id=\"dropdownMenuLink\"]");
    private final By cgst = By.xpath("//a[@id=\"creditnotecgst\"]");
    private final By invoiceNumberCN = By.xpath("//input[@name=\"inqnum1\"]");
    private final By invoiceItemPopUpTile = By.xpath("//h3[text()='Invoice Items']");
    private final By itemCheckBox = By.xpath("//input[@id=\"selectedid\"]");
    private final By addItemOkButton = By.xpath("//input[@id=\"btnAddMaterialItem\"]");
    private final By creditInvoiceNumber = By.xpath("//input[@id=\"txtCreditNoteNo\"]");
    private final By invoiceNumberTextBox = By.xpath("//input[@id=\"inqnum1\"]");
    private final By differenceAmt = By.xpath("(//input[contains(@id,\"diffAmt_\")])[1]");
    private final By differenceAmt2 = By.xpath("(//input[@class=\"diffAmount\"])[2]");
    private final By commentsArea = By.xpath("//textarea[@id=\"creditComment\"]");
    private final By qtyTextbox = By.xpath("//input[@class=\"finalOrderQty\"]");
    private final By invoiceSearchButton = By.xpath("//i[@id=\"searchInvBtn\"]");
    private final By companyBranchDropDown = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final String branch = "KRSV Innovative Auto Solutions Pvt. Ltd";
    public String viewButton = "//td[text()='%s']/following-sibling::td[9]";
    private final By eInvoiceDropDown = By.xpath("//a[@id=\"dropdownMenuLink\"]");
    public String invoiceNumber;
    private final By creditNumber = By.xpath("//td[text()='CreditNoteNo.: ']/following-sibling::td[2]");
    private final By creditNoteNumberTextBox = By.xpath("//input[@id=\"crdnotNums\"]");
    private final By creditNoteNumber = By.xpath("//td[text()='CreditNoteNo.: ']/following-sibling::td[2]");
    public String creditNoteNO;
    private final By userNameTextBox = By.xpath("//input[@id='txtLoginId']");
    private final By passwordTextBox = By.id("txtLgPassword");
    private final By txtcode = By.id("txtCode");
    private final By loginButton = By.id("btnSubmit");
    private final By cnQty = By.xpath("//input[@class=\"finalOrderQty\"]");
    private final By mrpValue = By.xpath("//input[@class=\"finalOrderQty\"]/../following-sibling::td[1]");
    private final By diffAmountTextbox = By.xpath("//input[@class=\"diffAmount\"]");
    private final By totalAmount = By.xpath("//input[contains(@name,\"itemTotalPrice_\")]");
    private final By grandTotal = By.xpath("//input[@id=\"itemGrandTotalPrice\"]");

    public void loginToInKoovers(String username, String password, String code) {
        enterTextOnElement(userNameTextBox, username);
        enterTextOnElement(passwordTextBox, password);
        enterTextOnElement(txtcode, code);
    }

    public void click_submit() {
        clickOnElement(loginButton);
    }

    public CreditNotePage(WebDriver driver) {
        super(driver);
        this.loginPage = new LoginPage(driver);
        this.configLoader = new ConfigLoader();
    }

    public boolean verifyCreditNoteButton() throws InterruptedException {
        Thread.sleep(1000);
        return isDisplayed(creditNoteButton);
    }

    public void clickCreditButton() {
        waitFor();
        waitFor();
        clickOnElement(creditNoteButton);
    }

    public boolean verifyInvoiceTimeLimitExceededForCreditNoteCreation(String invoiceNumber) throws InterruptedException {
        System.out.println("The invoice number " + invoiceNumber);

        waitFor();
        selectFromDropDown(companyBranchDropDown, branch);
        Thread.sleep(1000);
        clickOnElement(invoiceSearchButton);
        enterTextOnElement(invoiceNumberCN, invoiceNumber);
        clickOnElement(invoiceSearchButton);
        return verifyAlertMessage("You cannot create Credit Note for this invoice as the time limit has been exceeded.");

    }

    public void returnItem(String number,String itemNumber) throws InterruptedException {

        openDuplicateTab(new ConfigLoader().getProperty("APPROVE_CREDIT_LOCK"));
        waitFor();
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

        enterTextOnElement(invoiceSearchTextbox, number);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(viewInvoice, number)));
        clickOnElement(By.xpath(dynamicLocators(viewInvoice, number)));
        if(itemNumber.equals("1")) {
            waitUntilElementIsDisplayed(By.xpath(dynamicLocators(updateButton, "1")));
            clickOnElement(By.xpath(dynamicLocators(updateButton, "1")));
            clickOnElement(By.xpath(dynamicLocators(updateButton, "1")));
            clickOnElement(returnOption);

        }else if(itemNumber.equals(2))
        {
            Thread.sleep(10000);
//            waitUntilElementIsDisplayed(By.xpath(dynamicLocators(updateButton, "2")));
//            clickOnElement(By.xpath("//td[text()='INVOICED']/following-sibling::td[1]/div/a"));
//            clickOnElement(By.xpath("//td[text()='INVOICED']/following-sibling::td[1]/div/a"));
//            moveToElementAndClick(By.xpath("//td[text()='INVOICED']/following-sibling::td[1]/div/a"));
//
//            waitUntilElementIsDisplayed(By.xpath("(//a[text()='RETURNED'])[2]"));
//            clickOnElement(By.xpath("(//a[text()='RETURNED'])[2]"));
        }

        selectFromDropDown(By.xpath("//select[@id=\"returnType\"]"),
                new ConfigLoader().getProperty("RETURN_ORDER.RETURN_TYPE"));
        clickOnElement(By.xpath("//input[@id=\"racknumber\"]"));
        enterTextOnElement(By.xpath("//input[@id=\"racknumber\"]"), "RK");
        waitUntilElementIsDisplayed(By.xpath("//ul//li[@class=\"ui-menu-item\"]//div"));
        List<WebElement> rackList = driver.findElements(By.xpath("//ul//li[@class=\"ui-menu-item\"]//div"));

        for (WebElement element : rackList) {
            if (element.getText().equals(new ConfigLoader().getProperty("RETURN_ORDER.RETURN_RACK_NUMBER"))) {
                element.click();
            }
        }
        // enterTextOnElement(By.xpath("//input[@id=\"racknumber\"]"), "RK-01");
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        enterTextOnElement(By.xpath("//input[@id=\"returnItemQty\"]"),
                new ConfigLoader().getProperty("RETURN_ORDER.RETURN_QTY"));
        Thread.sleep(10000);
        clickOnElement(By.xpath("//input[@id=\"returnAmt\"]"));
        enterTextOnElement(By.xpath("//*[@id=\"txtReturnComments\"]"),
                new ConfigLoader().getProperty("RETURN_ORDER.RETURN_comment"));
        clickOnElement(By.xpath("//*[@id=\"txtinvoiceItemReturn\"]"));
        Thread.sleep(7000);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        clickOnElement(By.xpath("//*[@id=\"popupdeleteMaterial\"]"));

        driver.close();
        driver.switchTo().window(tabs.get(0));

    }

    public void approveReturnItem(String number) {
        waitFor();
        // openNewTab(driver,configLoader.getProperty("url"));
        driver.switchTo().newWindow(WindowType.TAB);
        driver.manage().deleteAllCookies();
        ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        loginPage.goTo(configLoader.getProperty("url"));
        loginToInKoovers(new ConfigLoader().getProperty("RETURN_ITEM.USERNAME"),
                new ConfigLoader().getProperty("RETURN_ITEM.PASSWORD"),
                new ConfigLoader().getProperty("RETURN_ITEM.CODE"));
        click_submit();
        loginPage.waitFor();
        driver.navigate().to(new ConfigLoader().getProperty("APPROVE_RETURN_ORDER"));
        // "http://192.168.1.136:7070/ktest/webapp_kb/templates/invoice/sales-order-kar/credit_note/return_approve.html");
        enterTextOnElement(invoiceSearchTextbox, number);
        clickOnElement(By.xpath("//*[@id=\"myTable\"]/tbody/tr[1]/td[3]/input"));
        enterTextOnElement(By.xpath("//*[@id=\"approveRemark\"]"),
                new ConfigLoader().getProperty("RETURN_ORDER.RETURN_comment"));
        clickOnElement(By.xpath("//*[@id=\"btnSave\"]"));
        driver.close();
        driver.switchTo().window(tabs.get(0));
    }

    public void approveCreditNoteButton(ScenarioContext context)
    {
        clickOnElement(By.xpath(dynamicLocators(approveButton,context.getInvoicenumberValue())));
        enterTextOnElement(approveRemark,"demo text");
        clickOnElement(approveOkButton);
        verifyAlertMessage("Approved Successfully.");


    }

    public void rejectCreditNoteButton(ScenarioContext context)
    {
        clickOnElement(By.xpath(dynamicLocators(rejectButton,context.getInvoicenumberValue())));
        enterTextOnElement(rejectRemarks,"demo text");
        clickOnElement(rejectOkButton);
        verifyAlertMessage("Are you sure you want to Reject Invoice?");
        verifyAlertMessage("Invoice Rejected Successfully.");

    }

    public void enterDateAndClickSearch() {
        datePicker(fromDate, getTodayDate());
        datePicker(toDate, getTodayDate());

        clickOnElement(searchButton);

    }

    public boolean verifyInvoiceNumber(String invoiceNumber) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceList);
        List<WebElement> invoiceListData = driver.findElements(invoiceList);
        for (WebElement element : invoiceListData) {
            if (invoiceNumber.equals(element.getText())) {
                result = true;
                break;
            }
        }
        return result;
    }



    public void enterAndClickCreditNote(String number) {
        // enterTextOnElement(invoiceSearchTextbox, number);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(createNoteButton, number)));
        clickOnElement(By.xpath(dynamicLocators(createNoteButton, number)));
        enterTextOnElement(creditNoteRemark,"DEMO TEXT");
    }

    public void verifingCreditNoteAlertPopUp()
    {
        verifyAlertMessage("Credit Note creation is in HOLD. Kindly get the necessary approval.");

    }

    public boolean verifyCreditNoteAndSave(String number, Scenario scenario) throws InterruptedException {
        waitUntilElementIsDisplayed(creditNoteInvoiceNumber);
        invoiceNumber = getTextOnElement(creditNoteInvoiceNumber);
        scenario.log(getTextOnElement(creditNoteInvoiceNumber) + "  " + number);
        enterTextOnElement(remarkTextBox,"demo");
        if (isDisplayed(creditNoteInvoiceNumber)) {
            doubleClick(saveButton);

            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            return true;
        }
        return false;
    }

    public void clickCreateCN_CGST() {
        clickAction(createCNButton, cgst);
        clickOnElement(cgst);
    }

    public boolean chooseItemFromPopup(String number) throws InterruptedException {
        System.out.println("The invoice number " + number);
        refreshPage();
        waitFor();
        selectFromDropDown(companyBranchDropDown, branch);
        Thread.sleep(1000);
        clickOnElement(invoiceSearchButton);
        enterTextOnElement(invoiceNumberCN, number);
        clickOnElement(invoiceSearchButton);
        Thread.sleep(2000);
        if (isDisplayed(invoiceItemPopUpTile)) {
            clickOnElement(itemCheckBox);
            clickOnElement(addItemOkButton);
            return true;
        }
        return false;
    }

    public void enterInvoiceNumber(String fromDateValue, String number) {
        datePicker(fromDate, new RestResource().dbDateFormatter(fromDateValue.split(" ")[0]));
        datePicker(toDate, getTodayDate());
        enterTextOnElement(creditNoteNumberTextBox, number);
        clickOnElement(searchButton);
    }

    public boolean verifyDiffAmount() {
        waitUntilElementIsDisplayed(cnQty);
        double cnQtyValue = Double.parseDouble(getValueFromTextBox(driver.findElement(cnQty)));
        // double mrpData = Double.parseDouble(getTextOnElement(mrpValue));
        double diffAmtValue = Double.parseDouble(getValueFromTextBox(driver.findElement(differenceAmt)));
        double cgst = 9;
        double sgst = 9;
        double totalValue = Double.parseDouble(getValueFromTextBox(driver.findElement(totalAmount)));
        double grandTotalValue = Double.parseDouble(getValueFromTextBox(driver.findElement(grandTotal)));

        double unitPrice = diffAmtValue * cnQtyValue;
        System.out.print("**********" + unitPrice);
        double taxTotal = cgst + sgst;

        double tax = (taxTotal / 100);
        tax = tax + 1;

        unitPrice = unitPrice / tax;
        System.out.print("**********" + unitPrice);

        unitPrice = unitPrice - (calculatePercentage(unitPrice, 8));

        System.out.println("The unit price is " + unitPrice + " the total value is " + totalValue);

        if (unitPrice - totalValue < 0) {
            double cgstData = calculatePercentage(unitPrice, cgst);
            double sgatData = calculatePercentage(unitPrice, sgst);

            double grandTotalData = cgstData + sgatData + unitPrice;

            System.out.print("The Expected grand total is " + (Math.round(grandTotalValue * 100) / 100)
                    + " the actual grand total is " + grandTotalValue);
            if ((Math.round(grandTotalValue * 100) / 100) - Math.round(grandTotalData) <= 0) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public boolean verifyDifferentAmtTextbox(String amt) throws InterruptedException {
        enterTextOnElement(creditInvoiceNumber, new Faker().number().numberBetween(0, 3) + "");

        Thread.sleep(1000);
        enterTextOnElement(commentsArea, "demo test");
        enterTextOnElement(differenceAmt, amt);
        if(amt.equals("\\uD83D\\uDE00"))
        {
            clickOnElement(grandTotal);
            verifyAlertMessage("The difference amount should be greater than the invoice MRP.");
        }
        clickOnElement(grandTotal);
        waitFor();
        if(getTextOnElement(differenceAmt).equals(""))
        {
            return true;
        }else {
            return false;
        }

    }

    public void enterUpdatedAmt(ScenarioContext context,String items) throws InterruptedException {
        enterTextOnElement(creditInvoiceNumber, new Faker().number().numberBetween(0, 3) + "");

        Thread.sleep(1000);
        enterTextOnElement(commentsArea, "demo test");
        if(items.equals("1")) {
            enterTextOnElement(differenceAmt, "100");
        } else if (items.equals("2")) {
            enterTextOnElement(differenceAmt, "100");
            clickOnElement(grandTotal);
            enterTextOnElement(differenceAmt2,"10");
            clickOnElement(grandTotal);
        }
        clickOnElement(grandTotal);
        Thread.sleep(1000);
        if (verifyDiffAmount()) {
            clickOnElement(saveButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        }
        Thread.sleep(4000);
    }

    public boolean clickSaveButton() {
        waitUntilElementIsDisplayed(saveButton);
        if (isDisplayed(saveButton)) {
            clickOnElement(saveButton);
            return true;
        }
        return false;
    }

    public boolean verifyPopUpMessage() {
        wait.until(ExpectedConditions.alertIsPresent());
        if (driver.switchTo().alert().getText().equals("Please select any data.")) {
            driver.switchTo().alert().accept();
            return true;
        }
        return false;
    }

    public boolean clickViewButton(String number) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(viewButton, number)));
        clickOnElement(By.xpath(dynamicLocators(viewButton, number)));

        return isDisplayed(eInvoiceDropDown) && (getTextOnElement(creditNumber).trim().equals(number.trim()));

    }

}
