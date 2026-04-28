package pages.Material_Dispatch;

import api.RestResource;
import api.applicationApi.InvoiceApi;
import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import scenarios.stepDefinitions.Invoice.CGST_SGST_StepDef;
import utilities.ConfigLoader;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class TelecallerDispatch extends BasePage {

    private final By teleCallerDispatch = By.xpath("//th[text()='Telecaller Dispatch [Test]']");
    private final By fromDate = By.xpath("//input[@id=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@id=\"searchDateTo\"]");
    private final By customerTextBox = By.xpath("//input[@id=\"customerDL\"]");
    private final By stateDropDown = By.xpath("//select[@id=\"stateList\"]");
    private final By companyBranchDropDown = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final By invoiceStatus = By.xpath("//select[@id=\"statusId\"]");
    private final By deliveryStatus = By.xpath("//select[@id=\"delrystsId\"]");
    private final By invoiceNoTextBox = By.xpath("//input[@id=\"inqnum1\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By statusList = By.xpath("//input[@value=\"Dispatch\"]/../preceding-sibling::td[6]");
    private final By invoiceNumberValues = By.xpath("//input[@value='Dispatch']/../preceding-sibling::td[8]");
    public static String invoiceNumber;
    private final By textSearchBox = By.xpath("//input[@id=\"myInput\"]");
    private String invoiceText = "//td[text()='%s']";
    private final By selectDropDownLink = By.xpath("(//a[@id=\"dropdownMenuLink\"])[1]");
    private final By printLink = By.xpath("(//a[contains(@onclick,'printRegularBtn')])[1]");
    private final By updateStatus = By.xpath("(//a[text()=\"Update Status\"])[1]");
    private final By updateStatusTitle = By.xpath("//h3[text()='Update Status']");
    private final By selectStatusDropDown = By.xpath("//select[@id=\"itemStatusDL\"]");
    private final By deliveryStatusType = By.xpath("//select[@id=\"dispatchstatus\"]");
    private final By confirmedBy = By.xpath("//input[@id=\"received\"]");
    private final By statusUpdateDate = By.xpath("//input[@id=\"calledDate\"]");
    private final By receivedDate = By.xpath("//input[@id=\"receivedDate\"]");
    private final By remark = By.xpath("//textarea[@id=\"updateComments\"]");
    private final By updateStatusOkButton = By.xpath("//input[@id=\"statusAdd\"]");
    private final By salesInvoiceNumber = By.xpath("//b[contains(text(),'Invoice Total')]/../following-sibling::td/b");
    private final By updateStatusPopUp = By.xpath("//h3[text()='Update Status']");
    private final By itemStatus = By.xpath("//select[@id=\"itemStatusDL\"]");
    private final By dispatchStatus = By.xpath("//select[@id=\"dispatchstatus\"]");
    private final By calledData = By.xpath("//input[@id=\"calledDate\"]");
    private final By receivedData = By.xpath("//input[@id=\"receivedDate\"]");
    private final By remarks = By.xpath("//textarea[@id=\"updateComments\"]");

    public TelecallerDispatch(WebDriver driver) {
        super(driver);
    }

    public boolean verifyUrl() throws InterruptedException {
        Thread.sleep(2000);
        String url = driver.getCurrentUrl();
        // wait.until(ExpectedConditions.ur(new
        // ConfigLoader().getProperty("TELE_CALLER_DISPATCH.URL")));
        if (url.equals(new ConfigLoader().getProperty("TELE_CALLER_DISPATCH.URL"))) {
            return true;
        } else {
            return false;
        }
    }

    public boolean clickTeleCaller() {
        boolean result;
        moveToElementAndClick(teleCallerDispatch);

        return true;
    }

    public enum InvoiceStatus {
        ALL, READY_TO_DISPATCH, DISPATCHED, DELIVERED, CANCELLED;
    }

    public boolean chooseInvoiceStatus(InvoiceStatus status) {
        boolean result = false;

        switch (status) {
            case ALL:
                selectFromDropDown(invoiceStatus, "ALL");
                result = true;
                break;

            case READY_TO_DISPATCH:
                selectFromDropDown(invoiceStatus, "READY TO DISPATCH");
                result = true;
                break;

            case DISPATCHED:
                selectFromDropDown(invoiceStatus, " DISPATCHED");
                result = true;
                break;

            case DELIVERED:
                selectFromDropDown(invoiceStatus, "DELIVERED");
                result = true;
                break;

            case CANCELLED:
                selectFromDropDown(invoiceStatus, "CANCELLED");
                result = true;
                break;

            default:
                System.out.println("not found");
                result = false;
        }
        return result;
    }

    public enum DeliveryStatus {
        ALL, OPEN, CLOSE, PENDING;
    }

    public boolean chooseDeliveryeStatus(DeliveryStatus status) {
        boolean result = false;

        switch (status) {
            case ALL:
                selectFromDropDown(invoiceStatus, "ALL");
                result = true;
                break;

            case OPEN:
                selectFromDropDown(invoiceStatus, "OPEN");
                result = true;
                break;

            case CLOSE:
                selectFromDropDown(invoiceStatus, "CLOSE");
                result = true;
                break;

            case PENDING:
                selectFromDropDown(invoiceStatus, "PENDING");
                result = true;
                break;

            default:
                System.out.println("not found");
                result = false;
        }
        return result;
    }

    public void searchForInvoiceStatus(InvoiceStatus status) {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "06-01-2025");
        datePicker(toDate, "10-01-2025");
        chooseInvoiceStatus(status);
        clickOnElement(searchButton);
    }

    public boolean verifyInvoiceAllStatusData() {
        boolean result = false;
        waitForAllElementIsDisplayed(statusList);
        List<WebElement> data = driver.findElements(statusList);
        List<String> data1 = data.stream().map(s -> s.getText().trim()).collect(Collectors.toList());

        System.out.println(data1);
        System.out.println(InvoiceStatus.values().toString());
        for (String element : data1) {

            if (Arrays.asList("OPEN", "ALL,READY TO DISPATCH", "DISPATCHED", "DELIVERED", "CANCELLED")
                    .contains(element.trim()) || element == null) {
                result = true;
            } else {
                result = false;
            }

        }
        return result;

    }

    public boolean verifyInvoiceStatusData(InvoiceStatus status) {
        boolean result = false;
        waitForAllElementIsDisplayed(statusList);
        List<WebElement> data = driver.findElements(statusList);
        List<String> data1 = data.stream().map(s -> s.getText()).collect(Collectors.toList());
        for (String element : data1) {
            if (status.name().replace("_", " ").contains(element.trim()) || element == null) {
                result = true;
            } else {
                result = false;
            }
        }
        return result;

    }

    public boolean invoiceSearch() {
        String orderId;
//        Map<String, String> result = new InvoiceApi().createPartsOrder();
//        System.out.println(result);
//        orderId = result.get("orderId");
//        // Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId,
//        // result.get("orderNo"));
//        Map<String, String> invoiceData = new InvoiceApi().createCreditLockInvoice(orderId, result.get("orderNo"));
//        invoiceNumber = invoiceData.get("invoiceNumber");
//        System.out.println("The invoice number is " + invoiceNumber);

        new InvoiceApi().addInventory();

        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
        orderId = result.get("orderId");

        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, result.get("orderNo"));
        invoiceNumber = invoiceData.get("invoiceNumber");

//        new InvoiceApi().addInventory();
//
//        new InvoiceApi().addGearOil_Inventory();
//        orderId = new InvoiceApi().createGearOilPartsOrder().get("orderId");
//
//        Map<String, String> result = new InvoiceApi().createPartsOrder();
//        System.out.println(result);
//        orderId = result.get("orderId");
//        System.out.println("The orderId  is " + orderId);
//         Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId,
//         result.get("orderNo"));
//        Map<String,String> invoiceData1 = new InvoiceApi().createCreditLockInvoice(orderId,result.get("orderNo"));
//        invoiceNumber = invoiceData1.get("invoiceNumber");

        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "10-01-2025");
        datePicker(toDate, "10-01-2025");
        enterTextOnElement(invoiceNoTextBox, invoiceNumber);
        clickOnElement(searchButton);
        if (invoiceNumber != null) {
            return true;
        } else {
            return false;
        }

    }

    public boolean verifyInvoiceNumber() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceNumberValues);
        List<WebElement> data = driver.findElements(invoiceNumberValues);
        List<String> invoiceData = data.stream().map(s -> s.getText().trim()).collect(Collectors.toList());
        System.out.println("**********" + invoiceData);
        for (String invoiceNo : invoiceData) {
            if (invoiceNo.equals(invoiceNumber)) {
                result = true;
            } else {
                result = false;
            }
        }
        return result;
    }

    public boolean verifyInvoiceTextSearch() {
        boolean result = false;
        By invoice = By.xpath(dynamicLocators(invoiceText, invoiceNumber));

        waitForAllElementIsDisplayed(invoice);
        List<WebElement> data = driver.findElements(invoice);
        List<String> invoiceData = data.stream().map(s -> s.getText().trim()).collect(Collectors.toList());
        System.out.println("**********" + invoiceData);
        for (String invoiceNo : invoiceData) {
            if (invoiceNo.equals(invoiceNumber)) {
                result = true;
            } else {
                result = false;
            }
        }
        return result;
    }

    public boolean TextSearch() throws InterruptedException {
        String orderId;
        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
        orderId = result.get("orderId");
        // Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId,
        // result.get("orderNo"));
        Map<String, String> invoiceData = new InvoiceApi().createCreditLockInvoice(orderId, result.get("orderNo"));
        invoiceNumber = invoiceData.get("invoiceNumber");
        System.out.println("The invoice number is " + invoiceNumber);
        clickOnElement(searchButton);
        Thread.sleep(1500);
        enterTextOnElement(textSearchBox, invoiceNumber);
        clickOnElement(searchButton);
        if (invoiceNumber != null) {
            return true;
        } else {
            return false;
        }

    }

    public boolean clickUpdateStatus() {
        boolean result = false;
        if (isDisplayed(selectDropDownLink)) {
            clickOnElement(selectDropDownLink);
            clickOnElement(selectDropDownLink);
            clickOnElement(updateStatus);
            result = true;
        }
        return result;
    }

    public boolean selectStatus(String status) throws InterruptedException {
        boolean result = false;

        if (isDisplayed(updateStatusTitle)) {
            selectFromDropDown(deliveryStatusType, status);
            enterTextOnElement(confirmedBy, new Faker().name().firstName());
            datePicker(statusUpdateDate, new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
            datePicker(receivedDate, new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
            enterTextOnElement(remark, "demo text");
            Thread.sleep(5000);
            clickOnElement(updateStatusOkButton);
            wait.until(ExpectedConditions.alertIsPresent());
            if (driver.switchTo().alert().getText().equals("Status Updated Successfully.")) {
                driver.switchTo().alert().accept();
            }
            result = true;
        }
        return result;
    }

    public boolean printInvoice() {
        clickOnElement(selectDropDownLink);
        clickOnElement(selectDropDownLink);
        clickOnElement(printLink);
        return true;
    }

    public boolean UpdateStatusOfInvoice() {
        clickOnElement(selectDropDownLink);
        clickOnElement(selectDropDownLink);
        clickOnElement(printLink);
        return true;
    }

    public boolean verifySalesInvoice() {
        boolean result = false;
        String currentWindow = driver.getWindowHandle();
        Set<String> windows = driver.getWindowHandles();

        for (String data : windows) {
            if (!data.equals(currentWindow)) {
                driver.switchTo().window(data);
                waitUntilElementIsDisplayed(salesInvoiceNumber);
                if (isDisplayed(salesInvoiceNumber)) {
                    result = true;
                    driver.close();
                    driver.switchTo().window(currentWindow);
                } else {
                    result = false;
                }
            }
        }
        return result;

    }

}