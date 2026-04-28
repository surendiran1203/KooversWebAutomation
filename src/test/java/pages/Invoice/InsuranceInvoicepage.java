package pages.Invoice;

import com.github.javafaker.Faker;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

import java.util.List;
import java.util.Set;

public class InsuranceInvoicepage extends BasePage {

    private final By insuranceInvoiceButton = By.xpath("//th[text()='Insurance Invoice List(admin)']");
    private final By insuranceBillingBranchData = By.xpath("//div[@id=\"insuranceListContainer\"]//tbody//tr");
    private final String insuranceOrderNumber = "//div[@id=\"insuranceListContainer\"]//tbody//tr[%s]//td[2]";
    private final String insuranceArrowButton = "//div[@id=\"insuranceListContainer\"]//tbody//tr[%s]//td[4]";
    private final By billingBranchDropDown = By.xpath("//select[@id=\"billingBranchDL\"]");
    private final By billingBranchHeader = By.xpath("//h3[text()='Billing Branch']");
    private final String insuranceOrder = "//table[@id=\"myTable\"]//td[text()='%s']/following-sibling::td[2]";
    private final By customerTextbox = By.xpath("//input[@id=\"customerDL\"]");
    private final String customer = "//ul//li//div[contains(text(),'%s')]";
    private final By searchButton = By.xpath("//input[@value=\"search\"]");
    private final By invoiceSearchButton = By.xpath("//input[@value=\"Search\"]");
    private final By paymentTypeDropDown = By.id("paymentType");
    public String itemQtyTextBox = "//table[@id=\"invoicemyTable\"]//thead/following-sibling::tbody//tr[%s]//td[12]";
    private final By stackQtyTextbox = By.xpath("//input[contains(@id,'txtOrderQty')]");
    private final By deleteOrderItemOkButton = By.xpath("(//input[@id=\"btnAddMaterialItem\" and @value=\"Ok\"])[2]");
    private final By actionButton = By.xpath("(//*[@id=\"dropdownMenuLink\"])[1]");
    private final By saveButton = By.xpath("//a[text()='Save']");
    private final By invoiceNumberTextbox = By.xpath("//input[@id=\"inqnum1\"]");
    private final By dispatchRemark = By.xpath("//textarea[@id=\"dispatchremarks\"]");
    private final By updateButton = By.xpath("//input[@value=\"Update\"]");
    private final By hsnTextbox = By.xpath("//input[contains(@id,'itemHsn-')]");
    private final By getApproval = By.xpath("//input[@name=\"getApprovedButton\"]");
    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By printDropDown = By.xpath("//a[text()=' Print ']");
    private final By regularButton = By.xpath("//a[text()='Regular']");
    private final By taxInvoiceHeader = By.xpath("//span[text()='Tax Invoice']");

    public InsuranceInvoicepage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyInsuranceInvoice() {
        return isDisplayed(insuranceInvoiceButton);
    }

    public void clickInsuranceInvoice() {
        clickOnElement(insuranceInvoiceButton);
    }

    public boolean selectOrder(String orderNumber) {
        boolean result = false;
        if (isDisplayed(billingBranchHeader)) {
            selectFromDropDown(billingBranchDropDown, "  KRSV Innovative Auto Solutions Pvt. Ltd   ");
            waitForAllElementIsDisplayed(insuranceBillingBranchData);
            List<WebElement> orderList = driver.findElements(insuranceBillingBranchData);
            for (int i = 2; i <= orderList.size(); i++) {
                if (driver.findElement(By.xpath(dynamicLocators(insuranceOrderNumber, String.valueOf(i)))).getText()
                        .equals(orderNumber))
                    ;
                {
                    clickOnElement(By.xpath(dynamicLocators(insuranceArrowButton, String.valueOf(i))));

                    result = true;
                    break;

                }
            }

        } else {
            result = false;
        }
        return result;

    }

    public boolean chooseInsuranceOrder(String orderNo) throws InterruptedException {
        Thread.sleep(1000);
        if (isDisplayed(billingBranchHeader)) {
            // selectFromDropDown(billingBranchDropDown, " KRSV Innovative Auto Solutions
            // Pvt. Ltd ");
            selectFromDropDownByValue(billingBranchDropDown, "225100");
            String order = dynamicLocators(insuranceOrder, orderNo);
            waitUntilElementIsDisplayed(By.xpath(order));
            clickOnElement(By.xpath(order));
            return true;

        }
        return false;
    }

    public void searchInsuranceCustomer(String name) throws InterruptedException {
        enterTextOnElement(customerTextbox, name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        clickOnElement(By.xpath(dynamicLocators(customer, name)));
        clickOnElement(searchButton);
    }

    public void enterQyt() throws InterruptedException {
        //
        Thread.sleep(5000);
//        moveToElementAndClick(hsnTextbox);
//        //enterTextOnElement(hsnTextbox,"87089900");
//        if(driver.switchTo().alert().getText().equals("HSN Code should not be less than 6 digits"))
//        {
//            driver.switchTo().alert().accept();
//        }
//        moveToElementAndClick(hsnTextbox);
//        enterTextOnElement(hsnTextbox,"87089900");
        // driver.switchTo().alert().accept();
        Actions actions = new Actions(driver);
        selectFromDropDown(paymentTypeDropDown, "COD");

        moveToElementAndClick(By.xpath(String.format(itemQtyTextBox, 1)));
        actions.doubleClick(driver.findElement(By.xpath(String.format(itemQtyTextBox, "1"))));
        enterTextOnElement(stackQtyTextbox, "1");

        clickOnElement(deleteOrderItemOkButton);
        waitFor();
        // clickOnElement(hsnTextbox);
        // enterTextOnElement(hsnTextbox,"87089900");
//        enterTextOnElement(hsnTextbox,"870");
//        Thread.sleep(7000);
//        clickOnElement(hsnTextbox);
//        Thread.sleep(3000);
//        if(driver.switchTo().alert().getText().contains("HSN Code should not be less than 6 digits"))
//        {
//            driver.switchTo().alert().accept();
//            enterTextOnElement(hsnTextbox,"87089900");
//        }
//        enterTextOnElement(hsnTextbox,"87089900");
//        waitFor();
        clickAction(actionButton, saveButton);

        clickOnElement(saveButton);
//        clickOnElement(getApproval);
//
//        Thread.sleep(11000);
//        wait.until(ExpectedConditions.alertIsPresent());
//        String msg = driver.switchTo().alert().getText();
//        if (msg.equals("Your Invoice is Hold.")) {
//            driver.switchTo().alert().accept();
//        }

    }

    public void searchInvoiceNumber(String number) {
        enterTextOnElement(invoiceNumberTextbox, number);
        clickOnElement(invoiceSearchButton);

    }

    public boolean editDispatchRemark() {
        waitUntilElementIsDisplayed(dispatchRemark);
        driver.findElement(dispatchRemark).clear();
        enterTextOnElement(dispatchRemark, "demo test " + new Faker().random().toString());
        clickOnElement(updateButton);
        wait.until(ExpectedConditions.alertIsPresent());
        boolean result = false;
        wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("The message is   " + driver.switchTo().alert().getText());
        if (driver.switchTo().alert().getText() != null) {
            driver.switchTo().alert().accept();
            result = true;
        } else {

        }
        return result;
    }

    public boolean verifyDispatchUpdateDispatch(String message, String number) throws InterruptedException {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//td[text()='%s']", number)));
        Thread.sleep(1000);
        System.out.println(
                "***********************" + getTextOnElement(By.xpath(dynamicLocators("//td[text()='%s']", number))));
        if (isDisplayed(By.xpath(dynamicLocators("//td[text()='%s']", number)))) {

            result = true;
        } else {
            result = false;
            System.out.println("*****************");
        }
        return result;
    }

    public void enterDate() {
        System.out.println("The date is " + getTodayDate());
        datePicker(fromDate, getTodayDate());
        datePicker(toDate, getTodayDate());
        clickOnElement(invoiceSearchButton);

    }

    public boolean clickPrintAndChooseRegular() throws InterruptedException {
        doubleClick(printDropDown);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(regularButton)) {
                    clickOnElement(regularButton);
                    break;
                } else {
                    clickOnElement(printDropDown);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        String handle = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String window : handles) {
            if (!handle.equals(window)) {
                driver.switchTo().window(window);
            }
        }

        if (isDisplayed(taxInvoiceHeader)) {
            driver.close();
            driver.switchTo().window(handle);

            return true;
        }
        return false;

    }

}
