package pages.Material_Dispatch;

import api.DataProvider;
import api.RestResource;

import constants.Environment;
import context.ScenarioContext;
import dbhelper.DbExecutor;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.Login.LoginPage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.time.Duration;
import java.time.LocalDate;
import java.util.*;

public class ConsolidatedCreditNotePage extends BasePage {

    private final By errorMessage = By.xpath("//label[contains(@id,\"error\")]");
    private final By addDiscountValue = By.xpath("(//input[@class=\"numbervalid\"])[2]");
    private final By consolidateCredit = By.xpath("//th[text()='Consolidate Credit Note']");
    private final By viewCreditNote = By.xpath("(//table[@id=\"myTable\"]//tr[not(contains(@style, 'display: none;'))]//td//i[@class=\"fa fa-eye fonteye\"])[1]");
    private final String viewCreditNoteIcon = "//td[text()='%s']//following-sibling::td//i[@class=\"fa fa-eye fonteye\"]";
    private final By invoiceCreditNote = By.xpath("//td[contains(text(),'CreditNoteNo.: ')]/following-sibling::td[2]");
    private final By customerName = By.xpath("(//td[@id=\"cName\"])[1]");
    private final By printCustomerName = By.xpath("//span[@id=\"txtName\"]");
    private final By grandTotal = By.xpath("//input[@testid=\"GrandTotal\"]");
    private final By viewgrandTotal = By.xpath("//input[@id=\"grandTotal\"]");
    private final By printCreditNoteTotal = By.xpath("//b[contains(text(),'Invoice Total')]/../following-sibling::td/b");
    private final By creditNoteNumber = By.xpath("//td[text()='CreditNoteNo.: ']/following-sibling::td[2]");
    private final By creditNoteTotalAmt = By.xpath("//label[@id=\"txtgrandTotalPrint\"]");
    private final By printButton = By.xpath("//a[@name=\"printStatus\"]");
    private final By creditNoteNo = By.xpath("//td[text()='CreditNoteNo.: ']/following-sibling::td[2]");
    private final By invoiceNo = By.xpath("//td[text()='Invoice #:']/following-sibling::td[2]");
    private final String viewInvoiceTOD = "//tr[@testid='%s']//i[@class=\"fa fa-eye fonteye\"]";
    private final By popUpCreditNoteNumber = By.xpath("//span[@testid=\"Credit_No\"]//b");
    private final By popUpInvoiceNumber = By.xpath("//span[@testid=\"Invoice_No\"]//b");
    private final By popUpCustomerName = By.xpath("//span[@id=\"txtName\"]");
    private final By popUpHSN_Number = By.xpath("//div[@testid=\"Brand\"]/../following-sibling::td[1]");
    private final By popUpGrandTotal = By.xpath("//td[@testid=\"Total\"]//b");
    private final By goodsDesc = By.xpath("(//td[@class=\"itemsTable\"])[2]");
    public String name, number, total;
    private By itemizePrint = By.xpath("//a[text()='Itemized Print']");
    private By valuePrint = By.xpath("//a[text()='Value Print']");
    private final By cancelButton = By.xpath("//input[@value=\"Cancel Invoice\"]");
    private final By cancelRemark = By.xpath("//*[@id=\"txtCancelComments\"]");
    private final By cancelInvoicePopUpOkButton = By.xpath("//*[@id=\"txtOrderReasonStatus\"]");
    private final By creditNoteRemark = By.xpath("//*[@id=\"creditComment\"]");
    private final By editIcon = By.xpath("(//i[@class=\"fa fa-pencil fontpenc\"])[1]");
    private final By saveButton = By.xpath("//input[@id=\"saveButton\"]");
    private final By saveLink = By.xpath("//a[text()='Save']");
    private final By holdInvoice = By.xpath("//a[text()='Hold Invoice']");
    private final By actionButton = By.xpath("//a[contains(text(),'Action')]");
    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By invoiceTextbox = By.xpath("//input[@name=\"inqnum1\"]");
    private final By creditNoteNumberTextbox = By.xpath("//input[@id=\"crdnotNum\"]");
    private final By companyBranchDropDown = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final String branch = "KRSV Innovative Auto Solutions Pvt. Ltd";
    private final By creditNoteTextBox = By.xpath("//input[@id=\"crdnotNums\"]");
    private final By creditNoteNumberList = By.xpath("//table[@id=\"myTable\"]//tbody//td[2]");
    private final By invoiceStatusList = By.xpath("//table[@id=\"myTable\"]//tr//td[6]");
    public String status;
    private final By getApproval = By.xpath("//input[@name=\"getApprovedButton\"]");
    private final By searchTextbox = By.xpath("//input[@id=\"myInput\"]");
    private final By creditNumberList = By.xpath("//table[@id=\"myTable\"]//tr//td[2]");
    private final String creditNo = "//td[text()='%s']/preceding-sibling::td[2]";
    public static String creditNoteValue;
    public String AdditionalDiscountTextBox = "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[13]";
    public By cgstTaxText = By.xpath("//b[contains(text(),' CGST @')]");
    public By sgstTxtText = By.xpath("//b[contains(text(),' SGST @')]");
    public By mrpAmt = By.xpath("//*[@testid=\"Mrp\"]");
    public By itemMrp = By.xpath("//input[contains(@id,'itemMrp-')]");
    public By disc = By.xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[1]//td[12]//input");
    public By unitPrice = By.xpath("//td[@testid=\"Unitprice\"]");
    public By totalPrice = By.xpath("//td[@testid=\"Total_Price\"]");
    public By igstTotal = By.xpath("//td[@testid=\"Total_Price\"]");
    public By totalDiscountText = By.xpath("//th[text()='Total Discount']");
    public By searchText = By.xpath("//input[@id=\"myInput\"]");
    public By approveButton = By.xpath("(//input[@value=\"Approve\"])[1]");
    public String approveBtn = "//input[@testid='%s']";
    public By approveRemark = By.xpath("//textarea[@id=\"approveRemark\"]");
    private By approveOkButton = By.xpath("//input[@onclick=\"getApprovedSucces()\"]");
    private String createInvoiceButton = "//tr[@testid='%s']//input[@value='Create Invoice']";
    private String deleteHoldInvoice = "//tr[@testid='%s']//td//i[@id=\"delete-po\"]";
    private By partCodeTextBox = By.xpath("//input[contains(@id,'itemMatCode-')]");
    private By partCodeSearchIcon = By.xpath("//i[@testid=\"Productcode_SearchButton\"]");
    private By partBrandDropDown = By.xpath("//select[contains(@id,'matbrand_')]");
    private By wrongCodeMsg = By.xpath("//p[@id=\"msgtxt\"]");
    private final By overrideAndSaveButton = By.xpath("//a[text()='Override And Save']");
    private final By selectedItemCheckBox = By.xpath("//input[@id=\"selecteditem\"]");
    private String itemCheckBox = "//td[text()=' %s ']/preceding-sibling::td//input";
    private final By deleteButton = By.xpath("//input[@name=\"deleteButton\"]");
    private final By tcsValue = By.xpath("//input[@id='tcsAmt']");
    private final By defaultDisc = By.xpath("//input[contains(@id,'itemDisc-')]");
    private final By addCharges = By.xpath("//a[text()='Add Charges']");
    private final By addAdditionalDisc = By.xpath("//a[text()='Add Additional Discount']");
    private final By taxCashDiscTxtBox = By.xpath("//input[@id=\"txtCashDiscount\"]");
    private final By taxDiscOkButton = By.xpath("//input[@name=\"txtAddDisc\"]");
    private final By tcsAmount = By.xpath("//input[@testid='TcsAmt']");
    private  final By cgstAmount = By.xpath("//select[@testid=\"CgstRate\"]");
    private final By sgstAmount = By.xpath("//select[@testid=\"SgstRate\"]");
    private final By customerDiscountData = By.xpath("//input[@testid=\"Disc\"]");
    private final By additionalDisc = By.xpath("//input[@testid=\"AddDisc\"]");

    public static String gTotal = "";

    public ConsolidatedCreditNotePage(WebDriver driver) {
        super(driver);
}
    public void clickConsolidatedCreditButton() {

        clickOnElement(consolidateCredit);
    }

    public boolean getCreditNumber(String invoiceNumber, ScenarioContext scenarioContext) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(creditNo, invoiceNumber)));
        creditNoteValue = getTextOnElement(By.xpath(dynamicLocators(creditNo, invoiceNumber)));
        scenarioContext.setCreditNumber(getTextOnElement(By.xpath(dynamicLocators(creditNo, invoiceNumber))));
        return creditNoteValue != null;
    }

    public void clickViewCreditNote(String invoicenumber) throws InterruptedException {
        datePicker(fromDate, "09-10-2024");
        enterTextOnElement(searchTextbox, invoicenumber);

        Thread.sleep(3000);
        clickOnElement(viewCreditNote);
    }

    public void clickViewCreditNoteButton(String invoiceNumber) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(viewCreditNoteIcon, invoiceNumber)));
        clickOnElement(By.xpath(dynamicLocators(viewCreditNoteIcon, invoiceNumber)));
    }

    public boolean verifyInvoiceNumber() {
        waitUntilElementIsDisplayed(invoiceCreditNote);
        if (isDisplayed(invoiceCreditNote)) {
            name = getTextOnElement(customerName);


            return true;
        }
        return false;
    }

    public boolean verifyTodAmount(Double data) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//td[contains(text(),'%s')]", String.valueOf(data))));
        double result = Double.parseDouble(driver
                .findElement(By.xpath(dynamicLocators("//td[contains(text(),'%s')]", String.valueOf(data)))).getText());
        if (result - data < 0) {
            return true;
        } else {
            return false;
        }
    }

    public enum PRINT_OPTIONS {
        ITEMIZED_PRINT, VALUE_PRINT;
    }

    public boolean clickAndVerifyPrint(PRINT_OPTIONS printData) throws InterruptedException {
        String mainWindow = driver.getWindowHandle();

        String creditnoteNumber = getTextOnElement(creditNoteNo);
        String invoiceNumber = getTextOnElement(invoiceNo);
        boolean result = false;
        clickOnElement(printButton);
        clickOnElement(printButton);
        if (printData.equals(PRINT_OPTIONS.ITEMIZED_PRINT)) {
            Thread.sleep(1000);

            clickOnElement(itemizePrint);
            Set<String> allWindows = driver.getWindowHandles();
            for (String windowHandle : allWindows) {
                if (!mainWindow.equals(windowHandle)) {

                    driver.switchTo().window(windowHandle);
                    String creditNote = getTextOnElement(popUpCreditNoteNumber).split(":")[1];
                    String invoiceNo = getTextOnElement(popUpInvoiceNumber).split(":")[1];
                    String nameValue = getTextOnElement(popUpCustomerName);
                    String totalValue = getTextOnElement(popUpGrandTotal).split(" ")[1];


                    if (nameValue.trim().equals(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME").trim())
                            && totalValue != null && creditNote.equals(creditnoteNumber)
                            && invoiceNumber.equals(invoiceNo)) {
                        result = true;
                        driver.close();
                    }

                    break;

                }

            }

        } else if (printData.equals(PRINT_OPTIONS.VALUE_PRINT)) {

            Thread.sleep(1000);

            clickOnElement(valuePrint);
            Set<String> allWindows = driver.getWindowHandles();
            for (String windowHandle : allWindows) {
                if (!mainWindow.equals(windowHandle)) {

                    driver.switchTo().window(windowHandle);
                    String creditNote = getTextOnElement(popUpCreditNoteNumber).split(":")[1];
                    String invoiceNo = getTextOnElement(popUpInvoiceNumber).split(":")[1];
                    String nameValue = getTextOnElement(popUpCustomerName);
                    String totalValue = getTextOnElement(popUpGrandTotal).split(" ")[1];
                    if (nameValue.trim().equals(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME").trim())
                            && totalValue != null && creditNote.equals(creditnoteNumber)
                            && invoiceNumber.equals(invoiceNo)) {
                        result = true;
                        driver.close();
                    }

                    break;

                }

            }

        }
        return result;
    }

    public void clickCancelInvoiceButton() {
        clickOnElement(cancelButton);
        enterTextOnElement(cancelRemark, "demo test");
        clickOnElement(cancelInvoicePopUpOkButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public void editCreditNote() {
        datePicker(fromDate, new RestResource().dbDateFormatter(LocalDate.now().minusDays(1).toString()));
        datePicker(toDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
        clickOnElement(searchButton);
        clickOnElement(editIcon);
        enterTextOnElement(creditNoteRemark, "demo test");
        clickOnElement(saveButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public void enterDetails(String number) {
        datePicker(fromDate, "01-10-2024");
        datePicker(toDate, getTodayDate());
        selectFromDropDown(companyBranchDropDown, branch);
        enterTextOnElement(creditNoteTextBox, number);
        clickOnElement(searchButton);

    }

    public boolean verifyCreditNumber(String number) {
        boolean result = false;
        waitForAllElementIsDisplayed(creditNoteNumberList);
        List<WebElement> creditList = driver.findElements(creditNoteNumberList);
        for (WebElement element : creditList) {
            if (!element.getText().equals(number)) {
                result = false;
                break;
            } else {
                result = true;
            }
        }
        return result;

    }

    public boolean verifyCreditNumberList(String number) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(creditNumberList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList(number));

        for (WebElement element : starusList) {
            if (status.contains(element.getText())) {
                result = true;
            } else {

                break;

            }
        }
        return result;
    }

    public boolean verifyCustomerName(String number) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(customerName);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList(number));

        for (WebElement element : starusList) {
            if (status.contains(element.getText())) {
                result = true;
            } else {

                break;

            }
        }
        return result;
    }

    public boolean verifyInvoiceStatus(String statusValue) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList(statusValue));

        for (WebElement element : starusList) {
            if (status.contains(element.getText())) {
                result = true;
            } else {

                break;

            }
        }
        return result;
    }

    public void enterSearchTextBox(String value) {
        waitUntilElementIsDisplayed(searchTextbox);
        driver.findElement(searchTextbox).clear();
        enterTextOnElement(searchTextbox, value);

    }

    public void getApprovalForMarginLock() {
        try {
            clickOnElement(getApproval);
            Thread.sleep(11000);
            String msg = driver.switchTo().alert().getText();
            if (msg.equals("Your Invoice is Hold.")) {
                driver.switchTo().alert().accept();
            }
        } catch (Exception e) {

        }
    }

    public void enterCreditNoteNumber(String number) {
        enterTextOnElement(creditNoteTextBox, number);
        clickOnElement(searchButton);
    }

    public boolean modifyDefaultDiscount() throws InterruptedException {

        waitUntilElementIsDisplayed(disc);

        double discountValue = Double.parseDouble(driver.findElement(disc).getAttribute("value"));

        moveToElementAndClick(disc);

        discountValue = discountValue + 1;
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
        actions.sendKeys((discountValue) + "").pause(Duration.ofMillis(2000)).sendKeys(Keys.ENTER).perform();
        return verifyAlertMessage("Entered discount is more than the prescribed discount.");

    }

    public boolean verifyTotalAmount_CGST(String additionalValue, UserType userType, boolean isTcsAvailable, int qty,ScenarioContext context)
            throws InterruptedException {


        waitUntilElementIsDisplayed(addDiscountValue);
        Thread.sleep(1500);

        if (userType.equals(UserType.KOOVER_BRANCH)) {
            clickOnElement(addCharges);
            try {
                new WebDriverWait(driver, Duration.ofMillis(500))
                        .until(ExpectedConditions.visibilityOfElementLocated(addAdditionalDisc));
            } catch (Exception e) {
                for (int i = 0; i < 3; i++) {
                    clickOnElement(addCharges);
                    Thread.sleep(500);
                    if (!isDisplayed(addAdditionalDisc)) {
                        clickOnElement(addCharges);
                        Thread.sleep(500);
                    }
                }
            }

            clickOnElement(addAdditionalDisc);
            enterTextOnElement(taxCashDiscTxtBox, "4");
            moveToElementAndClick(taxDiscOkButton);
            clickOnElement(taxDiscOkButton);
        }
        String mrp = "";
        waitUntilElementIsDisplayed(mrpAmt);
        if (driver.findElement(mrpAmt).getTagName().equals("select")) {
            Select select = new Select(driver.findElement(mrpAmt));
            mrp = select.getFirstSelectedOption().getText();
        } else if (driver.findElement(mrpAmt).getTagName().equals("input")) {

            mrp = getValueFromTextBox(driver.findElement(mrpAmt));
        }

        mrp = String.valueOf(Integer.valueOf((int) Double.parseDouble(mrp)) * qty);


        waitUntilElementIsDisplayed(disc);

        double descValue = Double.parseDouble(driver.findElement(disc).getAttribute("value"));
        double discTotal = 0;
        if (userType.equals(UserType.KOOVER_BRANCH)) {
            discTotal = 4 + descValue;
        } else {
            discTotal = 0 + descValue;
        }

        Thread.sleep(1000);

        String cgst = getSelectedOption(cgstAmount);
        String sgst = getSelectedOption(sgstAmount);

        double cgstTotal = (Double.parseDouble(cgst) + Double.parseDouble(sgst)) / 100;

        //stock tax value

        double stockTax = Double.parseDouble(context.getStockTaxData());

        System.out.println("The stock tax value is "+stockTax);

        stockTax = (stockTax/100);

        //cgstTotal = (cgstTotal/100);

        System.out.println("The stock tax "+stockTax+" the cgsttax total "+cgstTotal);

        double numerator = stockTax - cgstTotal;
        double denominator = 1 + stockTax;
        double taxReduce = numerator / denominator;

        System.out.println("The tax reduce value is "+taxReduce);

        double additionalDisc = 1-taxReduce;

        System.out.println("The additionalDisc is "+additionalDisc);

        waitUntilElementIsDisplayed(customerDiscountData);
        double customerDisc = 1-(Double.parseDouble(getValueFromTextBox(driver.findElement(customerDiscountData)))/100);

        System.out.println("The customerDisc is "+customerDisc);

        double combineDisc = 1-(additionalDisc*customerDisc);

        System.out.println("The combineDisc is "+combineDisc);

        double finalGstBenefitsValue = (combineDisc*100)-Double.parseDouble(getValueFromTextBox(driver.findElement(customerDiscountData)));

        System.out.println("The final discount value is "+finalGstBenefitsValue);

        //cgstTotal = cgstTotal + 1;

        double total1 = Double.parseDouble(mrp) / cgstTotal;


        discTotal = (Math.round(finalGstBenefitsValue * 1000.0) / 1000.0)+additionalDisc;

        double total2 = total1 - (calculatePercentage(total1, discTotal));



        total2 = Math.round(total2 * 100.0) / 100.0;


        double totalPriceValue = Double.parseDouble(getTextOnElement(totalPrice));
        double unitPriceValue = Double.parseDouble(mrp);


        double cgstValue1 = calculatePercentage(totalPriceValue, Double.parseDouble(cgst));
        double sgstValue1 = calculatePercentage(totalPriceValue, Double.parseDouble(sgst));

        


        double grandTotal1 = Math.round(cgstValue1 + sgstValue1 + totalPriceValue);
        double tcsValue = 0.0;
        if (isTcsAvailable) {
            tcsValue = 0.10;

            if (Math.round(calculatePercentage(grandTotal1, tcsValue)) == Double
                    .parseDouble(getValueFromTextBox(driver.findElement(tcsAmount)))) {
                grandTotal1 = grandTotal1 + Math.round(calculatePercentage(tcsValue, grandTotal1));
            }

        }


        waitUntilElementIsDisplayed(grandTotal);
        String total3 = driver.findElement(grandTotal).getAttribute("value");

        System.out.println("total3 "+total3+"grandTotal1 "+grandTotal1+" totalPriceValue"+totalPriceValue);
        context.setTotalPriceValue(String.valueOf(totalPriceValue));
        if ((Math.round(Double.parseDouble(total3)) - (Math.round(grandTotal1))) <= 0
                && (Math.round(Double.parseDouble(total3)) - (Math.round(grandTotal1))) <= 1) {
            gTotal = total3;
            Thread.sleep(10000);
            System.out.println("it is correct");
            return true;
        } else {
            return false;
        }

    }

    public enum UserType {
        KOOVER_BRANCH, NORNAL;
    }

    public boolean verifyTotalAmount_IGST(String additionalValue, UserType userType, boolean isTcsAvailable,
            ScenarioContext scenarioContext) throws InterruptedException {
        String addDiscountValue = "(//input[@class=\"numbervalid\"])[2]";
        waitUntilElementIsDisplayed(mrpAmt);
        String mrp = "";
        if (driver.findElement(mrpAmt).getTagName().equals("select")) {
            Select select = new Select(driver.findElement(mrpAmt));
            mrp = select.getFirstSelectedOption().getText();
        } else if (driver.findElement(mrpAmt).getTagName().equals("input")) {

            mrp = getValueFromTextBox(driver.findElement(mrpAmt));
        }

        if (userType.equals(UserType.KOOVER_BRANCH)) {
            clickOnElement(addCharges);
            try {
                new WebDriverWait(driver, Duration.ofMillis(500))
                        .until(ExpectedConditions.visibilityOfElementLocated(addAdditionalDisc));
            } catch (Exception e) {
                for (int i = 0; i < 3; i++) {
                    clickOnElement(addCharges);
                    Thread.sleep(500);
                    if (!isDisplayed(addAdditionalDisc)) {
                        clickOnElement(addCharges);
                        Thread.sleep(500);
                    }
                }
            }

            clickOnElement(addAdditionalDisc);
            enterTextOnElement(taxCashDiscTxtBox, "4");
            clickOnElement(taxDiscOkButton);
        }

        waitUntilElementIsDisplayed(disc);
        double descValue = Double.parseDouble(driver.findElement(disc).getAttribute("value"));

        double discTotal = 0;
        if (userType.equals(UserType.KOOVER_BRANCH)) {
            discTotal = 4 + descValue;
        } else {
            discTotal = 0 + descValue;
        }

        Thread.sleep(1000);

        String igst = "18";
        double cgstTotal = (Double.parseDouble(igst)) / 100;

        cgstTotal = cgstTotal + 1;

        double total1 = Double.parseDouble(mrp) / cgstTotal;

        double total2 = total1 - (calculatePercentage(total1, discTotal));


        total2 = Math.round(total2 * 100.0) / 100.0;

        double unitPriceValue = Double.parseDouble(getTextOnElement(unitPrice));
        double totalPriceValue = Double.parseDouble(getTextOnElement(igstTotal));

        double igstValue1 = calculatePercentage(unitPriceValue, Double.parseDouble(igst));

        double grandTotal1 = igstValue1 + totalPriceValue;
        double tcsValue = 0.0;
        if (isTcsAvailable) {
            tcsValue = 0.10;
            waitUntilElementIsDisplayed(tcsAmount);
            if (Math.round(calculatePercentage(grandTotal1, tcsValue)) == Double
                    .parseDouble(getValueFromTextBox(driver.findElement(tcsAmount)))) {
                grandTotal1 = grandTotal1 + Math.round(calculatePercentage(grandTotal1, tcsValue));
            }
        }
        waitUntilElementIsDisplayed(grandTotal);
        String total3 = driver.findElement(grandTotal).getAttribute("value");
        if ((Double.parseDouble(total3) - (Math.round(grandTotal1))) <= 0) {
            gTotal = total3;
            Thread.sleep(10000);
            scenarioContext.setInvoiceMrpAmount(mrp);
            return true;
        } else {
            gTotal = total3;
            return false;
        }

    }

    public boolean verifyTotalAmount_KooversBranchIGST(String additionalValue) throws InterruptedException {
        String addDiscountValue = "(//input[@class=\"numbervalid\"])[2]";

        waitUntilElementIsDisplayed(By.xpath(addDiscountValue));
        Thread.sleep(1500);

        waitUntilElementIsDisplayed(mrpAmt);
        Select select = new Select(driver.findElement(mrpAmt));
        String mrp = select.getFirstSelectedOption().getText();
        Thread.sleep(2000);



        waitUntilElementIsDisplayed(disc);
        double descValue = Double.parseDouble(driver.findElement(disc).getAttribute("value"));

        double discTotal = 4 + descValue;

        Thread.sleep(1000);

        String igst = "18";// getTextOnElement(cgstTaxText);

        double cgstTotal = (Double.parseDouble(igst)) / 100;

        cgstTotal = cgstTotal + 1;

        double total1 = Double.parseDouble(mrp) / cgstTotal;

        double total2 = total1 - (calculatePercentage(total1, discTotal));


        total2 = Math.round(total2 * 100.0) / 100.0;

        double unitPriceValue = Double.parseDouble(getTextOnElement(unitPrice));
        double totalPriceValue = Double.parseDouble(getTextOnElement(igstTotal));

        double igstValue1 = calculatePercentage(unitPriceValue, Double.parseDouble(igst));

        double grandTotal1 = igstValue1 + totalPriceValue;
        waitUntilElementIsDisplayed(grandTotal);
        String total3 = driver.findElement(grandTotal).getAttribute("value");
        if (Double.parseDouble(total3) == (Math.round(grandTotal1))) {
            gTotal = total3;
            Thread.sleep(10000);
            return true;
        } else {
            return false;
        }

    }

    public boolean verifyAfterApproval() throws InterruptedException {
        waitUntilElementIsDisplayed(viewgrandTotal);
        String total3 = driver.findElement(viewgrandTotal).getAttribute("value");

        
        if (Double.parseDouble(total3) - Double.parseDouble(gTotal) <= 1) {
            return true;
        } else {
            return false;
        }
    }

    public boolean enterWrongPartCode(String code) {
        boolean result = false;
        waitUntilElementIsDisplayed(partCodeTextBox);
        if (isDisplayed(partCodeTextBox)) {

            moveToElementAndClick(partCodeTextBox);
            driver.findElement(partCodeTextBox).clear();
            driver.switchTo().alert().accept();
            enterTextOnElement(partCodeTextBox, code);
            clickOnElement(partCodeSearchIcon);
            waitUntilElementIsDisplayed(wrongCodeMsg);
            if (isDisplayed(wrongCodeMsg)) {
                result = true;
            } else {
                result = false;
            }
        }
        return result;

    }

    public void selectAmountFromDropDown() throws InterruptedException {
        waitUntilElementIsDisplayed(partCodeTextBox);
        moveToElementAndClick(partCodeTextBox);
        driver.findElement(partCodeTextBox).clear();
        driver.switchTo().alert().accept();
        enterTextOnElement(partCodeTextBox, "0888084063");
        clickOnElement(partCodeSearchIcon);
        Thread.sleep(1000);
        selectFromDropDown(partBrandDropDown, "HONDA");

        waitUntilElementIsDisplayed(mrpAmt);
        moveToElementAndClick(mrpAmt);
        Select select = new Select(driver.findElement(mrpAmt));
        List<WebElement> options = select.getOptions();
        if (options.size() > 2) {
            selectFromDropDown(mrpAmt, options.get(1).getText());
        }

    }

    public void searchPartCode(String code) throws InterruptedException {
        waitUntilElementIsDisplayed(partCodeTextBox);
        moveToElementAndClick(partCodeTextBox);
        driver.findElement(partCodeTextBox).clear();
        driver.switchTo().alert().accept();
        enterTextOnElement(partCodeTextBox, code);
        clickOnElement(partCodeSearchIcon);
        Thread.sleep(1000);

    }

    public void searchPartCode_CGST_IGST(String code) throws InterruptedException {
        waitUntilElementIsDisplayed(partCodeTextBox);
        moveToElementAndClick(partCodeTextBox);
        driver.findElement(partCodeTextBox).clear();
        enterTextOnElement(partCodeTextBox, getTextOnElement(partCodeTextBox).trim());
        clickOnElement(partCodeSearchIcon);

        Thread.sleep(1000);

    }

    public boolean uncheckTheSelectedItem(String orderNo) {
        if (orderNo != null) {
            waitUntilElementIsDisplayed(selectedItemCheckBox);
            clickOnElement(selectedItemCheckBox);
            waitUntilElementIsDisplayed(By.xpath(dynamicLocators(itemCheckBox, orderNo)));
            clickOnElement(By.xpath(dynamicLocators(itemCheckBox, orderNo)));
            clickOnElement(deleteButton);

            if (verifyAlertMessage("Are you sure you want to delete?")) {
                return true;
            }
            return true;
        } else {
            return false;
        }
    }

    public void clickSaveFromActionDropDownWithOverride() throws InterruptedException {
        moveToElementAndClick(actionButton);
        clickOnElement(actionButton);
        clickOnElement(saveLink);
        Thread.sleep(2000);

        clickOnElement(actionButton);
        if (isOverRideDisplayed(overrideAndSaveButton)) {
            clickOnElement(overrideAndSaveButton);
        } else {
            clickOnElement(actionButton);
        }

    }

    public enum APPROVAL {
        L1, L2;
    }

    public enum APPROVAL_TYPE {
        BUSINESS_HEAD, FINANCIAL_HEAD, CREDIT_TEAM_USER, CEO, REGIONAL_FINANCIAL_HEAD
    }

    public void crmApprove(LoginPage loginPage, String name, ScenarioContext scenarioContext, APPROVAL approval,
            APPROVAL_TYPE approvalType) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("window.open()");
        driver.manage().deleteAllCookies();
        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                goTo(new ConfigLoader().getProperty("url"));

                String env = System.getProperty("env");
                if (env.equalsIgnoreCase(String.valueOf(Environment.STAGE))) {
                    if (approval.equals(APPROVAL.L1)) {
                        if (approvalType.equals(APPROVAL_TYPE.BUSINESS_HEAD)) {
                            loginPage.loginToApplication(
                                    new CredsLoader().getProperty("Karnataka_Bussiness_Head_username"),
                                    new CredsLoader().getProperty("Karnataka_Bussiness_Head_password"),
                                    new CredsLoader().getProperty("Karnataka_Bussiness_Head_code"));
                        }

                        if (approvalType.equals(APPROVAL_TYPE.CEO)) {
                            loginPage.loginToApplication(new CredsLoader().getProperty("CEO_username"),
                                    new CredsLoader().getProperty("CEO_password"),
                                    new CredsLoader().getProperty("CEO_code"));
                        }
                    }
                    if (approval.equals(APPROVAL.L2)) {
                        if (approvalType.equals(APPROVAL_TYPE.CREDIT_TEAM_USER)) {
                            loginPage.loginToApplication(new CredsLoader().getProperty("Credit_Team_User_username"),
                                    new CredsLoader().getProperty("Credit_Team_User_password"),
                                    new CredsLoader().getProperty("Credit_Team_User_code"));
                        }
                        if (approvalType.equals(APPROVAL_TYPE.FINANCIAL_HEAD)) {
                            loginPage.loginToApplication(new CredsLoader().getProperty("Financial_Head_username"),
                                    new CredsLoader().getProperty("Financial_Head_password"),
                                    new CredsLoader().getProperty("Financial_Head_code"));
                        }

                        if (approvalType.equals(APPROVAL_TYPE.REGIONAL_FINANCIAL_HEAD)) {
                            loginPage.loginToApplication(
                                    new CredsLoader().getProperty("Regional_Finance_Head_username"),
                                    new CredsLoader().getProperty("Regional_Finance_Head_password"),
                                    new CredsLoader().getProperty("Regional_Finance_Head_code"));
                        }

                    }

                } else if (env.equalsIgnoreCase(String.valueOf(Environment.TEST))) {
                    loginPage.loginToApplication(new CredsLoader().getProperty("username12"),
                            new CredsLoader().getProperty("password12"), new CredsLoader().getProperty("code12"));

                }

                loginPage.clickSubmit();
                Thread.sleep(2000);
                driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(5000));
                goTo(new ConfigLoader().getProperty("CONSOLIDATED_CREDIT_LOCK_APPROVE"));

                driver.navigate().refresh();
                Thread.sleep(1500);
                enterTextOnElement(searchTextbox, name);
                waitUntilElementIsDisplayed(By.xpath(dynamicLocators(approveBtn, scenarioContext.getInvoiceID())));
                clickOnElement(By.xpath(dynamicLocators(approveBtn, scenarioContext.getInvoiceID())));
                driver.switchTo().window(windowHandle);

                if (approval.equals(APPROVAL.L1)) {
                    waitUntilElementIsDisplayed(By.xpath("//textarea[@id=\"approveRemark\"]"));
                    enterTextOnElement(By.xpath("//textarea[@id=\"approveRemark\"]"), "demo test");
                    clickOnElement(approveOkButton);
                    wait.until(ExpectedConditions.alertIsPresent());
                    driver.switchTo().alert().accept();
                    Thread.sleep(1000);
                    driver.close();

                    driver.switchTo().window(originalWindow);
                    driver.navigate().refresh();

                } else {
                    enterTextOnElement(approveRemark, "demo test");
                    waitUntilElementIsDisplayed(By.xpath("//input[@onclick=\"giveApproval()\"]"));
                    clickOnElement(By.xpath("//input[@onclick=\"giveApproval()\"]"));
                    wait.until(ExpectedConditions.alertIsPresent());
                    driver.switchTo().alert().accept();
                    Thread.sleep(1000);
                    driver.close();

                    driver.switchTo().window(originalWindow);

                    driver.navigate().refresh();
                    driver.navigate().refresh();

                    Thread.sleep(3000);

                    driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(5000));
                    waitUntilElementIsDisplayed(
                            By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));
                    clickOnElement(By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));
                }


            }
        }
    }

    public void clickSaveLinkFromActionDropDown() throws InterruptedException {

        clickOnElement(actionButton);
        Thread.sleep(500);
        for (int i = 0; i < 2; i++) {
            if (!isDisplayed(saveLink)) {
                clickOnElement(actionButton);
                Thread.sleep(700);
                break;
            } else {
                break;
            }
        }

        clickOnElement(saveLink);
        Thread.sleep(700);

    }

    public void clickHoldFromActionDropDown(ScenarioContext scenarioContext) throws InterruptedException {
        clickOnElement(actionButton);
        Thread.sleep(500);
        for (int i = 0; i < 2; i++) {
            if (!isDisplayed(holdInvoice)) {
                clickOnElement(actionButton);
                Thread.sleep(700);
                break;
            } else {
                break;
            }
        }
        clickOnElement(holdInvoice);
        Thread.sleep(700);

    }

    public void clickCreateInvoiceFromHoldInvoice(ScenarioContext scenarioContext)
    {
        wait.until(ExpectedConditions.alertIsPresent());
        String msg = driver.switchTo().alert().getText();
        if (msg.equals("Your Invoice is Hold.")) {
            driver.switchTo().alert().accept();
        }
        scenarioContext.setInvoiceID(new DbExecutor().fetchInvoiceId(scenarioContext.getOrderId()));
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));
    }

    public void clickDeleteHoldInvoice(ScenarioContext scenarioContext)
    {
        scenarioContext.setInvoiceID(new DbExecutor().fetchInvoiceId(scenarioContext.getOrderId()));
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(deleteHoldInvoice, scenarioContext.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(deleteHoldInvoice, scenarioContext.getInvoiceID())));
        wait.until(ExpectedConditions.alertIsPresent());
        String deleteMsg = driver.switchTo().alert().getText();
        if (deleteMsg.equals("Are you sure you want to delete the Hold Invoice?")) {
            driver.switchTo().alert().accept();
        }

        wait.until(ExpectedConditions.alertIsPresent());
        String deleteSuccessMsg = driver.switchTo().alert().getText();
        if (deleteSuccessMsg.equals("Hold Invoice successfully deleted.")) {
            driver.switchTo().alert().accept();
        }

        goTo("http://192.168.1.136:8080/kstage/webapp_kb/templates/invoice/sales-order-kar/consolidated_invoiceinq_ecom_new_admin.html");
    }



    public boolean verifyErrorMessage(int data)
    {
        boolean result = false;
        waitForAllElementIsDisplayed(errorMessage);
        List<WebElement> msgs = driver.findElements(errorMessage);
        if(data==3) {
            if (msgs.size() == 3) {
                result = true;
            } else {
                result = false;
            }
        }
        if(data==2) {
            if (msgs.size() == 2) {
                result = true;
            } else {
                result = false;
            }
        }

        if(data==1) {
            if (msgs.size() == 1) {
                result = true;
            } else {
                result = false;
            }
        }
        return result;

    }

    public void clickSaveFromActionDropDown() throws InterruptedException {

        clickOnElement(actionButton);
        Thread.sleep(500);
        for (int i = 0; i < 2; i++) {
            if (!isDisplayed(saveLink)) {
                clickOnElement(actionButton);
                Thread.sleep(700);
                break;
            } else {
                break;
            }
        }
        clickOnElement(saveLink);
        Thread.sleep(700);

        clickOnElement(actionButton);
        Thread.sleep(500);
        for (int i = 0; i < 2; i++) {
            if (!isOverRideDisplayed(overrideAndSaveButton)) {
                clickOnElement(actionButton);
                Thread.sleep(700);
            } else {
                break;
            }
        }
        if (isOverRideDisplayed(overrideAndSaveButton)) {
            clickOnElement(overrideAndSaveButton);
        } else {
            clickOnElement(actionButton);
        }
        Thread.sleep(2000);


    }



    public void createTOD(LoginPage loginPage, ScenarioContext scenarioContext) throws InterruptedException {
        CredsLoader credsLoader = new CredsLoader();
        String originalWindow = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("window.open()");
        driver.manage().deleteAllCookies();


        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);

                goTo(new ConfigLoader().getProperty("url"));

                loginPage.loginToApplication(credsLoader.getProperty("Sales_Analyst_username"),
                        credsLoader.getProperty("Sales_Analyst_password"), credsLoader.getProperty("code"));
                loginPage.clickSubmit();
                Thread.sleep(1000);
                driver.navigate().refresh();

                goTo(new ConfigLoader().getProperty("INVOICE_TOD"));
                enterTextOnElement(invoiceTextbox,scenarioContext.getInvoicenumberValue());
                clickOnElement(searchButton);
                clickOnElement(By.xpath(dynamicLocators(viewInvoiceTOD,scenarioContext.getInvoiceID())));
            }
        }
    }

    public void crmApprove(LoginPage loginPage, String name, ScenarioContext scenarioContext)
            throws InterruptedException {
        CredsLoader credsLoader = new CredsLoader();
        String originalWindow = driver.getWindowHandle();
        ((JavascriptExecutor) driver).executeScript("window.open()");
        driver.manage().deleteAllCookies();


        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);

                goTo(new ConfigLoader().getProperty("url"));

                loginPage.loginToApplication(credsLoader.getProperty("credit_lockusername"),
                        credsLoader.getProperty("creditlock_password"), credsLoader.getProperty("code"));
                loginPage.clickSubmit();
                Thread.sleep(1000);
                driver.navigate().refresh();
                goTo(new ConfigLoader().getProperty("CONSOLIDATED_CREDIT_LOCK_APPROVE"));


                Thread.sleep(500);
                enterTextOnElement(searchTextbox, name);
                waitUntilElementIsDisplayed(By.xpath(dynamicLocators(approveBtn, scenarioContext.getInvoiceID())));
                clickOnElement(By.xpath(dynamicLocators(approveBtn, scenarioContext.getInvoiceID())));
                driver.switchTo().window(windowHandle);
                enterTextOnElement(approveRemark, "demo test");
                clickOnElement(approveOkButton);
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();
                Thread.sleep(1000);
                driver.close();
                break;
            }
        }
        driver.switchTo().window(originalWindow);

        driver.navigate().refresh();
        driver.navigate().refresh();
        Thread.sleep(3000);
        enterTextOnElement(searchTextbox, name);
        Thread.sleep(900);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(createInvoiceButton, scenarioContext.getInvoiceID())));

    }

    public void crmApprove_IGST(LoginPage loginPage, String name, ScenarioContext context) throws InterruptedException {
        ((JavascriptExecutor) driver).executeScript("window.open()");
        driver.manage().deleteAllCookies();

        String originalWindow = driver.getWindowHandle();
        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                goTo(new ConfigLoader().getProperty("url"));



                loginPage.loginToApplication(new CredsLoader().getProperty("username2"),
                        new CredsLoader().getProperty("password2"), new CredsLoader().getProperty("code2"));

                loginPage.clickSubmit();
                Thread.sleep(1500);
                goTo(new ConfigLoader().getProperty("CONSOLIDATED_CREDIT_LOCK_APPROVE"));
                enterTextOnElement(searchTextbox, name);
                clickOnElement(By.xpath(dynamicLocators(approveBtn, context.getInvoiceID())));
                enterTextOnElement(approveRemark, "demo test");
                clickOnElement(approveOkButton);
                wait.until(ExpectedConditions.alertIsPresent());
                driver.switchTo().alert().accept();
                Thread.sleep(1000);
                driver.close();
                break;
            }
        }
        driver.switchTo().window(originalWindow);

        driver.navigate().refresh();
        driver.navigate().refresh();
        Thread.sleep(3000);
        selectFromDropDown(companyBranchDropDown, "KRSV Innovative Auto Solutions Pvt. Ltd (Delhi)");
        clickOnElement(searchButton);
        enterTextOnElement(searchTextbox, name);
        Thread.sleep(900);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(createInvoiceButton, context.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(createInvoiceButton, context.getInvoiceID())));

    }

}
