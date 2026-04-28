package pages.Invoice;

import context.ScenarioContext;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

import java.util.List;

public class ConsolidatedInvoice extends BasePage {
    private final By consolidatedInvoice = By.xpath("//th[text()='Consolidated Invoice List ']");
    private By newInvoiceButton = By.xpath("//input[@value=\"New Invoice\"]");
    private By createInvoice = By.xpath("//input[@id=\"createInvoice\"]");
    // private String editIcon =
    // "(//td[contains(text(),'%s')]/following-sibling::td//i[@class='fa fa-pencil
    // fontpenc'])[1]";
    private final By crmDropDown = By.xpath("//select[@id=\"kempName\"]");
    private String editIcon = "//tr[@testid='%s']//td[contains(@id,'editInvoiceBtn_')]";
    private final By addChargesDropDown = By.xpath("//a[contains(text(),'Add Charges')]");
    private final By addAdditionalDiscounts = By.xpath("//a[text()='Add Additional Discount']");
    private final By addDiscountValue = By.xpath("//input[@id=\"txtCashDiscount\"]");
    private final By additionalDiscountButton = By.xpath("//input[@name=\"txtAddDisc\"]");
    private final By discountData = By.xpath("//input[contains(@id,\"additionalDisc_\")]");
    private final By searchTextBox = By.xpath("//input[@id=\"myInput\"]");
    private final By printDropDown = By.xpath("//tr[@id=\"paymentModetd1\"]//a[contains(text(),'Print')]");
    private final By creditNote_TOD = By.xpath("//a[text()='Creditnote(TOD)']");
    private final By discountTextbox = By.xpath("//input[@id=\"enteredTOD\"]");
    private final By discountPopUpOkButton = By.xpath("//input[@id=\"paymentSave1\" and @value=\"OK\"]");
    private final By creditNoteCmt = By.xpath("//textarea[@id=\"creditComment\"]");
    private final By saveCreditNoteButton = By.xpath("//input[@id=\"createBtn\"]");
    private final By creditNoteTodList = By.xpath("//div[@id=\"creditNotTodListContainer\"]//a");
    private final By todCreditNoteButton = By.xpath("//a[contains(text(),'TOD Credit Note ')]");
    private final By paymentType = By.xpath("//select[@id=\"paymentType\"]");
    private final By assignTo = By.xpath("//select[@id=\"kEmpName\"]");
    private final By shippingAddress = By.xpath("//select[@id=\"addAddressListContainer\"]");
    private final By customerPo = By.xpath("//input[@id=\"custPorefNumber\"]");
    private final By invoiceNumberTextBox = By.xpath("//input[@id=\"txtInvoiceNum\"]");
    private final By vehicleNumberTextBox = By.xpath("//input[@name=\"txtVehicleNumber\"]");
    private final By invoiceQty = By.xpath("//input[@testid=\"Invoiceqty\"]");
    private final By discount = By.xpath("//input[@testid=\"Disc\"]");
    private final By partCode = By.xpath("//input[@testid=\"Productcode\"]");
    private final By partCodeSearchButton = By.xpath("//i[@testid=\"Productcode_SearchButton\"]");
    private final By partCodeQty = By.xpath("(//input[@testid=\"qty\"])[1]");
    private final By okButton = By.xpath("//input[@onclick=\"updateSelectedQty()\"]");
    private final By productName = By.name("//input[@id=\"customerDL\"]");

    public ConsolidatedInvoice(WebDriver driver) {
        super(driver);
    }

    public boolean verifyConsolidatedInvoice() throws InterruptedException {
        Thread.sleep(1000);
        waitUntilElementIsDisplayed(consolidatedInvoice);
        return isDisplayed(consolidatedInvoice);
    }

    public void clickConsolidatedInvoice() throws InterruptedException {

        clickOnElement(consolidatedInvoice);

    }

    public boolean verifiedFields(String customerPoValue, String invoiceNoValue, String vehicleNoValue)
    {
        enterTextOnElement(customerPo,"Test"+customerPoValue);
        enterTextOnElement(invoiceNumberTextBox,"Test"+invoiceNoValue);
        enterTextOnElement(vehicleNumberTextBox,"Test"+vehicleNoValue);
        waitFor();
        if(getTextOnElement(customerPo).equals("Test"+customerPoValue) && getTextOnElement(invoiceNumberTextBox).equals("Test"+invoiceNoValue) && getTextOnElement(vehicleNumberTextBox).equals("Test"+vehicleNoValue))
        {
            return true;
        }else {
            waitFor();
            return false;
        }
    }

    public boolean verifyLineItemsFields(String qtyData, String discountData, String partCodeData) {
        waitFor();
        enterTextOnElement(discount, "Test" + discountData);
        try {
            Integer.parseInt(getEnteredTextFromInputField(discount));
            if(Integer.parseInt(getEnteredTextFromInputField(discount))==100)
            {
                verifyAlertMessage("Entered discount is more than the prescribed discount.");
            }

        } catch (NumberFormatException e) {

        }

        clickOnElement(discount);


        waitUntilElementIsDisplayed(partCode);
        driver.findElement(partCode).clear();
        waitFor();
        clickOnElement(partCode);
        if(!verifyAlertMessage("Please enter the Matcode."))
        {
            enterTextOnElement(partCode, "Test" + partCodeData);
            clickOnElement(partCodeSearchButton);
        }
        waitFor();

        System.out.println("**** "+getTextOnElement(partCode)+" "+getTextOnElement(discount));

        if (getTextOnElement(partCode).equals("Test" + partCodeData) && getTextOnElement(discount).equals("Test" + discountData)) {
            return true;
        } else {
            waitFor();
            return false;
        }

    }

    public boolean verifyQtyFields(String qtyData) {
        waitFor();
        if(qtyData.contains("\\uD83D\\uDE00") )
        {
        moveToElementAndClick(invoiceQty);
        enterTextOnElement(partCodeQty, "Test" + qtyData);
        clickOnElement(okButton);
         verifyAlertMessage("Selected Qty is more than order qty");
        }else {
            waitFor();
            moveToElementAndClick(invoiceQty);
            enterTextOnElement(partCodeQty, "Test" + qtyData);
            clickOnElement(okButton);
            waitFor();
            System.out.println("****" + getValueFromTextBoxUsingJs(partCodeQty) + " " + getTextOnElement(partCode) + " " + getTextOnElement(discount));
        }
        if (getValueFromTextBoxUsingJs(partCodeQty).equals("Test" + qtyData) ) {
            return true;
        } else {
            waitFor();
            return false;
        }

    }

    public boolean clickNewInvoiceButton() {
        boolean result = false;
        if (isDisplayed(newInvoiceButton)) {
            result = true;
            clickOnElement(newInvoiceButton);
        }
        return result;
    }

    public void clickCreateInvoiceButton() {
        clickOnElement(createInvoice);
    }

    public void clickEditButton(String name, ScenarioContext context) {
        waitUntilElementIsDisplayed(searchTextBox);
        enterTextOnElement(searchTextBox, name);
        clickOnElement(By.xpath(dynamicLocators(editIcon, context.getInvoiceID())));
    }

    public boolean addAndVerifyDiscount() throws InterruptedException {
        boolean result = false;
        if (isDisplayed(addChargesDropDown)) {

            moveToElementAndClick(addChargesDropDown);
            clickOnElement(addChargesDropDown);
            clickOnElement(addAdditionalDiscounts);
            enterTextOnElement(addDiscountValue, "4");
            clickOnElement(additionalDiscountButton);

            waitForAllElementIsDisplayed(discountData);
            Thread.sleep(5000);
            List<WebElement> data = driver.findElements(discountData);
            for (WebElement element : data) {
                double txtValue = Double.parseDouble(element.getAttribute("value"));
                if (txtValue == Double.parseDouble("4")) {
                    result = true;

                }
            }

        }
        return result;
    }

    public void selectCRM() {
        waitUntilElementIsDisplayed(crmDropDown);
        Select select = new Select(driver.findElement(crmDropDown));
        select.selectByIndex(1);

    }

    public void ChoosePaymentType()
    {
        selectFromDropDownByIndex(paymentType,0);
    }



    public void ChooseAssignTo(String type)
    {
        if(type.equals("select")) {
        selectFromDropDownByIndex(assignTo,0);
        } else {
            selectFromDropDownByIndex(assignTo, 1);

        }
    }

    public void ChooseShippingAddress(String type)
    {
        if(type.equals("select")) {
            selectFromDropDownByIndex(shippingAddress, 0);
        } else {

            selectFromDropDownByIndex(shippingAddress, 1);
        }
    }

    public void changeTheRoleType_To_SalesAnalystAdmin() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.sessionStorage.setItem('RoleType', 'SALES ANALYST ADMIN');");
        String value = (String) js.executeScript("return window.sessionStorage.getItem('RoleType');");
        System.out.println("The session value for roletype is" + value);
        refreshPage();

    }

    public boolean verifyAndClickCreateTodButton() {
        boolean result = false;
        waitUntilElementIsDisplayed(printDropDown);
        clickOnElement(printDropDown);
        clickOnElement(printDropDown);
        waitUntilElementIsDisplayed(creditNote_TOD);
        if (isDisplayed(creditNote_TOD)) {
            result = true;
            clickOnElement(creditNote_TOD);
           // verifyAlertMessage("Since TOD has already done this invoice, you need to create new one.");

        }
        return result;
    }

    public void enterTodDiscount() {
        enterTextOnElement(discountTextbox, "5");
        clickOnElement(discountPopUpOkButton);
    }

    public boolean createNewCreditNoteTod() throws InterruptedException {
        enterTextOnElement(creditNoteCmt, "Testing demo");
        clickOnElement(saveCreditNoteButton);
        Thread.sleep(10000);
        boolean result = verifyAlertMessage("Credit Note Created Sucessfully");

        return result;
    }

    public boolean verifiCreditNoteNumberInCreditNoteTODDropDown() {
        clickOnElement(todCreditNoteButton);
        clickOnElement(todCreditNoteButton);
        waitForAllElementIsDisplayed(creditNoteTodList);
        int value = driver.findElements(creditNoteTodList).size();
        if (value == 2) {
            return true;
        } else {
            return false;
        }
    }

}
