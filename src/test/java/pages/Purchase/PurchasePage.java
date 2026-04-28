package pages.Purchase;

import api.applicationApi.GRNCreationApi;
import context.ScenarioContext;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.BasePage;
import scenarios.stepDefinitions.GSTFilingUpdate.GSTFilingUpdateStepDef;
import scenarios.stepDefinitions.Purchase.InvoiceList_step;

import java.awt.*;
import java.time.Duration;
import java.util.List;

public class PurchasePage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By purchase_dropdown = By.xpath("//h4//b[text()='Purchase']");
    private final By purchase_order = By.xpath("//b[normalize-space()='Purchase Order']");
    private final By PO_List_Manager = By.xpath("//th[text()='PO List Manager']");
    private final By Invoice_List = By.xpath("//th[text()='Invoice List']");
    private final By CompanyBranch = By.id("companyBranchDL");
    private final By Vendor = By.id("vendorDL");
    private final By Search = By.id("search");
    private final By Invoice_No = By.id("vendorNum");
    private final String View = "//td[.='%s']/following-sibling::td[7]//i";
    private final String editAdmin = "//td[.='%s']/following-sibling::td[7]//i";
    private final By Update = By.xpath("//table[@id='invoicemyTable']/tbody/tr/td/input[1]");
    private final By Return_Type = By.id("returnType");
    private final By Return_Quantity = By.id("returnItemQty");
    private final By Rack_Number = By.xpath("//select[@id='racknumber']");
    private final By Return_Comments = By.id("txtReturnComments");
    private final By Return_Save_Button = By.id("txtinvoiceItemReturn");
    private final By Return_Edit_Button = By.xpath("(//table[@id='returnItem']/tr/td/i)[1]");
    private final By Return_type = By.id("returnType");
    private final By Return_Delete_Button = By.id("delete-menuItem");
    private final By update_button = By.xpath("(//input[@value='Update'])[1]");
    private final By selectDropdown = By.name("companyBranchDL");
    private final By searchPurchase = By.id("searchPO");
    private final By GrnNumber = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[3]");
    private final By viewPurchaseInvoice = By.xpath("//h2[normalize-space()='View Purchase Invoice']");
    private final By CloseBtn = By.id("popupdeleteMaterial");
    private final By ApproveNumber = By.xpath("(//input[@id='InvoiceNum'])[1]");
    private final By clickSearchNum = By.xpath("(//input[@id='search'])[1]");
    private final By clickcheck = By.xpath("//input[@class='checkAll']");
    private final String ClickApprove = "//td[contains(.,'%s')]/..//td//input[@value='Approve']";
    private final By Entertext = By.id("approveRemark");
    private final By TextEnter = By.id("rejectRemark");
    private final By clickok = By.xpath("//input[@id='okButton']");
    private final By rejectClickok = By.xpath("//input[@id='deleteOkButton']");
    private final String VendorInvoiceList = "//td[text()='%s']";
    private final String ClickReject = "//td[contains(.,'%s')]/..//td//input[@value='Reject']";
    private final By searchField = By.xpath("//input[@id='myInput']");
    private final String checkbox = "//td[contains(.,'%s')]/..//td//input[@type='checkbox']";
    private final By approveErrorMsg = By.xpath("//p[.='Please select at least one invoice to approve.']");
    private final By rejectErrorMsg = By.xpath("//p[.='Please select at least one invoice to reject.']");
    private final String mrpField = "//input[@value='%s']/../following-sibling::td[5]//input";
    private final String taxAbleField = "//input[@value='%s']/../following-sibling::td[6]//input";
    private final String pdField = "//input[@value='%s']/../following-sibling::td[7]//input";
    private final String unitPriceField = "//input[@value='%s']/../following-sibling::td[8]//input";
    private final String totalOfLineItem = "//input[@value='%s']/../following-sibling::td[11]//input";
    private final String orderQnty = "//input[@value='%s']/../following-sibling::td[4]//input";
    private final String csgsTaxField = "//input[@value='%s']/../following-sibling::td[9]//td[2]";
    private final String sgstTaxField = "//input[@value='%s']/../following-sibling::td[10]//td[2]";
    private final By taxSegment = By.xpath("//td[.='CGST']");
    private final By taxSelect = By.xpath("(//select[@class='selectoptionfordescriptionlist'])[1]");
    private final By addCharge = By.id("dropdownMenuLink");
    private final By invoice = By.id("invoiceNumber");
    private final String length="maxlength";
    private final By mrpFieldPath= By.xpath("(//input[@class='numbervalidation'])[2]");
    private final By taxableFieldPath= By.xpath("(//input[@class='numbervalidation'])[3]");
    private final By pdFieldPath= By.xpath("(//input[@class='numbervalidation'])[4]");


    public void redirect(String val) {
        driver.navigate().to(val);
    }

    public void searchTxtField(String grnNumber) {
        enterTextOnElement(searchField, grnNumber);
    }

    public void clickNumber(String val) {
        waitFor();
//        enterTextOnElement(ApproveNumber, GSTFilingUpdateStepDef.Invoicenum);
//        clickOnElement(clickSearchNum);

        String check = dynamicLocators(checkbox, GSTFilingUpdateStepDef.Invoicenum);
        scrollToElement(By.xpath(check));
        waitFor();
        String approveBtn = dynamicLocators(ClickApprove, GSTFilingUpdateStepDef.Invoicenum);
        clickElementUsingJS(By.xpath(approveBtn));
        isDisplayed(approveErrorMsg);
        // clickOnElement(By.xpath(check));
        clickElementUsingJS(By.xpath(check));
        waitFor();
        clickElementUsingJS(By.xpath(approveBtn));
        waitFor();
        enterTextOnElement(Entertext, val);
        clickOnElement(clickok);
    }

    public void clickNumberdiffB(String val) {
        waitFor();
//        enterTextOnElement(ApproveNumber, InvoiceList_step.invoicenum);
//        clickOnElement(clickSearchNum);
        String check = dynamicLocators(checkbox, InvoiceList_step.invoicenum);
        scrollToElement(By.xpath(check));
        waitFor();
        clickElementUsingJS(By.xpath(check));
        waitFor();
        String approveBtn = dynamicLocators(ClickApprove, InvoiceList_step.Invoicenum);
        clickElementUsingJS(By.xpath(approveBtn));
        waitFor();
        enterTextOnElement(Entertext, val);
        clickOnElement(clickok);
    }


    public void rejectApprove(String val) {
//        enterTextOnElement(ApproveNumber, GSTFilingUpdateStepDef.Invoicenum);
//        clickOnElement(clickSearchNum);
        String check = dynamicLocators(checkbox, GSTFilingUpdateStepDef.invoicenum);
        waitFor();
        scrollToElement(By.xpath(check));
        waitFor();
        String rejectBtn = dynamicLocators(ClickReject, GSTFilingUpdateStepDef.invoicenum);
        clickElementUsingJS(By.xpath(rejectBtn));
        isDisplayed(rejectErrorMsg);
        clickElementUsingJS(By.xpath(check));
        waitFor();
        clickElementUsingJS(By.xpath(rejectBtn));
//        clickOnElement(ClickReject);
        waitFor();
        enterTextOnElement(TextEnter, val);
        clickOnElement(rejectClickok);

    }

    public void ClickButton() {
        clickOnElement(CloseBtn);
    }

    public PurchasePage(WebDriver driver) {
        super(driver);
    }

    public void ClickPurchaseSearch() {
        clickOnElement(searchPurchase);
    }

    public void selectcompanylist(String val) {
        selectFromDropDown(selectDropdown, val);
    }

    public void hamburgerIcon() {
        clickElementUsingJS(icon);
    }

    public void purchaseModule()
    {
        clickElementUsingJS(purchase_dropdown);
    }
    public void purchaseOrderModule()
    {
        clickElementUsingJS(purchase_order);
    }


    public void clickInvoicelist() {

        clickElementUsingJS(Invoice_List);
    }

    public void clickPoListManager() {
        waitFor();
        scrollToElement(PO_List_Manager);
        clickOnElement(PO_List_Manager);

    }

    public void enterMandatoryDetails(String Company_Branch) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        clickOnElement(Search);
    }

    public void enterMandatoryVendorDetails(String Company_Branch, String vendor) throws InterruptedException {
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

    public void enterVendorInvoiceDetails(String Company_Branch, String Invoice_no) {
        selectFromDropDown(CompanyBranch, Company_Branch);
        enterTextOnElement(Invoice_No, Invoice_no);
        clickOnElement(Search);

    }

    public void clickViewButton(String grnNumber) {
        waitFor();
        String viewBtn = dynamicLocators(View, grnNumber);
        clickOnElement(By.xpath(viewBtn));

    }

    public void updateButton(String Alert_Message, String Alert_message) {
        clickOnElement(Update);
        try {
            clickOnElement(Return_Delete_Button);
            verifyAlertMessage(Alert_Message);
            verifyAlertMessage(Alert_message);
            waitFor();
            clickOnElement(Update);
        } catch (Exception e) {

        }

    }

    public void updateIcon() {
        clickOnElement(update_button);

    }

    public void itemReturnStatus(String returnType, String returnQuantity, String returnComments) {
        selectFromDropDown(Return_Type, returnType);
        enterTextOnElement(Return_Quantity, returnQuantity);
        selectFromDropDownByIndex(Rack_Number, 2);
        enterTextOnElement(Return_Comments, returnComments);

    }

    public void returnItemSaveButton() {
        clickOnElement(Return_Save_Button);

    }

    public void returnItemEditButton() {
        clickOnElement(Return_Edit_Button);
    }

    public void returnTypeEdit(String returntype) {
        selectFromDropDown(Return_type, returntype);

    }

    public void returnTypeDelete() {
        clickOnElement(Return_Delete_Button);
    }

    public String GrnNumber() {
        return getTextOnElement(GrnNumber);

    }

    public boolean viewPurchaseInvoice() {
        return isElementDisplayed(viewPurchaseInvoice);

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

    public void editButtonInAdmin(String grNumber) {
        String edit = dynamicLocators(editAdmin, grNumber);
        clickOnElement(By.xpath(edit));
    }

    String mrps;
    String taxable;
    String purchaseDiscountPath;
    String unitPricePath;
    String orderQntyPath;
    String cgstTaxAmountPath;
    String sgstTaxAmoountPath;
    String totalOfLineItemPath;
    double mrpPriceDouble;
    double purchaseDis;

    public void calculationInEditPurchase() {
        String matCod = GRNCreationApi.Matcode;
        String mrpPrice = GRNCreationApi.mrp;
        purchaseDis = Double.parseDouble(GRNCreationApi.pd);
        mrpPriceDouble = Double.parseDouble(mrpPrice);
        String partCode = " " + matCod;
        mrps = dynamicLocators(mrpField, partCode);
        String value = getAttributeValue(By.xpath(mrps), "value");
        double actual = roundDouble(Double.parseDouble(value), 2);
        Assert.assertEquals(actual, mrpPriceDouble);
        double taxValue;
        if (isDisplayed(taxSegment)) {
            String tax = selectedOption(taxSelect);

            taxValue = (roundDouble(Double.parseDouble(tax), 2)) * 2;
        } else {
            String tax = selectedOption(taxSelect);
            taxValue = (roundDouble(Double.parseDouble(tax), 2));
        }
        double taxableCal = roundDouble((1 + (taxValue / 100)), 2);
        double taxableAmount = roundDouble((actual / taxableCal), 2);
        taxable = dynamicLocators(taxAbleField, partCode);
        String taxAbleAmountFromField = getAttributeValue(By.xpath(taxable), "value");
        double taxAbleFieldAmount = roundDouble(Double.parseDouble(taxAbleAmountFromField), 2);
        Assert.assertEquals(taxAbleFieldAmount, taxableAmount);
        purchaseDiscountPath = dynamicLocators(pdField, partCode);
        String pdOnField = getAttributeValue(By.xpath(purchaseDiscountPath), "value");
        double purchaseDiscountOnField = roundDouble(Double.parseDouble(pdOnField), 2);
        Assert.assertEquals(purchaseDiscountOnField, purchaseDis);
        double unitPrice = roundDouble(taxableAmount - (taxableAmount * (purchaseDis / 100)), 2);
        unitPricePath = dynamicLocators(unitPriceField, partCode);
        String unitPriceField = getAttributeValue(By.xpath(unitPricePath), "value");
        double unitPriceOnField = roundDouble(Double.parseDouble(unitPriceField), 2);
        Assert.assertEquals(unitPriceOnField, unitPrice);
        orderQntyPath = dynamicLocators(orderQnty, partCode);
        String orderQntyFromField = getAttributeValue(By.xpath(orderQntyPath), "value");
        int Qnty = Integer.parseInt(orderQntyFromField);
        if (isDisplayed(taxSegment)) {
            cgstTaxAmountPath = dynamicLocators(csgsTaxField, partCode);
            double csgstTaxAmoount = roundDouble(Double.parseDouble(getTextOnElement(By.xpath(cgstTaxAmountPath))), 2);
            double caculatedcgstAmont = roundDouble((unitPrice * ((taxValue / 2) / 100)) * Qnty, 2);
            Assert.assertEquals(csgstTaxAmoount, caculatedcgstAmont);
            sgstTaxAmoountPath = dynamicLocators(sgstTaxField, partCode);
            double sgstTaxAmoount = roundDouble(Double.parseDouble(getTextOnElement(By.xpath(sgstTaxAmoountPath))), 2);
            Assert.assertEquals(sgstTaxAmoount, caculatedcgstAmont);
        } else {
            cgstTaxAmountPath = dynamicLocators(csgsTaxField, partCode);
            double csgstTaxAmoount = roundDouble(Double.parseDouble(getTextOnElement(By.xpath(cgstTaxAmountPath))), 2);
            double caculatedcgstAmont = roundDouble((unitPrice * (taxValue / 100)) * Qnty, 2);
            Assert.assertEquals(csgstTaxAmoount, caculatedcgstAmont);
        }

        double totalAmountOfLineItem = roundDouble(unitPrice * Qnty, 2);
        totalOfLineItemPath = dynamicLocators(totalOfLineItem, partCode);
        double totalOfLineItemOnField = roundDouble(Double.parseDouble(getAttributeValue(By.xpath(totalOfLineItemPath), "value")), 2);
        Assert.assertEquals(totalOfLineItemOnField, totalAmountOfLineItem);
    }

    public void crossCheckingCalculation(String taxRate, String mrp, String purchaseDiscount, String alert) {
        selectByVisibleText(taxSelect, taxRate);
        clearTextFromTextboxUsingJs(By.xpath(mrps));
        enterTextOnElementWithoutClear(By.xpath(mrps), mrp);
        clickOnElement(By.xpath(taxable));
        waitFor();
        double cTax = Double.parseDouble(taxRate);
        double price = Double.parseDouble(mrp);
        double taxableAmount;
        if (isDisplayed(taxSegment)) {
            double taxableCal = roundDouble((1 + ((cTax * 2) / 100)), 2);
            taxableAmount = roundDouble((price / taxableCal), 2);
            String taxAbleAmountFromField = getAttributeValue(By.xpath(taxable), "value");
            double taxAbleFieldAmount = roundDouble(Double.parseDouble(taxAbleAmountFromField), 2);
            Assert.assertEquals(taxAbleFieldAmount, taxableAmount);
        } else {
            double taxableCal = roundDouble((1 + (cTax / 100)), 2);
            taxableAmount = roundDouble((price / taxableCal), 2);
            String taxAbleAmountFromField = getAttributeValue(By.xpath(taxable), "value");
            double taxAbleFieldAmount = roundDouble(Double.parseDouble(taxAbleAmountFromField), 2);
            Assert.assertEquals(taxAbleFieldAmount, taxableAmount);
        }

        String pdOnField = getAttributeValue(By.xpath(purchaseDiscountPath), "value");
        double purchaseDiscountOnField = roundDouble(Double.parseDouble(pdOnField), 2);
        Assert.assertEquals(purchaseDiscountOnField, purchaseDis);
        double unitPrice = roundDouble(taxableAmount - (taxableAmount * (purchaseDis / 100)), 2);
        String unitPriceField = getAttributeValue(By.xpath(unitPricePath), "value");
        double unitPriceOnField = roundDouble(Double.parseDouble(unitPriceField), 2);
        Assert.assertEquals(unitPriceOnField, unitPrice);
        clearTextFromTextboxUsingJs(By.xpath(purchaseDiscountPath));
        enterTextOnElement(By.xpath(purchaseDiscountPath), purchaseDiscount);
        double changedPurchaseDiscount = Double.parseDouble(purchaseDiscount);
        clickOnElement(By.xpath(unitPricePath));
        double unitPrice1 = roundDouble(taxableAmount - (taxableAmount * (changedPurchaseDiscount / 100)), 2);
        String unitPriceField1 = getAttributeValue(By.xpath(unitPricePath), "value");
        double unitPriceOnField1 = roundDouble(Double.parseDouble(unitPriceField1), 2);
        Assert.assertEquals(unitPriceOnField1, unitPrice1);
    }

    public String invoiceFiledValid()
    {
        String text = getEnteredTextFromInputField(Invoice_No);
        return text;
    }

    public void enterInvoiceNo(String invoiceNo)
    {
        enterTextOnElement(Invoice_No, invoiceNo);
    }
    public int maxlengthVendorInvoiceNumberField()
    {
        String text = getEnteredTextFromInputField(Invoice_No);
        int size = text.length();
        return size;
    }
    public String getVendorInvoiceNumberField()
    {
        String max = getAttributeValue(Invoice_No, length);
        return max;
    }

    public String getMaxLimitMrpField()
    {
        String mrpMax = getAttributeValue(mrpFieldPath, length);
        return mrpMax;
    }
    public String getMaxLimitTaxableField()
    {

        String taxableMax = getAttributeValue(taxableFieldPath, length);
        return taxableMax;
    }
    public String getMaxLimitPdField()
    {
        String pdMax = getAttributeValue(pdFieldPath, length);
        return pdMax;
    }

    public void enterValueIntoMrp(String mrp)
    {
        clearTextFromTextboxUsingJs(mrpFieldPath);
        enterTextOnElementWithoutClear(mrpFieldPath, mrp);
    }
    public void enterValueIntoTaxable(String taxableAmount)
    {
        clearTextFromTextboxUsingJs(taxableFieldPath);
        clickOnElement(taxableFieldPath);
        waitFor();
        enterTextOnElement(taxableFieldPath, taxableAmount);
    }
    public void enterValueIntoMpd(String pd)
    {
        Actions actions = new Actions(driver);
        clearTextFromElement(pdFieldPath);
        actions.click(driver.findElement(pdFieldPath)).perform();
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();
        enterTextOnElementWithoutClear(pdFieldPath, pd);
        waitFor();
    }

    public int getValueFromMrpField()
    {
        String text = getEnteredTextFromInputField(mrpFieldPath);
        int size = text.length();
        return size;
    }
    public int getValueFromTaxableField()
    {
        String text = getEnteredTextFromInputField(taxableFieldPath);
        System.out.println("Amount "  +text);
        int size = text.length();
        System.out.println("Amount size"  +size);
        return size;
    }
    public int getValueFromPdField()
    {
        String text = getEnteredTextFromInputField(pdFieldPath);
        int size = text.length();
        System.out.println("Percentage "+text);
        System.out.println("Percentage size "+size);
        return size;
    }
    public String getTextValueFromMrpField()
    {
        String text = getEnteredTextFromInputField(mrpFieldPath);
        return text;
    }
    public String getTextValueFromTaxableField()
    {
        String text = getEnteredTextFromInputField(taxableFieldPath);
        return text;
    }
    public String getTextValueFromPdField()
    {
        String text = getEnteredTextFromInputField(pdFieldPath);
        return text;
    }
}