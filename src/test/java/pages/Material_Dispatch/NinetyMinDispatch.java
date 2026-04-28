package pages.Material_Dispatch;

import api.RestResource;
import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class NinetyMinDispatch extends BasePage {

    private final By ninetyMinButton = By.xpath("//th[text()='90 Mins Invoice Dispatch']");
    private final By opneTypeDispatch = By.xpath("(//td[text()='OPEN'])/following-sibling::td[6]//input");
    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By invoiceStatusList = By.xpath("//table[@id=\"myTable\"]//td[4]");
    private final By dispatchDetailsPopupTitle = By.xpath("//h3[text()='Dispatch Details']");
    private final By cancelInvoice = By.xpath("//input[@value=\"Cancel Invoice\"]");
    private final By cancelRemark = By.xpath("//textarea[@id=\"txtCancelComments\"]");
    private final By cancelRemarkSaveButton = By.xpath("//input[@id=\"txtOrderReasonStatus\"]");
    private final By cancelRemarkTitle = By.xpath("//h3[text()='Cancel Remarks']");
    // private final By dispatchButton = By.xpath("")
    private final By dispatchInvoiceStatus = By.xpath("(//table[@id=\"myTable\"]//tr//td)[4]");
    private String invoiceName = "", grandTotal = "", Invoicenumber = "", invoiceStatusValue = "";
    private final By rescheduleInvoiceNumber = By.xpath("//td[text()='OPEN']/preceding-sibling::td[2]");
    private final String disptachButton = "//td[text()='%s']/following-sibling::td[9]";
    private final By dispatchDetailsPopUpTitle = By.xpath("//h3[text()='Dispatch Details']");
    private final By okButton = By.xpath("//input[@id=\"dispatchDetailsOk\"]");
    private final String invoiceStatusData = "//td[text()='%s']/following-sibling::td[2]";
    private final By vehicleType = By.xpath("//select[@id=\"dispatchVehicle\"]");
    private final By driverName = By.xpath("(//label[text()='Employee Name :']/following-sibling::input)[1]");
    private final By dispatchDate = By.xpath("//input[@id=\"estDeliveryDate\"]");
    private final By driverMobileNumber = By.xpath("//input[@id=\"driverPhoneNumber\"]");
    private final By eInvoice = By.xpath("//a[text()=' E Invoice ']");
    private final By eInvoiceErrorDetailsPopUpTitle = By.xpath("//h4[text()='E-INVOICE ERRORS DETAILS']");
    private final By eInvoiceIssueDetails = By.xpath("//a[text()='E Invoice Issue Details']");
    private final By eInvoiceGenerate = By.xpath("//a[text()='E Invoice Generate']");
    private final By invoiceTextbox = By.xpath("//input[@name=\"inqnum1\"]");
    private final By dispatchButton = By.xpath("(//input[@value=\"Dispatch\"])[1]");
    private final By invoiceStatus = By.xpath("//table[@id=\"myTable\"]//td[4]");
    private final By rescheduleButton = By.xpath("//input[@name=\"reschueduleDispatch\"]");
    private final By vehicleNumber = By.xpath("//input[@name=\"dispatchVehicleNum\"]");
    private final By courierNumber = By.xpath("//input[@name=\"courierDocketNo\"]");
    private final By routDropDown = By.xpath("//select[@id=\"dispatchRouteTxt\"]");
    private final By transportVendorName = By.xpath("//input[@id=\"transvendorDL\"]");
    private final By paymentType = By.xpath("//select[@id=\"dispatchPaymentType\"]");
    private final By transportInvoiceNumber = By.xpath("//input[@id=\"dispatchinvoiceNum\"]");
    private final By transportInvoiceAmt = By.xpath("//input[@id=\"dispatchinvoiceAmt\"]");
    private final By transportInvoiceDate = By.xpath("//input[@id=\"dispatchinvoicedate\"]");

    public NinetyMinDispatch(WebDriver driver) {
        super(driver);
    }

    public boolean verifyNinetyMinButton() {

        return isDisplayed(ninetyMinButton);
    }

    public void clickNinetyMinButton() {
        clickOnElement(ninetyMinButton);
    }

    public void clickOpenTypeDispatch() {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-12-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, "23-12-2024");
        clickOnElement(searchButton);
        clickAction(opneTypeDispatch, dispatchDetailsPopupTitle);
    }

    public boolean clickDispatchButton() {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-09-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, "02-10-2024");
        clickOnElement(searchButton);
        waitFor();
        Invoicenumber = getTextOnElement(rescheduleInvoiceNumber);
        System.out.println("The invoice number " + Invoicenumber);
        invoiceStatusValue = getTextOnElement(dispatchInvoiceStatus);
        clickAction(By.xpath(dynamicLocators(disptachButton, Invoicenumber)), dispatchDetailsPopUpTitle);
        System.out.println("dispach clicked" + dynamicLocators(disptachButton, Invoicenumber));
        if (isDisplayed(dispatchDetailsPopUpTitle)) {
            // clickOnElement(okButton);
            return true;
        }
        return false;
    }

    public boolean verifyRescheduleDataInNinetyMin(String value) throws InterruptedException {
        Thread.sleep(5000);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(invoiceStatusData, Invoicenumber)));
        System.out.println("The data is " + dynamicLocators(invoiceStatusData, Invoicenumber));
        if (getTextOnElement(By.xpath(dynamicLocators(invoiceStatusData, Invoicenumber))).equals(value)) {
            return true;
        }
        return false;
    }

    public void clickEInvoiceIssueDetails() {
        clickAction(eInvoice, eInvoiceIssueDetails);

        clickOnElement(eInvoiceIssueDetails);
    }

    public boolean clickGenerateEInvoice() {
        boolean result = false;
        try {
            clickOnElement(eInvoice);
            try {
                for (int i = 0; i < 3; i++) {
                    clickOnElement(eInvoice);
                    Thread.sleep(700);
                    if (isDisplayed(eInvoiceGenerate)) {
                        clickOnElement(eInvoiceGenerate);
                        break;
                    } else {
                        clickOnElement(eInvoice);
                        Thread.sleep(700);
                    }
                }
                result = true;
            } catch (Exception e) {

            }
            // clickOnElement(eInvoice);
            // clickOnElement(eInvoiceGenerate);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    public void searchInvoice(String number) {
        enterTextOnElement(invoiceTextbox, number);
        clickOnElement(searchButton);
        waitFor();
        clickOnElement(dispatchButton);
    }

    public boolean verifyDispatchedStatus(String id) {
        enterTextOnElement(invoiceTextbox, id);
        clickOnElement(searchButton);
        waitUntilElementIsDisplayed(invoiceStatus);
        if (getTextOnElement(invoiceStatus).equals("DISPATCHED")) {
            return true;

        }
        return false;

    }

    public boolean verifyOPENStatus(DispatchDetailspage dispatchDetailspage) throws InterruptedException {
        System.out.println("the invoice number is " + dispatchDetailspage.scenarioContext.getInvoiceNo());
        driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(7000));
        Thread.sleep(5000);
        enterTextOnElement(invoiceTextbox, dispatchDetailspage.scenarioContext.getInvoiceNo());
        clickOnElement(searchButton);
        waitUntilElementIsDisplayed(invoiceStatus);
        if (getTextOnElement(invoiceStatus).equals("OPEN")) {
            return true;

        }
        return false;

    }

    public boolean verifyIRNErrorInquiry() {
        boolean result = false;

        Set<String> windowHandles = driver.getWindowHandles();
        for (String handle : windowHandles) {
            if (!handle.equals(mainWindowHandle)) {
                driver.switchTo().window(handle);
                // Switch to the first new tab found
                if (isDisplayed(eInvoiceErrorDetailsPopUpTitle)) {

                    result = true;
                } else {
                    result = false;
                }
            }
        }

        // Close the new tab
        driver.close();

        // Switch back to the main window
        driver.switchTo().window(mainWindowHandle);

        return result;

    }

    public void enterMandatoryFieldsForRescheduleInNinetyMin(String name, String number, String id)
            throws InterruptedException {
        // clickOnElement(dispatchedTypeDispatchButton);
        Invoicenumber = id;
        System.out.println("The invoice number " + Invoicenumber);

        // clickOnElement(By.xpath(dynamicLocators(disptachButton,Invoicenumber)));

        // if(isDisplayed(dispatchDetailsPopUpTitle))
        {
            Select select = new Select(driver.findElement(vehicleType));
            if (select.getFirstSelectedOption().equals("AUTO(3-WHEEL)")) {
                selectFromDropDown(vehicleType, "BIKER");
            } else if (select.getFirstSelectedOption().equals("BIKER")) {
                selectFromDropDown(vehicleType, "AUTO(3-WHEEL)");
            }
            enterTextOnElement(driverName, name);

            waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            clickOnElement(By.xpath(dynamicLocators("//div[text()='%s']", name)));
//            enterTextOnElement(driverName,name);
            datePicker(dispatchDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
            enterTextOnElement(driverMobileNumber, number);
            clickOnElement(okButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            Thread.sleep(5000);
            // return true;

        }
        // return false;
    }

    public void enterRescheduleInNinetyMin(String name, String number, String id) throws InterruptedException {
        // clickOnElement(dispatchedTypeDispatchButton);
        // Invoicenumber = id;
        // System.out.println("The invoice number "+Invoicenumber);

        // clickOnElement(By.xpath(dynamicLocators(disptachButton,Invoicenumber)));

        // if(isDisplayed(dispatchDetailsPopUpTitle))

        {
            Select select = new Select(driver.findElement(vehicleType));
            if (select.getFirstSelectedOption().equals("AUTO(3-WHEEL)")) {
                selectFromDropDown(vehicleType, "BIKER");
            } else if (select.getFirstSelectedOption().equals("BIKER")) {
                selectFromDropDown(vehicleType, "AUTO(3-WHEEL)");
            }
            Thread.sleep(5000);
            enterTextOnElement(driverName, name);

            waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            clickOnElement(By.xpath(dynamicLocators("//div[text()='%s']", name)));
//            enterTextOnElement(driverName,name);
            datePicker(dispatchDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
            enterTextOnElement(driverMobileNumber, number);
            enterTextOnElement(vehicleNumber, "KA09MB6665");
            enterTextOnElement(courierNumber, new Faker().number().randomNumber(5, true) + "");
            selectFromDropDown(routDropDown, "ROUTE-1");
            enterTextOnElement(transportVendorName, "Akash MM");
            selectFromDropDown(paymentType, "PAID");
            enterTextOnElement(transportVendorName, new Faker().name().firstName());
            enterTextOnElement(transportInvoiceNumber, new Faker().number().randomNumber(6, true) + "");
            enterTextOnElement(transportInvoiceAmt, "200");
            datePicker(transportInvoiceDate, getTodayDate());
            clickOnElement(okButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            Thread.sleep(5000);
            // return true;

        }

        // return false;
    }

    public void enterRescheduleDispatchInNinetyMin(String name, String number, String id) throws InterruptedException {

        waitUntilElementIsDisplayed(dispatchButton);
        clickOnElement(dispatchButton);

        // Invoicenumber = id;
        // System.out.println("The invoice number "+Invoicenumber);

        // clickOnElement(By.xpath(dynamicLocators(disptachButton,Invoicenumber)));

        // if(isDisplayed(dispatchDetailsPopUpTitle))
        {
            Select select = new Select(driver.findElement(vehicleType));
            if (select.getFirstSelectedOption().equals("AUTO(3-WHEEL)")) {
                selectFromDropDown(vehicleType, "BIKER");
            } else if (select.getFirstSelectedOption().equals("BIKER")) {
                selectFromDropDown(vehicleType, "AUTO(3-WHEEL)");
            }
            enterTextOnElement(driverName, name);

            waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            clickOnElement(By.xpath(dynamicLocators("//div[text()='%s']", name)));
//            enterTextOnElement(driverName,name);
            datePicker(dispatchDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
            enterTextOnElement(driverMobileNumber, number);
            enterTextOnElement(vehicleNumber, "KA09MB6665");
            enterTextOnElement(courierNumber, new Faker().number().randomNumber(5, true) + "");
            selectFromDropDown(routDropDown, "ROUTE-1");
            enterTextOnElement(transportVendorName, "Akash MM");
            selectFromDropDown(paymentType, "PAID");
            enterTextOnElement(transportVendorName, new Faker().name().firstName());
            enterTextOnElement(transportInvoiceNumber, new Faker().number().randomNumber(6, true) + "");
            enterTextOnElement(transportInvoiceAmt, "200");
            datePicker(transportInvoiceDate, getTodayDate());
            clickOnElement(rescheduleButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            Thread.sleep(5000);
            // return true;

        }
        // return false;
    }

    public void enterMandatoryFieldsForRescheduleDispatchInNinetyMin(String name, String number, String id)
            throws InterruptedException {
        // clickOnElement(dispatchedTypeDispatchButton);
        Thread.sleep(3000);
        clickOnElement(dispatchButton);
        Invoicenumber = id;
        System.out.println("The invoice number " + Invoicenumber);

        // clickOnElement(By.xpath(dynamicLocators(disptachButton,Invoicenumber)));

        // if(isDisplayed(dispatchDetailsPopUpTitle))
        {
            Select select = new Select(driver.findElement(vehicleType));
            if (select.getFirstSelectedOption().equals("AUTO(3-WHEEL)")) {
                selectFromDropDown(vehicleType, "BIKER");
            } else if (select.getFirstSelectedOption().equals("BIKER")) {
                selectFromDropDown(vehicleType, "AUTO(3-WHEEL)");
            }
            enterTextOnElement(driverName, name.substring(0, 4));

            waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            clickOnElement(By.xpath(dynamicLocators("//div[text()='%s']", name)));
//            enterTextOnElement(driverName,name);
            datePicker(dispatchDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
            enterTextOnElement(driverMobileNumber, number);
            clickOnElement(rescheduleButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            Thread.sleep(5000);
            // return true;

        }
        // return false;
    }

    public boolean verifyInvoiceStatusAllSearch() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", " DISPATCHED", "DELIVERED", "CANCELLED"));
        try {
            for (WebElement element : starusList) {
                String elementText = element.getText().trim().toLowerCase(); // Normalize the WebElement text

                switch (elementText) {
                    case "open":
                    case "ready to dispatch":
                    case "dispatched":
                    case "delivered":
                    case "cancelled":
                        result = true; // Status found
                        System.out.println("Found status: " + elementText);
                        break; // Exit switch if a match is found
                    default:
                        // Handle unmatched status if needed
                        break;
                }

                if (result) {
                    break; // Exit loop if a match is found
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print any exceptions that occur
        }

        // Output the result
        if (result) {
            System.out.println("Status found in the list!");
        } else {
            System.out.println("Status not found.");
        }
        return result;
    }

    public boolean verifyInvoiceStatusReadyToDispatchSearch() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", " DISPATCHED", "DELIVERED", "CANCELLED"));
        try {
            for (WebElement element : starusList) {
                String elementText = element.getText().trim().toLowerCase(); // Normalize the WebElement text

                switch (elementText) {

                    case "ready to dispatch":

                        result = true; // Status found
                        System.out.println("Found status: " + elementText);
                        break; // Exit switch if a match is found
                    default:
                        // Handle unmatched status if needed
                        break;
                }

                if (result) {
                    break; // Exit loop if a match is found
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print any exceptions that occur
        }

        // Output the result
        if (result) {
            System.out.println("Status found in the list!");
        } else {
            System.out.println("Status not found.");
        }
        return result;
    }

    public boolean verifyInvoiceStatusDispatchSearch() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", " DISPATCHED", "DELIVERED", "CANCELLED"));
        try {
            for (WebElement element : starusList) {
                String elementText = element.getText().trim().toLowerCase(); // Normalize the WebElement text

                switch (elementText) {

                    case "dispatched":

                        result = true; // Status found
                        System.out.println("Found status: " + elementText);
                        break; // Exit switch if a match is found
                    default:
                        // Handle unmatched status if needed
                        break;
                }

                if (result) {
                    break; // Exit loop if a match is found
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print any exceptions that occur
        }

        // Output the result
        if (result) {
            System.out.println("Status found in the list!");
        } else {
            System.out.println("Status not found.");
        }
        return result;
    }

    public boolean verifyInvoiceStatusDeliveredSearch() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", " DISPATCHED", "DELIVERED", "CANCELLED"));
        try {
            for (WebElement element : starusList) {
                String elementText = element.getText().trim().toLowerCase(); // Normalize the WebElement text

                switch (elementText) {

                    case "delivered":

                        result = true; // Status found
                        System.out.println("Found status: " + elementText);
                        break; // Exit switch if a match is found
                    default:
                        // Handle unmatched status if needed
                        break;
                }

                if (result) {
                    break; // Exit loop if a match is found
                }
            }
        } catch (Exception e) {
            e.printStackTrace(); // Print any exceptions that occur
        }

        // Output the result
        if (result) {
            System.out.println("Status found in the list!");
        } else {
            System.out.println("Status not found.");
        }
        return result;
    }

    public boolean cancelInvoice() {
        clickOnElement(cancelInvoice);
        if (isDisplayed(cancelRemarkTitle)) {
            enterTextOnElement(cancelRemark, "demo test");
            clickOnElement(cancelRemarkSaveButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            return true;
        }
        return false;

    }

    public boolean verifyInvoiceStatusCancelledSearch() {
        boolean result = false;
        datePicker(fromDate, "01-08-2024");
        clickOnElement(searchButton);
        result = isDisplayed(invoiceStatusList);
        if (result) {
            List<WebElement> starusList = driver.findElements(invoiceStatusList);
            List<String> status = new ArrayList<>();
            status.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", " DISPATCHED", "DELIVERED", "CANCELLED"));
            try {
                for (WebElement element : starusList) {
                    String elementText = element.getText().trim().toLowerCase(); // Normalize the WebElement text

                    switch (elementText) {

                        case "cancelled":
                            result = true; // Status found
                            System.out.println("Found status: " + elementText);
                            break; // Exit switch if a match is found
                        default:
                            // Handle unmatched status if needed
                            break;
                    }

                    if (result) {
                        break; // Exit loop if a match is found
                    }
                }
            } catch (Exception e) {
                e.printStackTrace(); // Print any exceptions that occur
            }

            // Output the result
            if (result) {
                System.out.println("Status found in the list!");
            } else {
                System.out.println("Status not found.");
            }
        } else {

        }
        return result;
    }
}
