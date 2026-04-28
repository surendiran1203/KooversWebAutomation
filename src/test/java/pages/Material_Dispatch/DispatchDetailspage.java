package pages.Material_Dispatch;

import api.RestResource;
import com.github.javafaker.Faker;
import context.ScenarioContext;
import io.cucumber.java.en_old.Ac;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.formula.atp.Switch;
import org.jsoup.internal.StringUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class DispatchDetailspage extends BasePage {
    private final By materialDispatch = By.xpath("//h4//b[text()='Material Dispatch']");
    private final By enterDispatchDetails = By.xpath("//th[text()='Enter Dispatch Details']");
    private final By fromDate = By.xpath("//input[@name=\"searchDateFrom\"]");
    private final By toDate = By.xpath("//input[@name=\"searchDateTo\"]");
    private final By rout = By.xpath("//select[@id=\"txtRoute\"]");
    private String routText = "All";
    private final By dispatchPageTitle = By.xpath("//h4[text()='INVOICE DISPATCH']");
    private final By companyBranch = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final By invoiceStatus = By.xpath("//select[@id=\"statusId\"]");
    private final By invoiceNUmber = By.xpath("//input[@name=\"inqnum1\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final String amount = "//td[text()='%s']/following-sibling::td[5]";
    private final By invoiceStatusList = By.xpath("//table[@id=\"myTable\"]//tr//td[4]");
    private final By readyToDispatchInvoiceStatusValue = By
            .xpath("//span[text()='READY TO DISPATCH:']/following-sibling::span[1]");
    private final By openInvoiceStatusValue = By.xpath("//span[text()='OPEN:']/following-sibling::span[1]");
    private final By cancelInvoiceStatucValue = By.xpath("//span[text()='CANCELLED:']/following-sibling::span[1]");
    private final By dispatchInvoiceStatucValue = By.xpath("//span[text()='DISPATCHED:']/following-sibling::span[1]");
    private final By deliveredInvoiceStatus = By.xpath("//span[text()='DELIVERED:']/following-sibling::span[1]");
    public String status;
    private final By companyBranchDropDown = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final By invoiceNumberList = By.xpath("//table[@id=\"myTable\"]//tr//td[2]");
    private final By searchTextbox = By.xpath("//input[@id=\"myInput\"]");
    private final By customerName = By.xpath("//table[@id=\"myTable\"]//tr//td[1]");
    private final By viewDispatchOrder = By.xpath("(//input[@value=\"Dispatch\"]/../following-sibling::td[1]/i)[1]");
    private final By dispatchInvoiceNumber = By.xpath("(//td[text()='Invoice #: ']/following-sibling::td)[2]");
    private final By cName = By.xpath("(//td[text()='Customer Name: ']/following-sibling::td)[2]");
    private final By dispatchInvoiceCustomerName = By
            .xpath("(//td[text()='Customer Name: ']/following-sibling::td)[2]");
    private final By dispatchHsnNUmber = By
            .xpath("((//table[@id=\"invoicemyTable\"])[2]//tbody//tr//td[3][text()!=''])");
    private String invoiceName = "", grandTotal = "", Invoicenumber = "", invoiceStatusValue = "";
    private Set<String> hsnNumber = new HashSet<>();
    private final By dispatchGrandTotal = By.xpath("//label[@id=\"txtgrandTotalPrint\"]");
    private final By printButton = By.xpath("//a[@id=\"dropdownMenuLink\" and text()=' Print ']");
    private final String printType = "//a[text()='%s']";
    private final By salesPrintInvoiceCustomerName = By.xpath("//span[@id=\"txtName\"]");
    private final String performaCustomerName = "(//span[contains(text(),'%s')])[1]";
    private final By salesInvoiceTitle = By.xpath("//span[text()='Tax Invoice']");
    private final By salesInvoiceGrandTotal = By
            .xpath("//b[contains(text(),'Invoice Total')]/../following-sibling::td/b");
    private final By performaGrandTotal = By.xpath("//td[text()='Invoice Total']/following-sibling::td/b");
    private final By salesInvoiceHshNumber = By.xpath("(//tr//td[@class=\"itemsTable\"][3])");
    private final By performaHsnNumber = By.xpath("//tr//td[3]/b");
    private final By pickListCustomerName = By.xpath("//b[contains(text(),'Customer Name: ')]");
    private final By pickListHsnList = By
            .xpath("((//div[@id=\"resultContainer\"]//table//td/b[text()!=''])[2]/../following-sibling::td/b)[1]");
    private final By pickListInvoiceNo = By.xpath("//b[contains(text(),'Invoice Number:')]");
    private final By dispatchDetailsMandatoryErrorFields = By.xpath("//label[text()='This field is required.']");
    private final By dispatchButton = By.xpath("(//input[@value=\"Dispatch\"])[1]");
    private final By firstItemDispatchButton = By.xpath(
            " (//tr[@style=\"background-color:green;color: black;\"]//td[text()='OPEN']//following-sibling::td[6])[1]");
    private final By dispatchDetailsPopUpTitle = By.xpath("//h3[text()='Dispatch Details']");
    private final By okButton = By.xpath("//input[@id=\"dispatchDetailsOk\"]");
    private final By mandatoryErrorMessage = By.xpath("//label[text()='This field is required.']");

    private final By driverName = By.xpath("(//label[text()='Employee Name :']/following-sibling::input)[1]");
    private final By dispatchDate = By.xpath("//input[@id=\"estDeliveryDate\"]");
    private final By driverMobileNumber = By.xpath("//input[@id=\"driverPhoneNumber\"]");
    private final By vehicleNumber = By.xpath("//input[@name=\"dispatchVehicleNum\"]");
    private final By courierNumber = By.xpath("//input[@name=\"courierDocketNo\"]");
    private final By transportInvoiceNumber = By.xpath("//input[@id=\"dispatchinvoiceNum\"]");
    private final By transportInvoiceAmt = By.xpath("//input[@id=\"dispatchinvoiceAmt\"]");
    private final By transportInvoiceDate = By.xpath("//input[@id=\"dispatchinvoicedate\"]");
    private final By noBoxs = By.xpath("//input[@id=\"dispatchinvoicebox\"]");
    private final By weightTextbox = By.xpath("//input[@id=\"dispatchinvoiceweight\"]");
    private final By locationtTextBox = By.xpath("//input[@id=\"dispatchinvoiceweight\"]");

    private final By rescheduleButton = By.xpath("//input[@id=\"reschueduleDispatch\"]");
    private final By updatedDriverName = By.xpath("//table[@id=\"salesReport\"]//td[2]");
    private final By paymentMode = By.xpath("//select[@id=\"dispatchPaymentType\"]");
    private final By vehicleType = By.xpath("//select[@id=\"dispatchVehicle\"]");
    private final By dispatchInvoiceStatus = By.xpath("(//table[@id=\"myTable\"]//tr//td)[4]");
    private final By openTypeDispatchButton = By.xpath("(//td[text()='OPEN']/following-sibling::td[6])[1]");
    private final By dispatchedTypeDispatchButton = By.xpath("(//td[text()='DISPATCHED']/following-sibling::td[6])[1]");
    private final By statusDropDown = By.xpath("(//a[@id=\"dropdownMenuLink\"])[1]");
    private final By updateStatus = By.xpath("(//td//a[text()=\"Update Status\"])[1]");
    private final By receivedBy = By.xpath("//input[@id=\"received\"]");
    private final By receivedDate = By.xpath("//input[@id=\"receivedDate\"]");
    private final By remark = By.xpath("//textarea[@id=\"updateComments\"]");
    private final By updateOkButton = By.xpath("//input[@id=\"statusAdd\"]");
    private final By statusDrop = By.xpath("//select[@id=\"itemStatusDL\"]");
    private final By packedByDropDown = By.xpath("//select[@id=\"packedBy\"]");
    private final By checkedBy = By.xpath("//select[@id=\"checkedBy\"]");
    private final By updateremarkButton = By.xpath("(//a[text()='Update Remarks'])[1]");
    private final By remarktextarea = By.xpath("//textarea[@id=\"updateRemarks\"]");
    private final By updateremarkOkButton = By.xpath("//input[@id=\"statusRemark\"]");
    private final By eWayBill = By.xpath("(//a[text()='E-Way No Update'])[1]");
    private final By eWayBillTextbox = By.xpath("//input[@id=\"txtewaybill\"]");
    private final By eWaybillHeader = By.xpath("//h3[text()=\"Update E-Way Number\"]");
    private final By eWayBillOkButton = By.xpath("//input[@id=\"statusAddEway\"]");
    private final By rescheduleInvoiceNumber = By
            .xpath("//table[@id=\"myTable\"]//tr//td[4][text()='OPEN']/preceding-sibling::td[2]");
    private final String disptachButton = "//td[text()='%s']/following-sibling::td[9]";
    private final By invoiceTextbox = By.xpath("//input[@name=\"inqnum1\"]");
    private final By greenColor = By.xpath("//tr[@style=\"background-color:green;color: black;\"]");
    private final By pinkColor = By.xpath("(//tr[@style=\"background-color:pink;color: black;\"])[1]");
    private final By redColor = By.xpath("//tr[@style='background-color:red;color: black;']");
    // public static String invoiceNo;
    public ScenarioContext scenarioContext = new ScenarioContext();
    private final By updateStatusRemark = By.xpath("//textarea[@id=\"updateComments\"]");
    private final By invoiceStatuslistData = By.xpath("//table[@id='myTable']//td[4]");
    private final By icon = By.xpath("//img[@id='headermenuicon']");

    public DispatchDetailspage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyDispatchBtton() {

        waitUntilElementIsDisplayed(materialDispatch);
        return isDisplayed(materialDispatch);
    }

    public void Hamburger_icon() {
        try {
            Thread.sleep(1000);
            clickOnElement(icon);
        } catch (Exception e) {

        }

    }

    public void clickMaterialDispatch() throws InterruptedException {

        // clickOnElement(materialDispatch);
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(materialDispatch);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(enterDispatchDetails));
                    if (isDisplayed(enterDispatchDetails)) {
                        break;
                    } else {
                        clickOnElement(enterDispatchDetails);
                    }
                } catch (Exception e1) {

                }
            }
        }

    }

    public boolean enterAndFilterForOpenInvoiceStatuc(String statusValue) throws Exception {

        String value = "";
        driver.navigate().refresh();
        Thread.sleep(5000);
        datePicker(fromDate, new RestResource().dbDateFormatter(LocalDate.now().minusDays(2).toString()));
        Thread.sleep(500);
        clickOnElement(searchButton);
        Thread.sleep(500);
        waitUntilElementIsDisplayed(searchTextbox);
        driver.findElement(searchTextbox).clear();
        enterTextOnElement(searchTextbox, statusValue);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();

        boolean result = false;
        if (statusValue.equals("OPEN")) {
            waitUntilElementIsDisplayed(openInvoiceStatusValue);
            value = getTextOnElement(openInvoiceStatusValue);
            System.out.println("The value is " + value);
        }

        int i = 0;
        if (result) {
            waitForAllElementIsDisplayed(invoiceStatusList);
            List<WebElement> starusList = driver.findElements(invoiceStatusList);
            List<String> status = new ArrayList<>();
            status.addAll(Arrays.asList(statusValue));
            if (starusList.size() > 0) {
                for (WebElement element : starusList) {
                    if (status.contains(element.getText())) {
                        i++;

                    } else {

                        break;

                    }
                }
            } else {
                // result = true;
            }
        } else {

        }
        System.out.println("The value " + value + " " + i);
        if (i == Integer.parseInt(value)) {
            result = true;
        } else {
            result = false;
        }
        return result;

    }

    public void selectWhiteFieldBranch()
    {
        selectFromDropDown(companyBranchDropDown,"KRSV Innovative Auto Solutions Pvt Ltd (Connect-Whitefield)");
    }

    public void enterSearchTextBox(String value) {
        try {

            Thread.sleep(5000);
            waitUntilElementIsDisplayed(searchTextbox);
            driver.findElement(searchTextbox).clear();
            enterTextOnElement(searchTextbox, value);
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.BACK_SPACE).perform();
            // clickOnElement(searchButton);

//            Actions actions = new Actions(driver);
//            actions.sendKeys(Keys.BACK_SPACE).perform();
            // clickOnElement(searchButton);
            Thread.sleep(500);
            clickOnElement(searchButton);
            driver.findElement(searchTextbox).clear();
            enterTextOnElement(searchTextbox, value.trim());
            Thread.sleep(500);
//            WebElement textbox = driver.findElement(searchButton);
//            Thread.sleep(500);
//            textbox.clear();
//            System.out.println("^^^^^^^^^^^^^^^^"+value.substring(0,value.length()-2));
//            textbox.sendKeys(value.substring(0,value.length()-2));
//            Thread.sleep(500);
        } catch (Exception e) {

        }

    }

    public boolean verifyEnterMaterialDispatch() {
        waitUntilElementIsDisplayed(enterDispatchDetails);
        return isDisplayed(enterDispatchDetails);
    }

    public void clickEnterMaterialDispatch() {

        try {
            // clickOnElement(enterDispatchDetails);
            driver.get(
                    "http://192.168.1.136:8080/kstage/webapp_kb/templates/invoice/sales-order-kar/invoiceinq_dispatch_new.html");
            Thread.sleep(2000);
            refreshPage();
            driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(8000));
        } catch (Exception e) {

        }
    }

    public boolean pageTitle() {
        return isDisplayed(dispatchPageTitle);
    }

    enum INVOICE_STATUS {
        ALL, READY_TO_DISPATCH, DISPATCHED, DELIVERED, CANCELLED;
    }

    public String setStatus(String invoiceStatus) {
        switch (invoiceStatus) {
            case "ALL":
                status = "ALL";
                break;
            case "READY TO DISPATCH":
                status = "READY TO DISPATCH";
                break;
            case "DISPATCHED":
                status = "DISPATCHED";
                break;
            case "DELIVERED":
                status = "DELIVERED";
                break;
            case "CANCELLED":
                status = "CANCELLED";
            default:
                System.out.println("data not found");

        }
        return status;
    }

//    public void searchForInvoiceStatus(String status) {
//        try {
//            waitUntilElementIsDisplayed(fromDate);
//            datePicker(fromDate, "01-10-2024");
//            waitUntilElementIsDisplayed(toDate);
//            datePicker(toDate, getTodayDate());
//            selectFromDropDown(rout, routText);
//            selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
//            selectFromDropDown(invoiceStatus, status);
//            clickOnElement(searchButton);
//            if (isDisplayed(invoiceNumberList)) {
//                waitForAllElementIsDisplayed(invoiceNumberList);
//                driver.findElements(invoiceNumberList).stream().forEach(s->System.out.println(s.getText()));
//                scenarioContext.setInvoiceNo(getTextOnElement(invoiceNumberList));
//            }
//        } catch (Exception e) {
//            System.out.println("List is empty");
//        }
//        System.out.println("the dispatch number is " + scenarioContext.getInvoiceNo());
//        // clickOnElement(dispatchButton);
//    }

    public String getSearchDate(long days) {
        LocalDate currentDate = LocalDate.now();

        // Subtract 30 days from the current date
        LocalDate dateMinus30Days = currentDate.minusDays(days);

        // Define the desired date format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        // Format the date
        String formattedDate = dateMinus30Days.format(formatter);

        // Print the formatted date
        System.out.println("Date 30 days ago: " + formattedDate);
        return formattedDate;
    }

    public void searchForInvoiceStatus(String status) {
        switch (status.toUpperCase()) {
            case "ALL":
                // Set 'from' and 'to' dates
                waitUntilElementIsDisplayed(fromDate);
                datePicker(fromDate, getSearchDate(30));

                waitUntilElementIsDisplayed(toDate);
                datePicker(toDate, getTodayDate());

                // Select route and company branch
                selectFromDropDown(rout, routText);
                selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");

                // Select invoice status
                selectFromDropDown(invoiceStatus, "ALL");
                break;

            case "READY TO DISPATCH":
                // Set 'from' and 'to' dates
                waitUntilElementIsDisplayed(fromDate);
                datePicker(fromDate, "01-10-2024");

                waitUntilElementIsDisplayed(toDate);
                datePicker(toDate, getTodayDate());

                // Select route and company branch
                selectFromDropDown(rout, routText);
                selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");

                // Select invoice status
                selectFromDropDown(invoiceStatus, "READY TO DISPATCH");
                break;

            case "DISPATCHED":
                // Set 'from' and 'to' dates
                waitUntilElementIsDisplayed(fromDate);
                datePicker(fromDate, getSearchDate(180));

                waitUntilElementIsDisplayed(toDate);
                datePicker(toDate, getTodayDate());

                // Select route and company branch
                selectFromDropDown(rout, routText);
                selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");

                // Select invoice status
                selectFromDropDown(invoiceStatus, "DISPATCHED");
                break;

            case "DELIVERED":
                // Set 'from' and 'to' dates
                waitUntilElementIsDisplayed(fromDate);
                datePicker(fromDate, getSearchDate(180));

                waitUntilElementIsDisplayed(toDate);
                datePicker(toDate, getTodayDate());

                // Select route and company branch
                selectFromDropDown(rout, routText);
                selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");

                // Select invoice status
                selectFromDropDown(invoiceStatus, "DELIVERED");
                break;

            case "CANCELLED":
                // Set 'from' and 'to' dates
                waitUntilElementIsDisplayed(fromDate);
                datePicker(fromDate, getSearchDate(180));

                waitUntilElementIsDisplayed(toDate);
                datePicker(toDate, getTodayDate());

                // Select route and company branch
                selectFromDropDown(rout, routText);
                selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");

                // Select invoice status
                selectFromDropDown(invoiceStatus, "CANCELLED");
                break;

            default:
                System.out.println("Invalid status: " + status);
                break;
        }

// Click the search button
        clickOnElement(searchButton);

// Check if invoice numbers are displayed and process them
        if (isDisplayed(invoiceNumberList)) {
            waitForAllElementIsDisplayed(invoiceNumberList);
            List<String> number = driver.findElements(invoiceNumberList).stream().map(s -> s.getText().trim())
                    .collect(Collectors.toList());
            scenarioContext.setInvoiceNo(number.get(0));
        }

        System.out.println("The dispatch number is " + scenarioContext.getInvoiceNo());

    }

    public void dispatchInvoiceStatus() {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-10-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, getTodayDate());
        selectFromDropDown(rout, routText);
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
        enterTextOnElement(searchTextbox, "OPEN");
        clickOnElement(searchButton);
    }

    public void clickDispatchbutton() {
        waitUntilElementIsDisplayed(dispatchButton);
        clickOnElement(dispatchButton);
    }

    public void searchForOpenInvoiceStatus(String statusValue) {
        clickOnElement(searchButton);
        waitUntilElementIsDisplayed(dispatchButton);
        enterTextOnElement(searchTextbox, statusValue);
        new Actions(driver).click(driver.findElement(searchTextbox)).sendKeys(Keys.BACK_SPACE).perform();
        clickOnElement(firstItemDispatchButton);
        for (int i = 0; i < 2; i++) {
            if (isDisplayed(dispatchDetailsPopUpTitle)) {
                clickOnElement(okButton);
            } else {
                clickOnElement(firstItemDispatchButton);
            }
        }

    }

    public void TextSearchForInvoiceStatus(String status) throws InterruptedException {

        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-09-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, getTodayDate());
        selectFromDropDown(rout, routText);
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
        waitUntilElementIsDisplayed(searchTextbox);
        driver.findElement(searchTextbox).clear();
        enterTextOnElement(searchTextbox, status);
        clickOnElement(searchButton);
        Thread.sleep(1000);
        WebElement list = driver.findElements(invoiceNumberList).get(0);
        wait.until(ExpectedConditions.visibilityOf(list));
        scenarioContext.setInvoiceNo(list.getText());
        System.out.println("the dispatch number is " + scenarioContext.getInvoiceNo());
        clickOnElement(dispatchButton);
    }

    public boolean verifyMaterialDispatchedStatus(String status) throws InterruptedException {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofMillis(7000));
        Thread.sleep(7000);
        enterTextOnElement(invoiceNUmber, scenarioContext.getInvoiceNo());
        clickOnElement(searchButton);
        waitUntilElementIsDisplayed(invoiceStatuslistData);
        if (getTextOnElement(invoiceStatuslistData).equals(status)) {
            return true;

        }
        return false;

    }

    public boolean verifyTextBoxForSpecialChars(String driverNameData,String vehicleNumberData,String courierNoData,String transportInvoiceNoData,String transportInvoiceAmtData,String numberBoxData,String weightData,String locationData)
    {
        waitFor();
        enterTextOnElement(driverMobileNumber, driverNameData);
        enterTextOnElement(vehicleNumber, vehicleNumberData);
        enterTextOnElement(courierNumber,courierNoData);
        enterTextOnElement(transportInvoiceNumber,transportInvoiceNoData);
        enterTextOnElement(transportInvoiceAmt,transportInvoiceAmtData);
        enterTextOnElement(noBoxs,numberBoxData);
        enterTextOnElement(weightTextbox,weightData);
        enterTextOnElement(locationtTextBox,locationData);

        if(getTextOnElement(driverMobileNumber).equals(driverNameData) && getTextOnElement(vehicleNumber).equals(vehicleNumberData) && getTextOnElement(courierNumber).equals(courierNoData) && getTextOnElement(transportInvoiceNumber).equals(transportInvoiceNoData) && getTextOnElement(transportInvoiceAmt).equals(transportInvoiceAmtData) && getTextOnElement(noBoxs).equals(numberBoxData) && getTextOnElement(weightTextbox).equals(weightData) && getTextOnElement(locationtTextBox).equals(locationData))
        {
            return false;
        }else
        {
            return true;
        }
    }


    public boolean verifyMandatoryField()
    {
//        waitUntilElementIsDisplayed(dispatchButton);
//        clickOnElement(dispatchButton);
        waitFor();
        clickOnElement(okButton);
        waitForAllElementIsDisplayed(mandatoryErrorMessage);
        List<WebElement> errorMsg = driver.findElements(mandatoryErrorMessage);
        if(errorMsg.size()==3)
        {
            return true;
        }else {
            return false;
        }
    }

    public void searchForOPENInvoiceStatus(String status) {

        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-09-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, getTodayDate());
        selectFromDropDown(rout, routText);
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
        selectFromDropDown(invoiceStatus, setStatus(status));
        clickOnElement(searchButton);
        scenarioContext.setInvoiceNo(getTextOnElement(invoiceNumberList));
        System.out.println("the dispatch number is " + scenarioContext.getInvoiceNo());
        // clickOnElement(dispatchButton);
    }

    public void searchInvoice(ScenarioContext scenarioContext)
    {
        refreshPage();
        enterTextOnElement(invoiceTextbox,scenarioContext.getNinetyMinInvoiceNo());
        clickOnElement(searchButton);
    }

    public boolean viewDispatchMaterials() {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, new RestResource().dbDateFormatter(LocalDate.now().minusDays(10).toString()));
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, new RestResource().dbDateFormatter(LocalDate.now().toString()));
        clickOnElement(searchButton);
        clickOnElement(viewDispatchOrder);
        if (isDisplayed(dispatchInvoiceNumber)) {
            Invoicenumber = getTextOnElement(dispatchInvoiceNumber);
            invoiceName = getTextOnElement(cName);
            waitForAllElementIsDisplayed(dispatchHsnNUmber);
            hsnNumber = driver.findElements(dispatchHsnNUmber).stream().map(WebElement::getText)
                    .collect(Collectors.toSet());
            grandTotal = getTextOnElement(dispatchGrandTotal);
            return true;
        }
        return false;

    }

    public void clickPrintDropDown(String type) {
        clickOnElement(printButton);
        clickOnElement(printButton);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(printType, type)));
        clickOnElement(By.xpath(dynamicLocators(printType, type)));
        Set<String> allWindows = driver.getWindowHandles();
        String mainWindow = driver.getWindowHandle();
        for (String windowHandle : allWindows) {
            if (!mainWindow.equals(windowHandle)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

    }

    public boolean verifyPrintPickListInvoiceDetails() {

        String name = getTextOnElement(pickListCustomerName);

        String invoiceNo = getTextOnElement(pickListInvoiceNo);

        System.out.println(name + "  " + invoiceName + "  " + Invoicenumber + "  " + invoiceNo.split(":")[1].trim());

        if (name.trim().contains(invoiceName.trim())
                && Invoicenumber.trim().equals(invoiceNo.split(":")[1].replaceAll(" ", ""))) {
            return true;
        }
        return false;

    }

    public boolean clickDispatchButton() {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-03-2025");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, todaysDate());
        clickOnElement(searchButton);
        waitForAllElementIsDisplayed(dispatchInvoiceStatus);
        // invoiceStatusValue = getTextOnElement(dispatchInvoiceStatus);
        clickOnElement(dispatchButton);
        if (isDisplayed(dispatchDetailsPopUpTitle)) {
            clickOnElement(okButton);
            return true;
        }
        return false;
    }

    public boolean clickDispatch() throws InterruptedException {
        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-09-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, "02-10-2024");
        clickOnElement(searchButton);
        invoiceStatusValue = getTextOnElement(dispatchInvoiceStatus);
        clickOnElement(openTypeDispatchButton);
        Thread.sleep(3000);
        Actions action = new Actions(driver);
        action.doubleClick(driver.findElement(openTypeDispatchButton)).perform();
        Thread.sleep(500);
        clickOnElement(openTypeDispatchButton);
//        action.doubleClick(driver.findElement(openTypeDispatchButton)).perform();
        if (isDisplayed(dispatchDetailsPopUpTitle)) {

            return true;
        }
        return false;
    }

    public void clickStatusDropDown() {
        waitFor();
        waitUntilElementIsDisplayed(statusDropDown);
//        Actions action=new Actions(driver);
//        action.doubleClick(driver.findElement(statusDropDown));
        clickAction(statusDropDown, updateStatus);
        clickOnElement(updateStatus);
    }

    public void clickUpdateRemark() {
        clickAction(statusDropDown, updateremarkButton);
        clickOnElement(updateremarkButton);
    }

    public void clickUpdateEWaybillNumber() {
        clickAction(statusDropDown, eWayBill);
        clickOnElement(eWayBill);
    }

    public void enterEWayBillNumber() {
        if (isDisplayed(eWaybillHeader)) {
            enterTextOnElement(eWayBillTextbox, new Faker().number().randomNumber(4, true) + "Test");
            clickOnElement(eWayBillOkButton);
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
        }
    }

    public void updateRemark() {
        enterTextOnElement(remarktextarea, "demo test1");
        clickOnElement(updateremarkOkButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public boolean verifyOpenStatusColor(String number) throws InterruptedException {
        boolean result = false;
        waitUntilElementIsDisplayed(invoiceTextbox);
        driver.findElement(invoiceTextbox).clear();
        enterTextOnElement(invoiceTextbox, number);
        clickOnElement(searchButton);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(amount, number)));
        double amt = Double.parseDouble(getTextOnElement(By.xpath(dynamicLocators(amount, number))));

        Thread.sleep(700);
        if ((isDisplayed(redColor) && amt > 50000)) {
            result = true;
        } else if ((isDisplayed(greenColor) && amt < 50000)) {
            result = true;
        } else {
            result = false;
        }
        return result;
    }

    public boolean verifyIRNCheckFailureColor(String number) {
        waitUntilElementIsDisplayed(invoiceTextbox);
        driver.findElement(invoiceTextbox).clear();
        enterTextOnElement(invoiceTextbox, number);
        clickOnElement(searchButton);
        if (isDisplayed(pinkColor)) {
            return true;
        }
        return false;
    }

    public boolean enterUpdateStatusDetails(String name) {
        Select select = new Select(driver.findElement(statusDrop));
        String option = select.getFirstSelectedOption().getText();
        if (!option.equals("Received Info")) {
            select.selectByVisibleText("Received Info");
        }

        enterTextOnElement(receivedBy, name);
        if(!getTextOnElement(receivedBy).equals(name))
        {
            return false;
        }else {
            return true;
        }

    }

    public void enterUpdateStatus(String name) {
        Select select = new Select(driver.findElement(statusDrop));
        String option = select.getFirstSelectedOption().getText();
        if (!option.equals("Received Info")) {
            select.selectByVisibleText("Received Info");
        }

        enterTextOnElement(receivedBy, name);
        datePicker(receivedDate, LocalDate.now() + " " + new RestResource().currentLocalTime());
        enterTextOnElement(remark, "demo test");
        clickOnElement(updateOkButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public void entersPackingInfo(String name) {
        Select select = new Select(driver.findElement(statusDrop));
        String option = select.getFirstSelectedOption().getText();
        if (!option.equals("Packing Info")) {
            select.selectByVisibleText("Packing Info");
        }

        // selectFromDropDown(statusDrop,"Packing Info");
        selectFromDropDown(packedByDropDown, name);
        selectFromDropDown(checkedBy, name);
        // enterTextOnElement(updateStatusRemark, "demo test");
        clickOnElement(updateOkButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public void entersNinetyMinPackingInfo(String name) {
        Select select = new Select(driver.findElement(statusDrop));
        String option = select.getFirstSelectedOption().getText();
        if (!option.equals("Packing Info")) {
            select.selectByVisibleText("Packing Info");
        }

        // selectFromDropDown(statusDrop,"Packing Info");
        selectFromDropDown(packedByDropDown, name);
        selectFromDropDown(checkedBy, name);
        enterTextOnElement(updateStatusRemark, "demo test");
        clickOnElement(updateOkButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    public boolean verifyPrintInvoiceDetails() {
        waitUntilElementIsDisplayed(salesInvoiceTitle);
        String title = getTextOnElement(salesInvoiceTitle);
        String totalAmt = Double.parseDouble(getTextOnElement(salesInvoiceGrandTotal).replaceAll("[^0-9.]", "").trim())
                + "";
        waitForAllElementIsDisplayed(salesInvoiceHshNumber);
        List<WebElement> hsnList = driver.findElements(salesInvoiceHshNumber);
        String name = getTextOnElement(salesPrintInvoiceCustomerName);

        Set<String> list1 = hsnList.stream().map(WebElement::getText).collect(Collectors.toSet());
        double total1 = Double.parseDouble(totalAmt);
        double total2 = Double.parseDouble(grandTotal);

        System.out.println(title + "  " + name + " " + totalAmt + "  " + list1 + "  " + name);
        System.out.println("Tax Invoice" + invoiceName + "  " + hsnNumber + "  " + grandTotal);
        // && list1.contains(hsnNumber)
        if (title.equals("Tax Invoice") && name.contains(invoiceName) && total1 == total2) {
            return true;
        }
        return false;

    }

    public boolean verifyPrintPerformaInvoiceDetails() {

        String totalAmt = Double.parseDouble(getTextOnElement(performaGrandTotal).replaceAll("[^0-9.]", "").trim())
                + "";
        waitForAllElementIsDisplayed(performaGrandTotal);

        String name = getTextOnElement(By.xpath(dynamicLocators(performaCustomerName, invoiceName.split(" ")[0])));

        waitForAllElementIsDisplayed(performaHsnNumber);
        List<WebElement> hsnList1 = driver.findElements(performaHsnNumber);

        Set<String> list1 = hsnList1.stream().map(WebElement::getText).collect(Collectors.toSet());

        double total1 = Double.parseDouble(totalAmt);
        double total2 = Double.parseDouble(grandTotal);

        System.out.println("  " + name + " " + totalAmt + "  " + list1 + "  " + name);
        System.out.println(invoiceName + "  " + hsnNumber + "  " + grandTotal);
        if (name.equalsIgnoreCase(invoiceName) && list1.equals(hsnNumber) && total1 == total2) {
            return true;
        }
        return false;

    }

    public boolean verifyMandatoryErrorMsg() {
        boolean result = false;
        waitForAllElementIsDisplayed(dispatchDetailsMandatoryErrorFields);
        List<WebElement> errorList = driver.findElements(dispatchDetailsMandatoryErrorFields);
        List<String> list1 = errorList.stream().map(WebElement::getText).collect(Collectors.toList());
        for (String data : list1) {
            if (data.equals("This field is required.")) {
                result = true;
            } else {
                result = false;
                break;
            }
        }
        return result;
    }

    public boolean enterMandatoryFields(String name, String number) throws InterruptedException {

        Thread.sleep(3000);
        if (isDisplayed(dispatchDetailsPopUpTitle)) {
            clickOnElement(driverName);
            enterTextOnElement(driverName, name);

            waitUntilElementIsDisplayed(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            clickOnElement(By.xpath(dynamicLocators("//div[text()='%s']", name)));
            Thread.sleep(10000);
            datePicker(dispatchDate, new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            Thread.sleep(1000);
            enterTextOnElement(driverMobileNumber, number);
            Thread.sleep(1000);
            clickOnElement(rescheduleButton);
            wait.until(ExpectedConditions.alertIsPresent());
            Thread.sleep(1000);
            driver.switchTo().alert().accept();

            return true;

        }
        return false;
    }

    public void enterMandatoryFieldsForReschedule(String name, String number) throws InterruptedException {
        clickOnElement(dispatchedTypeDispatchButton);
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
//            wait.until(ExpectedConditions.alertIsPresent());
//            driver.switchTo().alert().accept();
            Thread.sleep(5000);
            // return true;

        }
        // return false;
    }

    public boolean verifyRescheduleData(String value) throws InterruptedException {
        Thread.sleep(5000);
        waitUntilElementIsDisplayed(dispatchInvoiceStatus);
        if (getTextOnElement(dispatchInvoiceStatus).equals(value)) {
            return true;
        }
        return false;
    }

    public void searchForInvoiceNUmber(String number) {

        waitUntilElementIsDisplayed(fromDate);
        datePicker(fromDate, "01-09-2024");
        waitUntilElementIsDisplayed(toDate);
        datePicker(toDate, "02-10-2024");
        selectFromDropDown(rout, routText);
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
        selectFromDropDown(invoiceStatus, "ALL");
        enterTextOnElement(invoiceNUmber, number);
        clickOnElement(searchButton);
    }

    public boolean verifyInvoiceStatusAllSearch() {
        boolean result = false;

        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        List<String> data = starusList.stream().map(s -> s.getText().trim()).collect(Collectors.toList());
        System.out.println(data);
        List<String> status = new ArrayList<>();
        String openValue = "";
        String readytoDispatchValue = "";
        String dispatchValue = "";
        String deliveredValue = "";
        String cancelledValue = "";

        int open = 0, readyToDispatch = 0, dispatch = 0, delivered = 0, cancelled = 0;
        Set<String> displayedValue = new HashSet<>();
        displayedValue.addAll(Arrays.asList("OPEN", "READY TO DISPATCH", "DISPATCHED", "DELIVERED", "CANCELLED"));

        open = (int) data.stream().filter(" OPEN"::contains).count();
        readyToDispatch = (int) data.stream().filter(" READY TO DISPATCH"::contains).count();
        dispatch = (int) data.stream().filter(" DISPATCHED"::contains).count();
        delivered = (int) data.stream().filter(" DELIVERED"::contains).count();
        cancelled = (int) data.stream().filter(" CANCELLED"::contains).count();
//        for (String element : data) {
//
//            if (status.contains(element.trim())) {
//
//                if (element.trim().equals("OPEN")) {
//                    open=
//                    displayedValue.add(element.trim());
//                } else if (element.trim().equals("READY TO DISPATCH")) {
//                    readyToDispatch++;
//                    displayedValue.add(element.trim());
//                } else if (element.trim().equals("DISPATCHED")) {
//                    //dispatchValue = getTextOnElement(dispatchInvoiceStatus);
//                    dispatch++;
//                    displayedValue.add(element.trim());
//                } else if (element.trim().equals("DELIVERED")) {
//                    delivered++;
//                    displayedValue.add(element.trim());
//                } else if (element.trim().equals("CANCELLED")) {
//                    cancelled++;
//                    displayedValue.add(element.trim());
//                }
//            } else {
//
//                break;
//
//            }
//        }

        if (displayedValue.contains("OPEN")) {
            openValue = getTextOnElement(openInvoiceStatusValue);
        } else {
            openValue = "0";
        }

        if (displayedValue.contains("READY TO DISPATCH")) {
            readytoDispatchValue = getTextOnElement(readyToDispatchInvoiceStatusValue);
        } else {
            readytoDispatchValue = "0";
        }
        if (displayedValue.contains("DISPATCHED")) {
            dispatchValue = getTextOnElement(dispatchInvoiceStatucValue);
        } else {
            dispatchValue = "0";
        }
        if (displayedValue.contains("DELIVERED")) {
            deliveredValue = getTextOnElement(deliveredInvoiceStatus);
        } else {
            deliveredValue = "0";
        }
        if (displayedValue.contains("CANCELLED")) {
            cancelledValue = getTextOnElement(cancelInvoiceStatucValue);
        } else {
            cancelledValue = "0";
        }

        System.out.println("Open " + Integer.parseInt(openValue) + " readytoDispatchValue "
                + Integer.parseInt(readytoDispatchValue) + " dispatchValue " + Integer.parseInt(dispatchValue)
                + " deliveredValue " + Integer.parseInt(deliveredValue) + " cancelledValue "
                + Integer.parseInt(cancelledValue));
        System.out.println("Open " + open + " readytoDispatchValue " + readyToDispatch + " dispatchValue " + dispatch
                + " delivered " + delivered + " cancelled " + cancelled);

        if (open == Integer.parseInt(openValue) && readyToDispatch == Integer.parseInt(readytoDispatchValue)
                && dispatch == Integer.parseInt(dispatchValue) && delivered == Integer.parseInt(deliveredValue)
                && cancelled == Integer.parseInt(cancelledValue)) {
            result = true;
        } else {
            result = false;
        }
        return result;
    }

    public boolean verifyInvoiceStatusAReadyToDispatchSearch() {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        waitUntilElementIsDisplayed(readyToDispatchInvoiceStatusValue);
        List<WebElement> starusList = driver.findElements(invoiceStatusList);
        String value = getTextOnElement(readyToDispatchInvoiceStatusValue);
        List<String> status = new ArrayList<>();
        status.addAll(Arrays.asList("READY TO DISPATCH"));
        int i = 0;
        for (WebElement element : starusList) {
            if (status.contains(element.getText())) {
                i++;

            } else {

                break;

            }
        }
        if (i == Integer.parseInt(value)) {
            result = true;
        } else {
            result = false;
        }
        System.out.println("The value is " + value + "  " + i);
        return result;
    }

    public boolean verifyInvoiceStatus(String statusValue, String fromDateValue) {
        boolean result = false;
        datePicker(fromDate, fromDateValue);
        clickOnElement(searchButton);
        result = isDisplayed(invoiceStatusList);
        String value = "";
        if (statusValue.equals("DISPATCHED")) {
            waitUntilElementIsDisplayed(dispatchInvoiceStatucValue);
            value = getTextOnElement(dispatchInvoiceStatucValue);
        }
        if (statusValue.equals("DELIVERED")) {
            waitUntilElementIsDisplayed(deliveredInvoiceStatus);
            value = getTextOnElement(deliveredInvoiceStatus);
        }
        if (statusValue.equals("OPEN")) {
            waitUntilElementIsDisplayed(openInvoiceStatusValue);
            value = getTextOnElement(openInvoiceStatusValue);
            System.out.println("The value is " + value);
        }
        if (statusValue.equals("CANCELLED")) {
            waitUntilElementIsDisplayed(cancelInvoiceStatucValue);
            value = getTextOnElement(cancelInvoiceStatucValue);
        }
        int i = 0;
        if (result) {
            waitForAllElementIsDisplayed(invoiceStatusList);
            List<WebElement> starusList = driver.findElements(invoiceStatusList);
            List<String> status = new ArrayList<>();
            status.addAll(Arrays.asList(statusValue));
            if (starusList.size() > 0) {
                for (WebElement element : starusList) {
                    if (status.contains(element.getText())) {
                        i++;

                    } else {

                        break;

                    }
                }
            } else {
                // result = true;
            }
        } else {

        }
        System.out.println("The value " + value + " " + i);
        if (i == Integer.parseInt(value)) {
            result = true;
        } else {
            result = false;
        }
        return result;
    }

    public boolean verifyInvoiceNumber(String number) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(invoiceNumberList);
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

    public boolean verifyCustomerName(String name) {
        boolean result = false;
        waitForAllElementIsDisplayed(invoiceStatusList);
        List<WebElement> starusList = driver.findElements(customerName);
        List<String> list = starusList.stream().map(s -> s.getText().trim()).collect(Collectors.toList());
        List<String> status = new ArrayList<>();
        // status.addAll(Arrays.asList(number));

        for (String element : list) {
            try {
                if (element.indexOf("(") > 0) {
                    System.out.println("&&&&&" + element.substring(0, element.indexOf("(")));
                    element = element.substring(0, element.indexOf("("));
                }
            } catch (Exception e) {

            }
            if (name.trim().contains(element.trim()) || element == "") {
                result = true;
            } else {

                break;

            }
        }
        return result;
    }

}
