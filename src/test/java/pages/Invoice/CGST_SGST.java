package pages.Invoice;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.plugin.event.Node;
import org.apache.commons.compress.utils.ExactMath;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import utilities.ConfigLoader;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CGST_SGST extends BasePage {
    private final By invoice = By.xpath("//h4//b[text()='Invoice']");
    private final By cgst_sgst = By.xpath("//th[text()='CGST-SGST(MANAGER)']");
    private final By holdInvoiceButton = By.xpath("//th[text()='Hold Invoice Inq (admin)']");
    private final By fromHoldDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toHoldDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By paymentTypeDropDown = By.id("paymentType");
    private final By customerTextbox = By.xpath("//input[@id=\"customerDL\"]");
    // private final String customer = "//ul//li//div[contains(text(),'%s')]";
    private final String customer = "//ul//li//div[text()='%s']";
    private final By newInvoiceButton = By.xpath("//input[@value=\"New Invoice\"]");
    private final String creditPaymentType = "CREDIT";
    private final By billingBranchDropDown = By.xpath("//select[@id=\"billingBranchDL\"]");
    private final String codPaymentType = "COD";
    private final By billingBranch = By.id("fromwhDL");
    private final String krsvBillingBranch = "KRSV Innovative Auto Solutions Pvt. Ltd";
    // public static final String igstDelhi = "KRSV Innovative Auto Solutions Pvt.
    // Ltd (Delhi)";
    private final By categoryNameList = By
            .xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr//td[4]");
    private String productCode = "//table[@id=\"invoicemyTable\"]//tr[%s]//td//div//input";
    private String orderNo = "//input[@value='%s']/../../preceding-sibling::td[2]";
    private final By actionButton = By.xpath("(//*[@id=\"dropdownMenuLink\"])[1]");
    private final By deleteButton = By.xpath("//a[text()='Delete Order']");
    private final By selectAllCheckBox = By.xpath("//input[@id='txt_ALL']");
    private final String deleteItemCheckBox = "//input[@value='%s']/../preceding-sibling::td//input";
    private final By deleteOrderItemOkButton = By.xpath("(//input[@id=\"btnAddMaterialItem\" and @value=\"Ok\"])[2]");
    private final String qtyTextBox = "//input[@value='%s']/../../following-sibling::td[6]";
    private final String matCodEAddMaterialTable = "//table[@id='myTable']//td[contains(text(),' %s ')]";
    private final String addQtyTextbox = "//table[@id='myTable']//td[contains(text(),' %s ')]/following-sibling::td[3]";
    private final By addMaterialOkButton = By.xpath("(//input[@id=\"btnAddMaterialItem\"])[2]");
    public String productCodeData, OrderNumberData;
    private By stockTaxValue = By.xpath("(//td[@testid=\"avlqty\"]/preceding-sibling::td[2])[1]");
    private final By stackQtyTextbox = By.xpath("(//input[contains(@id,'txtOrderQty')])[1]");
    private final By deleteItemPopUpTitle = By.xpath("//h3[text()='Delete Order Items']");
    private final By addCharges = By.xpath("//a[text()='Add Charges']");
    private final By addPkgCharges = By.xpath("//a[text()='Add Packing Charges']");
    private final By addFrightCharges = By.xpath("//a[text()='Add Freight Charges']");
    private final By saveButton = By.xpath("//a[text()='Save']");
    private final By overrideAndSaveButton = By.xpath("//a[text()='Override And Save']");
    private final By getApproval = By.xpath("//input[@name=\"getApprovedButton\"]");
    private final By frightCharges = By
            .xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[3]//td[13]//input");
    private final By updateItemAmt = By
            .xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[1]//td[13]//input");
    private final By fromDate = By.xpath("//input[@id=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@id='searchDateTo']");
    private final By companyBranch = By.xpath("//select[@id=\"companyBranchDL\"]");
    public final By creditLockTitle = By.xpath("//h4[text()='Credit Lock Approve']");
    private final By customerName = By.xpath("//table[@id='myTable']//tbody/tr[1]/td[1]");

    private String approveCrediLockButton = "//tr[@testid='%s']//input[@value='Approve']";
    private final By confirmationPopupTitle = By.xpath("(//h3[text()='Confirmation'])[2]");
    private final By confirmationTextArea = By.xpath("//textarea[@id=\"approveRemark\"]");
    private final By confirmationPopupOkButton = By.xpath("//form[@id=\"Confirmation\"]//td//input[@value=\"OK\"]");
    public final String confirmationPopUpMsg = "Invoice Approved Successfully.";
    private final By createButtons = By.xpath("//input[@value=\"Create Invoice\"]");
    public String invoiceList = "(//input[@value='Create Invoice'])[%s]";
    public final By invoiceNoTextbox = By.xpath("//input[@name=\"inqnum1\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By insuranceSearch = By.xpath("//input[@value=\"search\"]");
    private final By totalPrice = By.xpath("//td[contains(text(),'INVOICED')]/preceding-sibling::td[1]");
    private final By igstTotalPrice = By.xpath("(//table[@id=\"invoicemyTable\"])[2]//tbody//tr[1]//td[13]");
    private final By pkgPrice = By.xpath("(//table[@id=\"invoicemyTable\"])[2]//tbody//tr[2]//td[15]");
    private final By igstPkgPrice = By.xpath("(//table[@id=\"invoicemyTable\"])[2]//tbody//tr[2]//td[13]");
    private final By frightPrice = By.xpath("(//table[@id=\"invoicemyTable\"])[2]//tbody//tr[3]//td[15]");
    private final By igstFrightPrice = By.xpath("(//table[@id=\"invoicemyTable\"])[2]//tbody//tr[3]//td[13]");
    private final By subTotal = By.xpath("//label[@id=\"txtsubTotalAmtPrint\"]//b");

    private final By cgst1 = By.xpath("(//td[@class=\"tblrghtalgn\"]//b)[2]");
    private final By cgst2 = By.xpath("(//td[@class=\"tblrghtalgn\"]//b)[3]");
    private final By sgst1 = By.xpath("(//td[@class=\"tblrghtalgn\"]//b)[4]");
    private final By sgst2 = By.xpath("(//td[@class=\"tblrghtalgn\"]//b)[5]");
    private final By igstGrandTotal = By.xpath("//td[@colspan=\"10\"]//b[contains(text(),'IGST')]");
    private final By tcsAmt = By.xpath("(//label[@id=\"txtpromoTotalPrint\"]//b)[2]");
    private final By promotionAmt = By.xpath("(//label[@id=\"txtpromoTotalPrint\"]//b)[1]");
    private final By grandTotal = By.xpath("//label[@id=\"txtgrandTotalPrint\"]");
    public double subTotalAmount;
    private final By editButton = By.xpath("//i[@class=\"fa fa-pencil fontpenc\"]");
    private final By consolidatedInvoiceEdit = By.xpath("//td//i[@class=\"fa fa-pencil fontpenc\"]");
    private final By mrp = By.xpath("//input[contains(@name,'itemMrp-')]");

    private final By igstMrp = By
            .xpath("(//table[@id=\"invoicemyTable\"]//tr[1]//td//input[@class=\"numbervalid\"])[1]");
    private final By consolidatedMrp = By.xpath("((//td[text()='INVOICED'])[1]/preceding-sibling::td)[15]");
    private final By consolidatedPkgCharges = By.xpath("((//td[text()='INVOICED'])[2]/preceding-sibling::td)[15]");
    private final By viewButton = By.xpath("(//i[@class=\"fa fa-eye fonteye\"])[1]");
    private String invoiceViewButton = "//tr[@testid='%s']//i[contains(@onclick,'viewInvoice')]";
    private final By updateButton = By.xpath("//a[contains(text(),'Update')]");
    private final By deliveredButton = By.xpath("(//a[text()=\"DELIVERED\"])");
    private final By returnButton = By.xpath("(//a[text()=\"RETURNED\"])");
    private final By updateItemStatusTitle = By.xpath("//h3[text()='Update Item status']");
    private final By saveItemButton = By.xpath("//input[@id=\"txtinvoiceItemStatus\"]");
    private final By itemStatus = By.xpath("//a[text()='Update']/../../preceding-sibling::td[1]");
    private final By returnComment = By.xpath("//textarea[@id=\"txtReturnComments\"]");
    private final By returnQty = By.xpath("//input[@id=\"returnItemQty\"]");
    private final By returnAmt = By.xpath("//input[@id=\"returnAmt\"]");
    private final By returnSaveButton = By.xpath("//input[@id=\"txtinvoiceItemReturn\"]");
    private final By returnItemStatus = By.xpath("//h3[text()=\"Return Item status\"]");
    private final By returnType = By.xpath("//select[@id=\"returnType\"]");
    private final By rackNumber = By.xpath("//input[@id=\"racknumber\"]");
    private final By closeButton = By.xpath("//i[@id=\"popupdeleteMaterial\"]");
    private final By holdCustomerName = By.xpath("//table[@id=\"myTable\"]//tbody//tr[1]//td");
    private final By holdCustomerStatus = By.xpath("(//table[@id=\"myTable\"]//tbody//tr[1]//td)[9]");
    private final String chooseOrderId = "//input[@value='%s' and @name=\"deleteOrders\"]";
    public String itemQtyTextBox = "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[12]";
    public String consolidatedInvoiceItemQty = "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[10]";
    public By availableQty = By.xpath("//td[@testid=\"avlqty\"]");
    public By qty = By.xpath("//*[contains(@id,\"txtOrderQty\")]");
    public By cancelButton = By.xpath("(//input[ @id=\"btnAddItemCancel\"])[3]");
    public By orderQty = By.xpath("//td[@testid=\"Orderqty\"]");
    public By productCodes = By.xpath("//input[@testid=\"Productcode\"]");
    public String mrpTextBox = "//table[@id='invoicemyTable']//thead/following-sibling::tbody//tr[%s]//td[13]";
    private final By marginLockMsg = By.xpath("//p[@id=\"msgtxt\"]");
    private final By invoiceNumberValue = By.xpath("//input[@id=\"txtInvId\"]");
    private final By invoiceNo = By.xpath("//td[contains(text(),'Invoice #: ')]/following-sibling::td[2]");
    private final By frightChargesValue = By
            .xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[3]//td[13]");
    private ConfigLoader configLoader = new ConfigLoader();
    private DataProvider dataProvider = new DataProvider();
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By itemLineItems = By.xpath("(//input[@name='selectissueItems'])[2]");
    private final By itemDeleteButton = By.xpath("//input[@id=\"deleteButton\"]");
    private final By searchTextBox = By.xpath("//input[@id=\"myInput\"]");
    private final By deliveryInvoice = By.xpath("//td[text()='DELIVERED']/preceding-sibling::td[2]");

    public void Hamburger_icon() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(invoice));
                    if (isDisplayed(invoice)) {
                        break;
                    }
                } catch (Exception e) {
                    clickOnElement(icon);
                }
            }
        }

    }

    public CGST_SGST(WebDriver driver) {

        super(driver);

    }

    public void clickInvoiceButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(invoice);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(cgst_sgst));
                    if (isDisplayed(cgst_sgst)) {
                        break;
                    } else {
                        clickOnElement(cgst_sgst);
                    }
                } catch (Exception e1) {

                }
            }
        }

    }

    public void clickCGST() {
        try {
            Thread.sleep(2000);
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
            try {
                clickOnElement(cgst_sgst);
                for (int i = 0; i <= 3; i++) {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(customerTextbox));
                    if (isDisplayed(customerTextbox)) {
                        break;
                    } else {
                        clickOnElement(cgst_sgst);
                    }
                }
            } catch (Exception e) {
            }
        } catch (Exception e) {
        }
    }

    public void searchCustomer(String name) throws InterruptedException {
        enterTextOnElement(customerTextbox, name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        // actions.sendKeys(Keys.BACK_SPACE).perform();
        clickOnElement(By.xpath(dynamicLocators(customer, name)));
        clickOnElement(newInvoiceButton);
    }

    public void searchCustomer1(String code, String name) throws InterruptedException {

        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        // String id = name.split(" ")[1];

        // enterTextOnElementUsingJS(customerTextbox, name+" ");
        enterTextOnElementUsingJS(customerTextbox, code + " ");
        actions.click(driver.findElement(customerTextbox)).perform();
        Thread.sleep(1500);
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();

        Thread.sleep(1000);

        System.out.println("*****************" + dynamicLocators(customer, name));
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(customer, name)));
        clickOnElement(By.xpath(dynamicLocators(customer, name)));
        // clickOnElement(By.xpath(dynamicLocators(customer, name)));

    }

    public void searchProformaCustomerSearch(String name) throws InterruptedException {

        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        String id = name.split(" ")[0];

        enterTextOnElementUsingJS(customerTextbox, id);
        actions.click(driver.findElement(customerTextbox)).perform();

        Thread.sleep(1500);
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();

        Thread.sleep(1000);

//        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(customer, name )));
        clickOnElement(By.xpath(dynamicLocators(customer, name + ")")));

    }

    public boolean verifyBranch(String branch) {
        boolean result = false;
        waitUntilElementIsDisplayed(billingBranchDropDown);
        if (isDisplayed(billingBranchDropDown)) {
            Select select = new Select(driver.findElement(billingBranchDropDown));
            String selectedOption = select.getFirstSelectedOption().getText();
            if (selectedOption.trim().equals(branch.trim())) {
                result = true;
            } else {
                result = false;
            }

        }
        return result;
    }

    public void searchIGSTCustomer(String name) throws InterruptedException {
        enterTextOnElement(customerTextbox, name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
        Thread.sleep(1000);
        clickOnElement(newInvoiceButton);
    }

    public void searchInsuranceCustomer(String name) throws InterruptedException {

        enterTextOnElement(customerTextbox, name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(500);
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();

        clickOnElement(insuranceSearch);
    }

    public void ChooseOrderByOrderId(String orderId) throws InterruptedException {
        doubleClick(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(deleteButton)) {
                    clickOnElement(deleteButton);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        waitUntilElementIsDisplayed(deleteItemPopUpTitle);
        if (driver.findElement(deleteItemPopUpTitle).isDisplayed()) {
            clickOnElement(selectAllCheckBox);
            String item = String.format(chooseOrderId, orderId);
            waitUntilElementIsDisplayed(By.xpath(item));
            clickOnElement(By.xpath(item));
            clickOnElement(deleteOrderItemOkButton);
            System.out.println("********************* items deleted");

        }
    }

    public boolean deleteLineItem() throws InterruptedException {
        boolean result = false;
        Thread.sleep(2000);
        waitUntilElementIsDisplayed(itemLineItems);
        if (isDisplayed(itemLineItems)) {
            moveToElementAndClick(itemLineItems);
            waitUntilElementIsDisplayed(itemDeleteButton);
            clickOnElement(itemDeleteButton);
            if (driver.switchTo().alert().getText().equals("Are you sure you want to delete?")) {
                driver.switchTo().alert().accept();
                Thread.sleep(2000);

                result = true;
            }

        }
        return result;
    }

    public boolean verifyInvoiceUpdateSuccessfullMessage() throws InterruptedException {
        Thread.sleep(7000);
        wait.until(ExpectedConditions.alertIsPresent());
        if (driver.switchTo().alert().getText()
                .contains(configLoader.getProperty("CGST_IGST.INVOICE_UPDATED_SUCCESSFULLY"))) {
            driver.switchTo().alert().accept();
            waitUntilElementIsDisplayed(By.xpath("//td[@class=\"viewInvoiceheadertext\"]"));
            System.out.println("The invoice number is " + getValueFromTextBox(driver.findElement(invoiceNumberValue)));
            return true;
        }
        return false;

    }

    public boolean verifyInvoiceSuccess1fullMessage(ScenarioContext context) throws InterruptedException {

        Thread.sleep(10000);
        wait.until(ExpectedConditions.alertIsPresent());

        if (driver.switchTo().alert().getText()
                .contains(configLoader.getProperty("CGST_IGST.INVOICE_CREATED_SUCCESSFULLY"))) {
            driver.switchTo().alert().accept();
            waitUntilElementIsDisplayed(By.xpath("(//td[@class=\"viewInvoiceheadertext\"])[1]"));
            System.out.println("The invoice number is " + getValueFromTextBox(driver.findElement(invoiceNo)));
            System.out.println("The invoice value is " + getTextOnElement(invoiceNo));
            context.setInvoicenumberValue(getTextOnElement(invoiceNo));
            return true;
        }
        return false;

    }

    public void verifyAndDeleteProductItem() {
        Actions actions = new Actions(driver);
        waitForAllElementIsDisplayed(categoryNameList);
        List<WebElement> categortList = driver.findElements(categoryNameList);
        System.out.println("the index value is " + categortList.size());
        int index = categortList.size();
        int flag = 1;
        for (int i = 1; i <= index; i++) {

            String productCodeValue = String.format(productCode, i);

            System.out.println("***********" + productCodeValue + "#######" + categortList.get(i).getText());

            actions.click(categortList.get(1)).perform();
            waitUntilElementIsDisplayed(By.xpath(String
                    .format("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]", i)));

            String code = driver.findElement(By.xpath(String.format(
                    "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", i)))
                    .getAttribute("value");

            System.out.println("&&&&&&" + code + " *********" + categortList.get(i).getText());

            String order = categortList.get(i).getText();

            InvoiceApi invoiceApi = new InvoiceApi();
            String qty = invoiceApi.getStockQty(code);
            if (Integer.parseInt(qty) > 0) {

                productCodeData = code;
                OrderNumberData = order;
                System.out.println("the code value is " + code + " the order id is " + OrderNumberData);
                break;
            }

        }

        clickOnElement(actionButton);
        clickOnElement(actionButton);
        clickOnElement(deleteButton);
        waitUntilElementIsDisplayed(deleteItemPopUpTitle);
        if (driver.findElement(deleteItemPopUpTitle).isDisplayed()) {
            clickOnElement(selectAllCheckBox);
            String item = String.format(deleteItemCheckBox, OrderNumberData);
            waitUntilElementIsDisplayed(By.xpath(item));
            clickOnElement(By.xpath(item));
            clickOnElement(deleteOrderItemOkButton);

        }

    }

    public void enterItemQty() throws InterruptedException {
        Actions actions = new Actions(driver);
        selectFromDropDown(billingBranch, krsvBillingBranch);

        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        clickOnElement(deleteOrderItemOkButton);
        waitFor();
        waitUntilElementIsDisplayed(actionButton);
        clickOnElement(actionButton);

        clickOnElement(saveButton);
    }

    public void setCodPaymentType() {
        selectFromDropDown(paymentTypeDropDown, "COD");
    }

    public void setCreditPaymentType() {
        selectFromDropDown(paymentTypeDropDown, "CREDIT");
    }

    public void enterItemQtyForConsolidateInvoice(String qty,ScenarioContext context) {
        Actions actions = new Actions(driver);
        // selectFromDropDown(paymentTypeDropDown, "COD");
        waitUntilElementIsDisplayed(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
        moveToElementAndClick(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
        actions.doubleClick(driver.findElement(By.xpath(String.format(consolidatedInvoiceItemQty, "1"))));
        enterTextOnElement(stackQtyTextbox, qty);
        context.setStockTaxData(getTextOnElement(stockTaxValue));
        clickOnElement(deleteOrderItemOkButton);

    }

    public void enterStockItemQtyForConsolidateInvoice(String rackNumber, String qty,ScenarioContext context) {
        try {

            Actions actions = new Actions(driver);
            selectFromDropDown(paymentTypeDropDown, "COD");
            waitUntilElementIsDisplayed(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
            moveToElementAndClick(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
            context.setStockTaxData(getTextOnElement(stockTaxValue));
            // actions.doubleClick(driver.findElement(By.xpath(String.format(consolidatedInvoiceItemQty,
            // "1"))));
            waitUntilElementIsDisplayed(By.xpath("(//input[contains(@id,'txtOrderQty')])[1]"));
            driver.findElement(By.xpath("(//input[contains(@id,'txtOrderQty')])[1]")).clear();
            waitUntilElementIsDisplayed(
                    By.xpath(String.format("//td[contains(text(),'%s')]/following-sibling::td[4]", rackNumber)));
            Thread.sleep(2000);
            moveToElementAndClick(By.xpath(String.format(
                    "//td[contains(text(),'%s')]/following-sibling::td[4]//input[@testid=\"qty\"]", rackNumber)));
            enterTextOnElement(By.xpath(String.format(
                    "//td[contains(text(),'%s')]/following-sibling::td[4]//input[@testid=\"qty\"]", rackNumber)), qty);

            clickOnElement(deleteOrderItemOkButton);
        } catch (Exception e) {

        }

    }

    public boolean verifyPrePopulatedQtyInAddStock(String partCodeData, Scenario scenario) {
        Actions actions = new Actions(driver);
        boolean result = false;
        selectFromDropDown(paymentTypeDropDown, "COD");
        waitForAllElementIsDisplayed(orderQty);
        waitForAllElementIsDisplayed(productCodes);
        List<String> partCodeList = driver.findElements(productCodes).stream().map(s -> s.getAttribute("value"))
                .collect(Collectors.toList());
        List<String> orderQtyList = driver.findElements(orderQty).stream().map(s -> s.getText())
                .collect(Collectors.toList());
        List<Map<String, String>> orderdetails = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            Map<String, String> map = new HashMap<>();
            map.put(partCodeList.get(i), orderQtyList.get(i));
            orderdetails.add(map);
        }
        scenario.log("The order details " + orderdetails);
        if (partCodeData.equals("SU-1402")) {
            waitUntilElementIsDisplayed(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
            moveToElementAndClick(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
            actions.doubleClick(driver.findElement(By.xpath(String.format(consolidatedInvoiceItemQty, "1"))));
            waitForAllElementIsDisplayed(availableQty);
            waitForAllElementIsDisplayed(qty);

            List<WebElement> avaiableQtyValue = driver.findElements(availableQty);
            List<String> availableQtyList = avaiableQtyValue.stream().map(s -> s.getText())
                    .collect(Collectors.toList());
            scenario.log("The available qty " + availableQtyList);

            List<WebElement> qtyValue = driver.findElements(qty);
            List<String> qtyList = qtyValue.stream().map(s -> s.getAttribute("value")).collect(Collectors.toList());
            scenario.log("Qty list " + qtyList);

            {

                {
                    scenario.log("The availableQty[0] is " + availableQtyList.get(0) + "The order details[0] is "
                            + orderdetails.get(0).get("SU-1402"));

                    {
                        int temp = Integer.parseInt(availableQtyList.get(0))
                                - Integer.parseInt(orderdetails.get(0).get("SU-1402"));
                        int res = Integer.parseInt(availableQtyList.get(0)) - temp;
                        scenario.log("The res is " + res);
                        if (orderdetails.get(0).get("SU-1402").equals(String.valueOf(res))) {
                            result = true;
                            clickOnElement(cancelButton);
                        }
                    }
                }
            }
        } else if (partCodeData.equals("F002H23003")) {
            int res = 0;
            waitUntilElementIsDisplayed(By.xpath(String.format(consolidatedInvoiceItemQty, "2")));
            moveToElementAndClick(By.xpath(String.format(consolidatedInvoiceItemQty, "2")));
            actions.doubleClick(driver.findElement(By.xpath(String.format(consolidatedInvoiceItemQty, "2"))));
            waitForAllElementIsDisplayed(availableQty);
            waitForAllElementIsDisplayed(qty);

            List<WebElement> avaiableQtyValue = driver.findElements(availableQty);
            List<String> availableQtyList = avaiableQtyValue.stream().map(s -> s.getText())
                    .collect(Collectors.toList());
            scenario.log("The available qty " + availableQtyList);

            List<WebElement> qtyValue = driver.findElements(qty);
            List<String> qtyList = qtyValue.stream().map(s -> s.getAttribute("value")).collect(Collectors.toList());
            scenario.log("Qty list " + qtyList);

            for (int i = 0; i < availableQtyList.size(); i++) {

                {

                    scenario.log("The availableQty[0] is " + availableQtyList.get(i) + "The order details[0] is "
                            + orderdetails.get(i).get("SU-1402"));

                    {

                        {
                            int temp = 0;
                            if (i == 0) {

                                temp = Integer.parseInt(orderdetails.get(1).get("F002H23003"))
                                        - Integer.parseInt(availableQtyList.get(i));
                                res = Integer.parseInt(orderdetails.get(1).get("F002H23003")) - Math.abs(temp);

                            }

                            scenario.log("The res is " + res + "The Qty is " + qtyList.get(i) + " The temp is " + temp
                                    + " the value of i is " + i + " The vailable qty " + availableQtyList.get(i));
                            switch (i) {
                                case 0:

                                    if (temp > 1 && qtyList.get(i).equals(String.valueOf(res))) {
                                        res = temp;
                                        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");

                                    }
                                    break;
                                case 1:
                                    scenario.log(
                                            "The qty is " + Integer.parseInt(qtyList.get(i)) + " The res is " + res);
                                    if (Integer.parseInt(qtyList.get(i)) - res <= 0) {
                                        result = true;
                                    }
                                    break;
                                default:
                                    break;

                            }
                        }
                    }
                }
            }
        }

        return result;

    }

    public void enterItemQtyForConsolidateInvoice_multiple_order() {
        Actions actions = new Actions(driver);
        selectFromDropDown(paymentTypeDropDown, "COD");
        waitUntilElementIsDisplayed(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
        moveToElementAndClick(By.xpath(String.format(consolidatedInvoiceItemQty, "1")));
        actions.doubleClick(driver.findElement(By.xpath(String.format(consolidatedInvoiceItemQty, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        clickOnElement(deleteOrderItemOkButton);

    }

    public void enterQtyForInsuranceOrder() {
        Actions actions = new Actions(driver);
        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        waitFor();

        clickOnElement(actionButton);
        clickOnElement(saveButton);
    }

    public void enterIGSTQty() {
        Actions actions = new Actions(driver);

        selectFromDropDown(billingBranch, configLoader.getProperty("IGST.STATE"));
        // selectFromDropDown(billingBranch,"KRSV Innovative Auto Solutions Pvt. Ltd
        // (Delhi)");
        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");
        clickOnElement(deleteOrderItemOkButton);
        waitFor();

        clickOnElement(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(saveButton)) {
                    clickOnElement(saveButton);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

    }

    public void enterNoCreditIGST() {
        Actions actions = new Actions(driver);

        selectFromDropDown(billingBranch, configLoader.getProperty("IGST.STATE"));

        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");
        clickOnElement(deleteOrderItemOkButton);
        waitFor();

        clickOnElement(actionButton);
        clickOnElement(saveButton);
    }

    public void enterMarginLockOrderQty() throws InterruptedException {
        Actions actions = new Actions(driver);
        selectFromDropDown(billingBranch, krsvBillingBranch);
        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        clickOnElement(deleteOrderItemOkButton);
        waitFor();
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).clear();
        datePicker(By.xpath("//input[contains(@id,'itemMrp')]"), "1");
        Thread.sleep(4000);
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")));

        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        clickOnElement(By.xpath("//td[text()=' -MAHINDRA ']"));

        Thread.sleep(6000);
        moveToElementAndClick(By.xpath("//input[contains(@id,'itemDisc-')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemDisc-')]")).clear();

        waitFor();
        clickOnElement(actionButton);
        clickOnElement(saveButton);

    }

    public void enterNoMarginLockOrderQty() throws InterruptedException {
        Actions actions = new Actions(driver);
        selectFromDropDown(billingBranch, krsvBillingBranch);
        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        clickOnElement(deleteOrderItemOkButton);
        waitFor();

        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).clear();
        datePicker(By.xpath("//input[contains(@id,'itemMrp')]"), "1000");
        Thread.sleep(4000);
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")));

        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        clickOnElement(By.xpath("//td[text()=' -MAHINDRA ']"));

        Thread.sleep(6000);
        moveToElementAndClick(By.xpath("//input[contains(@id,'itemDisc-')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemDisc-')]")).clear();

        waitFor();
        clickOnElement(actionButton);
        clickOnElement(saveButton);

    }

    public boolean verifyMarginLockMessage() {
        waitUntilElementIsDisplayed(marginLockMsg);
        return driver.findElement(marginLockMsg).isDisplayed();
    }

    public boolean verifySuccessMLockMessage() throws InterruptedException {
        Thread.sleep(7000);
        if (driver.switchTo().alert().getText().contains("Invoice successfully created.")) {
            driver.switchTo().alert().accept();
            waitUntilElementIsDisplayed(By.xpath("//td[@class=\"viewInvoiceheadertext\"]"));
            System.out.println("The invoice number is " + getValueFromTextBox(driver.findElement(invoiceNumberValue)));
            return true;
        }
        return false;
    }

    public void enterQty() {
        Actions actions = new Actions(driver);
        List<WebElement> categortList = driver.findElements(categoryNameList);
        System.out.println("the index value is " + categortList.size());
        int index = categortList.size();
        int h = 0;
        int flag = 0;
        for (int i = 1; i <= index; i++) {
            String code = driver.findElement(By.xpath(String.format(
                    "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", 1)))
                    .getAttribute("value");
            List<WebElement> updatedCategortList = driver.findElements(
                    By.xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr//td[7]"));
            int newIndex = updatedCategortList.size();
            System.out.println("^^^^^^^^^^^^^^^^^^" + newIndex);
            InvoiceApi invoiceApi = new InvoiceApi();
            String qty = invoiceApi.getStockQty(code);
            waitUntilElementIsDisplayed(By.xpath(String.format(
                    "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", 1)));
            String data = driver.findElement(By.xpath(String.format(
                    "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", 1)))
                    .getAttribute("value");
            if (Integer.parseInt(qty) > 0) {
                flag++;
                h = i + 1;
                if (flag == 1) {
                    for (int j = h; j <= newIndex; j++) {
                        waitUntilElementIsDisplayed(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input",
                                1)));

                        if (!data.equals(driver.findElement(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input",
                                1))).getAttribute("value")))
                            System.out.println("((((" + j + ")))))))" + newIndex);
                        clickOnElement(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[2]", h)));
                        Alert alert = driver.switchTo().alert();
                        alert.accept();
                        waitFor();
                    }
                    List<WebElement> updatedCategortList2 = driver.findElements(
                            By.xpath("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr//td[7]"));
                    int newIndex2 = updatedCategortList2.size();
                    System.out.println("^^^^^^^^^^^^^^^^^^" + newIndex2);
                    for (int j = 1; j <= newIndex2 - 1; j++) {
                        waitUntilElementIsDisplayed(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input",
                                1)));

                        if (!data.equals(driver.findElement(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input",
                                1))).getAttribute("value")))
                            System.out.println("((((" + (j + 1) + ")))))))" + newIndex);
                        clickOnElement(By.xpath(String.format(
                                "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[2]", 1)));
                        Alert alert = driver.switchTo().alert();
                        alert.accept();
                        waitFor();
                    }
                    // moveToElementAndClick(billingBranch);
                    selectFromDropDown(billingBranch, krsvBillingBranch);
                    selectFromDropDown(paymentTypeDropDown, "COD");
                    moveToElementAndClick(By.xpath(String.format(
                            "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[12]", 1)));
                    actions.doubleClick(driver.findElement(By.xpath(String.format(
                            "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[12]", "1"))));
                    enterTextOnElement(stackQtyTextbox, "1");
                    clickOnElement(deleteOrderItemOkButton);
                    waitFor();
                    moveToElementAndClick(addCharges);
                    clickOnElement(addCharges);
                    clickOnElement(addPkgCharges);
                    waitFor();
                    moveToElementAndClick(addCharges);
                    actions.doubleClick(driver.findElement(addCharges));
                    clickOnElement(addFrightCharges);
                    waitFor();
                    clickOnElement(actionButton);
                    clickOnElement(saveButton);

                    break;
                }

            } else {
                waitUntilElementIsDisplayed(By.xpath(String.format(
                        "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", 1)));

                if (!data.equals(driver.findElement(By.xpath(String.format(
                        "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[6]//input", 1)))
                        .getAttribute("value")))
                    System.out.println("//////" + i + "///////" + index);
                clickOnElement(By.xpath(String
                        .format("//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[2]", 1)));
                Alert alert = driver.switchTo().alert();
                alert.accept();
                waitFor();
            }

        }

    }

    public void saveInvoice() {
        clickOnElement(actionButton);
        clickOnElement(actionButton);
        clickOnElement(saveButton);
    }

    public void getApproval() throws InterruptedException {

        clickOnElement(getApproval);
        Thread.sleep(11000);
        wait.until(ExpectedConditions.alertIsPresent());
        String msg = driver.switchTo().alert().getText();
        if (msg.equals("Your Invoice is Hold.")) {
            driver.switchTo().alert().accept();
        }

    }

    public void getInsuranceApproval() throws InterruptedException {
        waitFor();

        enterTextForDisabled(updateItemAmt);
        driver.findElement(updateItemAmt).clear();
        enterTextOnElement(updateItemAmt, "200");
        selectFromDropDown(paymentTypeDropDown, "COD");
        moveToElementAndClick(actionButton);
        clickOnElement(actionButton);
        clickOnElement(saveButton);
        clickOnElement(getApproval);
        Thread.sleep(11000);
        String msg = driver.switchTo().alert().getText();
        if (msg.equals("Your Invoice is Hold.")) {
            driver.switchTo().alert().accept();
        }

    }

    public void getConsolidatedApproval() throws InterruptedException {
        waitUntilElementIsDisplayed(actionButton);
        clickOnElement(actionButton);
        clickOnElement(actionButton);
        clickOnElement(saveButton);

        clickOnElement(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                if (isDisplayed(getApproval)) {
                    clickOnElement(getApproval);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        Thread.sleep(1000);
        wait.until(ExpectedConditions.alertIsPresent());
        String msg = driver.switchTo().alert().getText();

        if (msg.contains(configLoader.getProperty("CGST_IGST.INVOIVE_HOLD"))) {
            driver.switchTo().alert().accept();
        }
    }

    public boolean verifyDetailsInInvoiceHold() {
        waitFor();
        wait.until(ExpectedConditions.urlContains(configLoader.getProperty("HOLD_INVOICE")));

        if (driver.getCurrentUrl().trim().contains(configLoader.getProperty("HOLD_INVOICE").trim())) {

            waitUntilElementIsDisplayed(companyBranch);
            Select select = new Select(driver.findElement(companyBranch));
            // String branch = select.getFirstSelectedOption().getText();
            return true;

        }
        return false;
    }

    public boolean verifyDetailsInConsolidatedInvoiceHold() {
        waitFor();
        wait.until(ExpectedConditions.urlContains(configLoader.getProperty("CONSOLIDATED_CREDIT_LOCK_APPROVE")));

        if (driver.getCurrentUrl().trim()
                .contains(configLoader.getProperty("CONSOLIDATED_CREDIT_LOCK_APPROVE").trim())) {

            waitUntilElementIsDisplayed(companyBranch);
            Select select = new Select(driver.findElement(companyBranch));
            // String branch = select.getFirstSelectedOption().getText();

            return true;

        }
        return false;
    }

    public boolean verifiesDetailsInNoCreditIGSTInvoiceHold() {
        waitFor();
        wait.until(ExpectedConditions.urlContains(configLoader.getProperty("HOLD_INVOICE")));

        if (driver.getCurrentUrl().trim().contains(configLoader.getProperty("HOLD_INVOICE").trim())) {

            waitUntilElementIsDisplayed(companyBranch);
            Select select = new Select(driver.findElement(companyBranch));
            select.selectByVisibleText(configLoader.getProperty("IGST.COMPANY_BRANCH"));
            clickOnElement(searchButton);
            return true;

        }
        return false;
    }

    public boolean getInvoiceCreditApproval(ScenarioContext context) {
        waitFor();
        openDuplicateTab(configLoader.getProperty("INVOICE_CREDIT_LOCK_APPROVAL"));
        waitFor();

        String data1 = driver.getCurrentUrl().trim();

        if (data1 != null) {
            waitUntilElementIsDisplayed(creditLockTitle);

            if (getTextOnElement(fromDate).equals(todaysDate().split(" ")[0])
                    && getTextOnElement(toDate).equals(todaysDate().split(" ")[0]) && getTextOnElement(customerName)
                            .equals(configLoader.getProperty("INSURANCE_INVOICE.CUSTOMER_NAME-ID"))) {

                return true;
            }
            waitUntilElementIsDisplayed(By.xpath(dynamicLocators(approveCrediLockButton, context.getInvoiceID())));
            clickOnElement(By.xpath(dynamicLocators(approveCrediLockButton, context.getInvoiceID())));
            return true;
        }
        return false;

    }

    public boolean getInvoiceMarginLockApproval(String name, ScenarioContext context) throws InterruptedException {
        waitFor();
        openDuplicateTab(configLoader.getProperty("MARGIN_LOCK"));
        waitFor();

        enterTextOnElement(searchTextBox, name);
        Thread.sleep(700);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(approveCrediLockButton, context.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(approveCrediLockButton, context.getInvoiceID())));
        return true;

    }

    public boolean confirmApproval() {

        waitUntilElementIsDisplayed(confirmationPopupTitle);
        if (driver.findElement(confirmationPopupTitle).isDisplayed()) {
            enterTextOnElement(confirmationTextArea,
                    new ConfigLoader().getProperty("INSURANCE_INVOICE.CONFIRM_COMMENTS"));
            clickOnElement(confirmationPopupOkButton);

            wait.until(ExpectedConditions.alertIsPresent());
            if (driver.switchTo().alert().getText().equals(confirmationPopUpMsg)) {
                driver.switchTo().alert().accept();

                driver.close();

                return true;
            }
        }

        return false;

    }

    public void clickCreateInvoice() throws InterruptedException {
        waitFor();
        waitUntilElementIsDisplayed(createButtons);
        List<WebElement> createInvoices = driver.findElements(createButtons);
        if (createInvoices.size() > 1) {
            waitUntilElementIsDisplayed(By.xpath(dynamicLocators(invoiceList, String.valueOf(createInvoices.size()))));
            clickOnElement(By.xpath(dynamicLocators(invoiceList, String.valueOf(createInvoices.size()))));
            waitFor();
            moveToElementAndClick(actionButton);
            clickOnElement(actionButton);
            clickOnElement(saveButton);
            moveToElementAndClick(actionButton);
            clickOnElement(actionButton);
            clickOnElement(overrideAndSaveButton);
            Thread.sleep(9000);
            if (driver.switchTo().alert().getText()
                    .equals(configLoader.getProperty("CGST_IGST.INVOICE_UPDATED_SUCCESSFULLY"))) {
                driver.switchTo().alert().accept();
                Thread.sleep(9000);
            }

        }

    }

    public boolean verifyInvoiceNumber() {

        waitUntilElementIsDisplayed(invoiceNoTextbox);
        return driver.findElement(invoiceNoTextbox).isDisplayed();
    }

    public void enterInvoiceNumber(String invoicenumber) {
        selectFromDropDown(companyBranch, configLoader.getProperty("IGST.COMPANY_BRANCH"));
        String number = new DbExecutor().fetchInvoiceNo();
        enterTextOnElement(invoiceNoTextbox, invoicenumber);
        clickOnElement(searchButton);
    }

    public void enterInvoiceNumber_IGST(String invoicenumber) {
        selectFromDropDown(companyBranch, configLoader.getProperty("IGST.COMPANY_BRANCH"));
        String number = new DbExecutor().fetchInvoiceNo();

        clickOnElement(searchButton);
    }

    public void enterDeliveredInvoiceNumber(Scenario scenario) throws InterruptedException {
        String number = new DbExecutor().fetchDeliveredInvoiceNo();
        scenario.log("The Delivery invoice number is " + number);
        datePicker(fromDate, "01-09-2024");
        datePicker(toDate, todaysDate());
        clickOnElement(searchButton);
        Thread.sleep(1000);
        enterTextOnElement(searchTextBox, "DELIVERED");
        String invoicenumber = getTextOnElement(deliveryInvoice);
        enterTextOnElement(invoiceNoTextbox, invoicenumber);
        clickOnElement(searchButton);
    }

    public boolean verifySubTotal(Scenario scenario) {
        waitUntilElementIsDisplayed(totalPrice);
        double totalPriceAmt = Double.parseDouble(getTextOnElement(totalPrice));

        double total = totalPriceAmt;
        waitUntilElementIsDisplayed(subTotal);
        if (total == Double.parseDouble(getTextOnElement(subTotal))) {
            subTotalAmount = total;
            scenario.log("The SubTotal :" + subTotalAmount);
            return true;
        }
        return false;

    }

    public boolean verifyIGSTSubTotal() throws InterruptedException {
        waitUntilElementIsDisplayed(igstTotalPrice);
        double pkgTotalAmt = 0;
        double frightTotalAmt = 0;
        double totalPriceAmt = Double.parseDouble(getTextOnElement(igstTotalPrice));
        Thread.sleep(1000);

        double total = totalPriceAmt;
        waitUntilElementIsDisplayed(subTotal);
        if (total == Double.parseDouble(getTextOnElement(subTotal))) {
            subTotalAmount = total;
            return true;
        }
        return false;

    }

    public boolean verifyGrandTotalForCGST_IGST(Scenario scenario) {
        waitUntilElementIsDisplayed(cgst1);
        moveToElementAndClick(cgst1);
        double cgstAmt1 = calculatePercentage(Double.parseDouble(getTaxAmount(getTextOnElement(cgst1))),
                Double.parseDouble(getTaxPercentage(getTextOnElement(cgst1))));
        double cgstAmt2 = calculatePercentage(Double.parseDouble(getTaxAmount(getTextOnElement(cgst2))),
                Double.parseDouble(getTaxPercentage(getTextOnElement(cgst2))));

        scenario.log("The cgst amount is " + String.valueOf(cgstAmt1));
        scenario.log("The cgst amount is " + String.valueOf(cgstAmt2));
        double tcs = 0;
        double promotion = 0;

        if (isDisplayed(tcsAmt)) {
            tcs = Double.parseDouble(getTextOnElement(tcsAmt));
        }

        if (isDisplayed(promotionAmt)) {
            promotion = Double.parseDouble(getTextOnElement(promotionAmt));
        }

        double total = subTotalAmount + cgstAmt1 + cgstAmt2 + tcs + promotion;

        scenario.log("The total details are " + Math.round(total) + " = " + subTotalAmount + " + " + cgstAmt1 + " + "
                + cgstAmt2 + " + " + tcs + " + " + promotion);

        waitUntilElementIsDisplayed(grandTotal);
        scenario.log("The Grand total is " + getTextOnElement(grandTotal));
        if (Math.round(total) == Double.parseDouble(getTextOnElement(grandTotal))) {
            return true;
        }
        return false;

    }

    public boolean verifyIGSTGrandTotal(Scenario scenario) {
        waitUntilElementIsDisplayed(igstGrandTotal);

        double igstTotalAmt = calculatePercentage(Double.parseDouble(getTaxAmount(getTextOnElement(igstGrandTotal))),
                Double.parseDouble(getTaxPercentage(getTextOnElement(igstGrandTotal))));
        scenario.log("The igst TotalAmt is " + String.valueOf(igstTotalAmt));
        double tcs = 0;
        if (isDisplayed(tcsAmt)) {
            tcs = Double.parseDouble(getTextOnElement(tcsAmt));
        }
        double total = subTotalAmount + igstTotalAmt + tcs;
        scenario.log("The total is " + Math.round(total));

        scenario.log("The total details are " + Math.round(total) + " = " + subTotalAmount + " + " + igstTotalAmt
                + " + " + tcs);
        waitUntilElementIsDisplayed(grandTotal);
        moveToElementAndClick(grandTotal);
        scenario.log("The Grand total is " + getTextOnElement(grandTotal));
        if (Math.round(total) == Double.parseDouble(getTextOnElement(grandTotal))) {
            return true;
        }
        return false;

    }

    public void editAmount() throws InterruptedException {
        clickOnElement(editButton);

        for (int j = 0; j < 1; j++) {
            Thread.sleep(2000);
            moveToElementAndClick(mrp);
            Actions actions = new Actions(driver);
            actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
            enterTextOnElement(mrp, String.valueOf("90"));

            clickOnElement(actionButton);
            try {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(700);
                    if (isDisplayed(saveButton)) {
                        clickOnElement(saveButton);
                        break;
                    } else {
                        clickOnElement(actionButton);
                        Thread.sleep(700);
                    }
                }
            } catch (Exception e) {

            }
        }

        waitFor();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

    }

    public boolean clickOnViewButton() {
        boolean result = false;
        waitUntilElementIsDisplayed(viewButton);
        result = driver.findElement(viewButton).isDisplayed();
        clickOnElement(viewButton);
        return result;

    }

    public boolean clickOnInvoiceViewButton(ScenarioContext context) {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(invoiceViewButton, context.getInvoiceID())));
        result = driver.findElement(By.xpath(dynamicLocators(invoiceViewButton, context.getInvoiceID()))).isDisplayed();
        clickOnElement(By.xpath(dynamicLocators(invoiceViewButton, context.getInvoiceID())));
        return result;

    }

    public void changeStatusToDelivery() {
        moveToElementAndClick(updateButton);
        clickOnElement(updateButton);
        clickOnElement(deliveredButton);
        waitUntilElementIsDisplayed(updateItemStatusTitle);
        clickOnElement(saveItemButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

    }

    public void changeStatusToReturn() throws InterruptedException {
        Actions actions = new Actions(driver);
        clickOnElement(updateButton);

        try {
            for (int i = 0; i < 4; i++) {
                clickOnElement(updateButton);
                Thread.sleep(700);
                if (isDisplayed(returnButton)) {
                    clickOnElement(returnButton);
                    break;
                } else {
                    clickOnElement(updateButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        waitUntilElementIsDisplayed(returnItemStatus);
        selectFromDropDown(returnType, configLoader.getProperty("CGST_IGST.WRONG_ORDER_STATUS"));
        enterTextOnElement(rackNumber, configLoader.getProperty("CGST_IGST.RACK_NO"));
        Thread.sleep(1000);
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
        Thread.sleep(1000);
        enterTextOnElement(returnQty, "1");

        clickOnElement(returnAmt);
        enterTextOnElement(returnComment, "demo test");
        clickOnElement(returnSaveButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        clickOnElement(closeButton);

    }

    public boolean verifyDeliveredStatus() {

        waitUntilElementIsDisplayed(itemStatus);
        if (getTextOnElement(itemStatus).equals("DELIVERED")) {
            return true;
        }
        return false;
    }

    public boolean verifyReturnStatus() {
        waitUntilElementIsDisplayed(itemStatus);
        if (getTextOnElement(itemStatus).equals("RETURNED")) {
            return true;
        }
        return false;
    }

    public void clickHoldInvoice() {
        clickOnElement(holdInvoiceButton);
    }

    public void enterFromAndToDate() {
        datePicker(fromDate, "02-09-2024");
        clickOnElement(searchButton);
    }

    public boolean verifyData() {
        waitUntilElementIsDisplayed(holdCustomerName);
        if (driver.findElement(holdCustomerName).isDisplayed()
                && driver.findElement(holdCustomerStatus).isDisplayed()) {
            return true;
        }
        return false;
    }

}
