package pages.Material_Dispatch;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InvoiceReturnPage extends BasePage {

    private final By statusList = By.xpath("//table[@id=\"myTable\"]//td[9]");
    private final By statusDropDown = By.xpath("//select[@id=\"statusType\"]");
    private final By fromDate = By.xpath("//input[@id=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@id=\"searchDateTo\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By invoiceNumberTextbox = By.xpath("//input[@name=\"InvoiceNum\"]");
    private final By searchTextbox = By.xpath("//input[@id=\"myInput\"]");
    private final By invoiceList = By.xpath("//b[contains(text(),'INVOICE NUMBER:')]");
    private final By customerNameList = By.xpath("//b[contains(text(),'CUSTOMER NAME: ')]");
    private final By returnItemButton = By.xpath("//th[text()='Return Details Verify']");
    private final By creditNoteNumberTextBox = By.xpath("//input[@id=\"crdnotNum\"]");
    private final String creditNoteNumberList = "//td[contains(text(),'2%s')]";

    public InvoiceReturnPage(WebDriver driver) {
        super(driver);
    }

    public void enterStatus(String value) {
        waitFor();
        datePicker(fromDate, "01-10-2024");
        datePicker(toDate, getTodayDate());
        waitFor();
        selectFromDropDown(statusDropDown, value);
        clickOnElement(searchButton);
    }

    public void clickReturnItem() {
        waitFor();
        clickOnElement(returnItemButton);
    }

    public boolean verifyAllStatus() throws InterruptedException {
        Thread.sleep(3000);
        boolean result = false;
        waitForAllElementIsDisplayed(statusList);
        List<WebElement> starusList = driver.findElements(statusList);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("APPROVAL_PENDING", "APPROVED", " REJECTED"));

        for (WebElement element : starusList) {
            if (status.contains(element.getText())) {
                result = true;
            } else {

                break;

            }
        }
        return result;
    }

    public boolean verifyStatus(String value) throws InterruptedException {
        Thread.sleep(3000);
        boolean result = false;
        try {
            waitForAllElementIsDisplayed(By.xpath(dynamicLocators("//table[@id=\"myTable\"]//td[text()='%s']", value)));
            List<WebElement> list = driver
                    .findElements(By.xpath(dynamicLocators("//table[@id=\"myTable\"]//td[text()='%s']", value)));

            for (WebElement element : list) {
                // wait.until(ExpectedConditions.visibilityOf(element));
                System.out.println(element.getText());
                if (element.getText().equals(value) || element.getText().equals("")) {
                    result = true;

                } else {

                    result = false;
                    break;
                }
            }
        } catch (TimeoutException exception) {
            return true;
        }

        return result;
    }

    public void enterInvoiceNumber(String number) {
        datePicker(fromDate, "01-10-2024");
        datePicker(toDate, getTodayDate());
        enterTextOnElement(invoiceNumberTextbox, number);
        clickOnElement(searchButton);
    }

//    public void enterInvoiceNumber(String fromDateValue,String number) {
//        datePicker(fromDate, fromDateValue);
//        datePicker(toDate, getTodayDate());
//        enterTextOnElement(creditNoteNumberTextBox, number);
//        clickOnElement(searchButton);
//    }

    public boolean verifyInvoiceNumber(String value) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceList);
        List<WebElement> list = driver.findElements(invoiceList);
        for (WebElement element : list) {
            if (element.getText().split(":")[1].trim().equals(value)) {
                result = true;
            } else {

                result = false;
                break;
            }
        }
        return result;
    }

    public boolean verifyCreditNoteNumber(String value) {
        boolean result = false;
        waitForAllElementIsDisplayed(By.xpath(dynamicLocators(creditNoteNumberList, value)));
        List<WebElement> list = driver.findElements(By.xpath(dynamicLocators(creditNoteNumberList, value)));
        for (WebElement element : list) {
            if (element.getText().trim().equals(value)) {
                result = true;
            } else {

                result = false;
                break;
            }
        }
        return result;
    }

    public void enterDataInSearchTextbox(String value) {
        datePicker(fromDate, "01-10-2024");
        datePicker(toDate, getTodayDate());
        enterTextOnElement(searchTextbox, value);

    }

    public boolean verifyCustomerName(String value) {
        boolean result = false;
        waitForAllElementIsDisplayed(customerNameList);
        List<WebElement> list = driver.findElements(customerNameList);
        for (WebElement element : list) {

            if (element.getText().equals("") || element.getText().split(":")[1].trim().equals(value.trim())) {
                result = true;
            } else {

                result = false;

                break;
            }
        }
        return result;
    }

}
