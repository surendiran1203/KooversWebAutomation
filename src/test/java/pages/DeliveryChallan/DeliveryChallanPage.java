package pages.DeliveryChallan;

import api.applicationApi.DeliveryChallanAPI;
import api.applicationApi.InvoiceApi;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;

import java.awt.*;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import static utilities.Helper.generateRandomDeliveryChallanNumber;

public class DeliveryChallanPage extends BasePage

{
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By existingchallan = By.cssSelector(
            "body > div:nth-child(1) > div:nth-child(4) > div:nth-child(1) > div:nth-child(5) > div:nth-child(1) > table:nth-child(1) > tbody:nth-child(2) > tr:nth-child(1) > td:nth-child(3)");
    private final By returnSave = By.xpath("//input[@id='txtinvoiceItemReturn']");
    private final By returnComments = By.xpath("//textarea[@id='txtReturnComments']");
    private final By rackNumber = By.xpath("//input[@id='racknumber']");
    private final By returnType = By.xpath("//select[@id='returnType']");
    private final By returnQuantity = By.xpath("//input[@id='returnItemQty']");
    private final By deliverySave = By.xpath("//input[@id='txtinvoiceItemStatus']");
    private final By returned = By.xpath("//a[@id='addButton']");
    private final By delivered = By.xpath("//a[@id='saveButton']");
    private final By updateButton = By.xpath("//a[text()='DELIVERED']");
    private final By saveComment = By.xpath("//input[@id='txtOrderReasonStatus']");
    private final By comments = By.xpath("//textarea[@id='txtCancelComments']");
    private final By cancelInvoice = By.xpath("//input[@id='cancelInvoice']");
    private static String orderId = null;
    private static String deliveryChallanInvoiceNumber;
    private final By saveDeliveredInvoice = By.id("txtinvoiceItemStatus");
    private final By printButton = By.id("dropdownMenuLink");
    private final By regularPrint = By.xpath("//a[@id='printRegularBtn']");
    private final By pickListPrint = By.xpath("//a[@id='printStockListBtn']");
    private final By deliveryChallanDate = By.id("ui-id-9");
    private final By deliveryDate = By.xpath(" //input[@id='deliveryDate']");
    private final By viewIcon = By.xpath("//i[@class='fa fa-eye fonteye']");
    private String invoiceNumber;
    private final By editButton = By.xpath("//i[@class='fa fa-pencil fontpenc']");
    private final By deliveryChallan = By.xpath("//b[text()='Delivery Challan']");
    private final By dcList = By.xpath("//th[normalize-space()='DC List']");
    private final By companyBranch = By.id("companyBranchDL");
    private final By dcChallanNumberField = By.xpath("//input[@id='inqnum1']");
    private final By searchButton = By.xpath("//input[@id='search']");
    private final By customerName = By.xpath("//input[@id='customerDL']");
    private final By newDcButton = By.xpath("//input[@id='search1']");
    private final By paymentType = By.xpath("//select[@id='paymentType']");
    private final By transportMode = By.xpath("//select[@id='transportMode']");
    private final By assignTo = By.xpath("//select[@id='kEmpName']");
    private final By billingBranch = By.xpath("//select[@id='fromwhDL']");
    private final By vehicleNumber = By.xpath("//input[@id='txtVehicleNumber']");
    private final By actions = By.xpath("//a[contains(text(),'Actions')]");
    private final By deleteOrder = By.xpath("//a[@id='addButton']");
    private final By checkBoxAll = By.xpath("//input[@id='txt_ALL']");
    private final String checkbox = "//input[@id='txt_%s']";
    private final By okButton = By.xpath("//input[@onclick='deleteSelectedOrder()']");
    private final By deleteButton = By.id("delete-menuItem");
    private final By enterQuantity = By.xpath("(//input[contains(@name,'itemInvoiceQty')])[1]");
    private final By quantityInPopUp = By.xpath("(//input[contains(@id,'txtOrderQty')])[1]");
    private final By quantityText = By.xpath("//th[normalize-space()='Quantity']");
    private final By okButtonFromPopUp = By.xpath("//input[@onclick='updateSelectedQty()']");
    private final By saveOrderButton = By.xpath("//a[@id='saveButton']");
    private final By creditLockMessage = By.xpath("//p[@id='msgtxt']");
    private final By overRideAndSave = By.xpath("//a[@id='saveOverrideButton']");
    private final By approvedBy = By.xpath("//input[@id='approved']");
    private final By yesButton = By.xpath("//input[@id='btnSave']");
    private final By deliveryChallanNunber = By.xpath("(//td[@class='viewInvoiceheadertext'])[1]");
    private final By crm = By.xpath("//select[@id='kempName']");
    private final By editSaveButton = By.xpath("//a[@id='saveButton']");
    private final By deliveryChallanLabel = By.xpath("//td[normalize-space()='Delivery Challan #:']");
    private final By deliveryChallanNumber = By.xpath("(//td[@class='viewInvoiceheadertext'])[1]");
    private final By customerNameLabel = By.xpath("//td[normalize-space()='Customer Name:']");
    private final By invoicedByLabel = By.xpath("//td[@id='invoicedBy']");
    private final By customerNameValue = By.xpath("(//td[@class='viewInvoiceheadertext'])[3]");
    private final By dcCreatedBy = By.xpath("(//td[@class='viewInvoiceheadertext'])[9]");

    public DeliveryChallanPage(WebDriver driver) {
        super(driver);
        this.invoiceNumber = generateRandomDeliveryChallanNumber();

    }

    public void clickEditButton() {
        clickOnElement(editButton);

    }

    public boolean isDeliveryChallanLabelDisplayed() {
        return isElementDisplayed(deliveryChallanLabel);
    }

    public boolean isDeliveryChallanNumberDisplayed() {
        return isElementDisplayed(deliveryChallanNumber);
    }

    public boolean isCustomerNameLabelDisplayed() {
        return isElementDisplayed(customerNameLabel);
    }

    public boolean isInvoicedByLabelDisplayed() {
        return isElementDisplayed(invoicedByLabel);
    }

    public boolean isCustomerNameValueDisplayed() {
        return isElementDisplayed(customerNameValue);
    }

    public boolean isDcCreatedByDisplayed() {
        return isElementDisplayed(dcCreatedBy);
    }

    public void clickDeliveryChallan() {
        clickElementUsingJS(deliveryChallan);
        clickElementUsingJS(dcList);
    }

    public void clickUpdateButton() throws InterruptedException {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(document.body.scrollWidth, 0);");
        doubleClick(updateButton);
        clickOnElement(saveDeliveredInvoice);
        Thread.sleep(5000);

    }

    public boolean isExistingChallanExists() {

        return isElementDisplayed(existingchallan);
    }

    public void clickDelivered() {
        clickOnElement(delivered);
        clickOnElement(deliverySave);

    }

    public void clickReturned(int index, String quantity, String racknumber, String comments)
            throws InterruptedException, AWTException {
        clickOnElement(returned);
        selectFromDropDownByIndex(returnType, index);
        enterTextOnElement(returnQuantity, quantity);
        enterTextOnElementUsingActions(rackNumber, racknumber);
        enterTextOnElement(returnComments, comments);
        clickOnElement(returnSave);
    }

    public void clickCancelInvoiceButton() {
        clickOnElement(cancelInvoice);
    }

    public void saveComments(String comment) {
        enterTextOnElement(comments, comment);
        clickElementUsingJS(saveComment);
    }

    public void enterChallanNumber() {

        enterTextOnElement(dcChallanNumberField, deliveryChallanInvoiceNumber);

    }

    public void enterVehicleNumber(String vehiclenumber) {
        enterTextOnElement(vehicleNumber, vehiclenumber);
    }

    public void selectBillingBranchFromDropdown(String branchName) {
        selectByVisibleText(billingBranch, branchName);
    }

    public void selectTransportModeFromDropdown(int index) {
        selectFromDropDownByIndex(transportMode, index);
    }

    public void selectAssignToFromDropdown(int index) {
        selectFromDropDownByIndex(assignTo, index);
    }

    public void editPaymentTypeFromDropdown(int index) throws InterruptedException {
        Thread.sleep(3000);
        selectFromDropDownByIndex(paymentType, index);

    }

    public void selectPaymentTypeFromDropdown(int index) throws InterruptedException {
        Thread.sleep(3000);
        selectFromDropDownByIndex(paymentType, index);

    }

    public void clickViewButton() {
        clickOnElement(viewIcon);
    }

    public void clickSearchButton() {
        clickOnElement(searchButton);
    }

    public void selectCrm(int index) {
        selectFromDropDownByIndex(crm, index);
    }

    public void printRegular() throws InterruptedException {
        doubleClick(printButton);
        clickOnElement(regularPrint);
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);

            }
        }

    }

    public void printPickList() throws InterruptedException {
        doubleClick(printButton);
        clickOnElement(pickListPrint);
        String parentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);

            }
        }
    }

    public void enterQuantity(int quantity) {
        scrollToElement(quantityText);
        clickOnElement(enterQuantity);
        enterTextOnElement(quantityInPopUp, String.valueOf(quantity));
    }

    public void selectOrder(String orderId) throws InterruptedException {

        doubleClick(actions);
        clickOnElement(deleteOrder);
        Thread.sleep(2000);
        clickOnElement(checkBoxAll);
        Thread.sleep(2000);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(checkbox, orderId)));
        clickOnElement(By.xpath(dynamicLocators(checkbox, orderId)));
        waitFor();
        clickOnElement(okButton);
        List<WebElement> elements = driver.findElements(deleteButton);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(3000);
        for (int i = 0; i < elements.size(); i++) {
            if (elements.size() > 1) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement element = wait
                        .until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(deleteButton)));
                element.click();
                driver.switchTo().alert().accept();
                elements = driver.findElements(deleteButton);

            }
            if (elements.size() == 1) {
                break;
            }
        }

    }

    public void clickNewDcButton() throws InterruptedException {
        clickOnElement(newDcButton);

    }

    public void editChallanDetails(String vehiclenumber, int index, String challanDate, String date)
            throws InterruptedException {
        editPaymentTypeFromDropdown(index);
        setDate(deliveryChallanDate, challanDate);
        setDate(deliveryDate, date);
        enterVehicleNumber(vehiclenumber);
        selectCrm(index);

    }

    public void selectDetails(String vehiclenumber, int index, int quantity, String branchName, String orderId)
            throws InterruptedException {

        selectPaymentTypeFromDropdown(index);
        selectTransportModeFromDropdown(index);
        selectAssignToFromDropdown(index);
        selectBillingBranchFromDropdown(branchName);
        enterVehicleNumber(vehiclenumber);
        selectOrder(orderId);
        enterQuantity(quantity);
        clickOnElement(okButtonFromPopUp);

    }

    public boolean isDeliveryChallanNumberExists() {

        return isElementDisplayed(deliveryChallanNunber);
    }

    public void createOrder() {
        new InvoiceApi().addInventory();
        new InvoiceApi().addGearOil_Inventory();
        orderId = new InvoiceApi().noCreditLock().get("orderId");

    }

    public void createDeliveryChallan() {

        this.deliveryChallanInvoiceNumber = new DeliveryChallanAPI().deliveryChallan().get("invoicenum");

    }

    public void editSave() throws InterruptedException {
        doubleClick(actions);
        clickOnElement(editSaveButton);
    }

    public void clickSave() throws InterruptedException {
        WebElement element = driver.findElement(actions);
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
        Thread.sleep(1000);
        clickOnElement(saveOrderButton);
    }

    public void saveOrder(String approvedby) throws InterruptedException {

        clickSave();

        try {
            WebElement e = driver.findElement(creditLockMessage);
            {
                if (e.isDisplayed()) {
                    waitFor();
                    for (int i = 0; i < 100; i++) {
                        clickOnElement(actions);

                        try {

                            WebElement saveOrderElement = driver.findElement(overRideAndSave);

                            if (saveOrderElement.isDisplayed()) {

                                clickOnElement(overRideAndSave);
                                enterTextOnElement(approvedBy, approvedby);
                                clickOnElement(yesButton);
                                break;

                            }

                        } catch (NoSuchElementException e1) {

                        }

                        Thread.sleep(1000);
                    }

                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final By customerList = By.xpath("//ul[@unselectable=\"on\"]//li/div");

    public void enterNameTextbox(String name) {

        try {

            Thread.sleep(1000);
            enterTextOnElement(customerName, name);
            Thread.sleep(1000);
            driver.findElement(customerName).sendKeys(Keys.BACK_SPACE);
            Thread.sleep(1000);

            wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
            List<WebElement> customers = driver.findElements(customerList);
            int listofcustomers = customers.size();

            for (WebElement customer : customers) {

                if (customer.getText().contains(name)) {
                    Thread.sleep(2000);
                    customer.click();
                    break;

                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void selectOtherStateCompanyBranch(String branchName) {
        selectFromDropDown(billingBranch, branchName);
    }

    public void Hamburger_icon() throws InterruptedException, AWTException {

        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(3000));

        try {

            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(deliveryChallan));
                    if (isDisplayed(deliveryChallan)) {
                        break;
                    }
                } catch (Exception e) {
                    clickElementUsingJS(icon);
                }
            }
        }

    }
}
