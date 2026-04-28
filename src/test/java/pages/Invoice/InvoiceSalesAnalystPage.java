package pages.Invoice;

import context.ScenarioContext;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import utilities.ConfigLoader;

public class InvoiceSalesAnalystPage extends BasePage {

    public InvoiceSalesAnalystPage(WebDriver driver) {
        super(driver);
    }

    private By invoiceAndCreditNote = By.xpath("//b[text()='Invoice and Credit Note ']");
    private By consolidatedInvoiceList = By.xpath("//th[text()='Consolidated Invoice List']");

    private By fromDateTextBox = By.xpath("//input[@id=\"searchDateFrom\"]");
    private By toDateTextBox = By.xpath("//input[@id=\"searchDateTo\"]");
    private By invoiceNumberTextbox = By.xpath("//input[@id=\"inqnum1\"]");
    private By searchButton = By.xpath("//input[@id=\"search\"]");
    private By customerSearchTextBox = By.xpath("//input[@id=\"customerDL\"]");
    private By newInvoiceButton = By.xpath("//input[@id=\"newInvoiceBtn\"]");
    private By invoiceNo = By.xpath("//td[text()='Invoice #: ']/following-sibling::td[2]");
    private String actionButton = "//td[text()='%s']/following-sibling::td//a[@id=\"dropdownMenuLink\"]";
    private String updateCRM = "//td[text()='%s']/following-sibling::td//a[text()=\"Update CRM \"]";

    private String creditNote_TOD = "//td[text()='%s']/following-sibling::td//a[text()=\"Creditnote (TOD)\"]";
    private By searchTextBox = By.xpath("//input[@id='myInput']");
    public static String invoiceNumber = "";
    private By crmDropDown = By.xpath("//select[@id='kEmpName']");
    private By updateButton = By.xpath("//input[@id=\"updatecrmname\"]");
    private By discountTextBox = By.xpath("//input[@id=\"enteredTOD\"]");
    private By creditNoteOkButton = By.xpath("//input[@id=\"paymentSave1\"]");
    private By commentsBox = By.xpath("//textarea[@id=\"creditComment\"]");
    private By saveButton = By.xpath("//input[@id=\"createBtn\"]");
    private By cgstValue = By.xpath("//td[@id=\"unitpriceId\"]/following-sibling::td[1]");
    private By sgstValue = By.xpath("//td[@id=\"unitpriceId\"]/following-sibling::td[3]");
    private By grandTotal = By.xpath("//input[@id=\"itemGrandTotalPrice\"]");

    public boolean verifyInvoiceAndCreditNote() {
        return isDisplayed(invoiceAndCreditNote);
    }

    public void clickInvoiceAndCreditNote() throws InterruptedException {
        Thread.sleep(1000);
        clickOnElement(invoiceAndCreditNote);
        Thread.sleep(500);
    }

    public boolean verifyInvoiceNumber(ScenarioContext context) {
        if (isDisplayed(invoiceNo)) {
            context.setInvoiceNo(getTextOnElement(invoiceNo));
            return true;
        } else {
            return false;
        }
    }

    public boolean clickConsolidatedInvoiceList() {
        boolean result = false;
        result = isDisplayed(consolidatedInvoiceList);
        clickOnElement(consolidatedInvoiceList);
        return result;
    }

    public boolean enterInvoiceNumber() {
        boolean result = false;
        enterTextOnElement(searchTextBox, invoiceNumber);
        return result;
    }

    public boolean clickUpdateCrm(ScenarioContext context) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        boolean result = isDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));

        for (int i = 0; i < 3; i++) {
            try {
                if (!isDisplayed(By.xpath(dynamicLocators(updateCRM, context.getInvoiceNo())))) {
                    clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
                    Thread.sleep(500);
                    break;

                }
            } catch (Exception e) {

            }

        }

        clickOnElement(By.xpath(dynamicLocators(updateCRM, context.getInvoiceNo())));
        selectFromDropDown(crmDropDown, "Ambady Udayappan(716)");
        System.out.println("********************");
        clickOnElement(updateButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        result = true;

        return result;
    }

    public boolean verifyUpdateCRMAndCreditNoteTOD(ScenarioContext context) {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        result = isDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));

        for (int i = 0; i < 3; i++) {
            try {
                if (isDisplayed(By.xpath(dynamicLocators(updateCRM, context.getInvoiceNo())))
                        && isDisplayed(By.xpath(dynamicLocators(creditNote_TOD, context.getInvoiceNo())))) {
                    result = true;
                    break;
                } else {
                    clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
                    Thread.sleep(500);
                }
            } catch (Exception e) {

            }

        }
        return result;
    }

    public boolean clickUpdateCreditNote(ScenarioContext context) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        boolean result = isDisplayed(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
        clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));

        for (int i = 0; i < 3; i++) {
            try {
                if (isDisplayed(By.xpath(dynamicLocators(creditNote_TOD, context.getInvoiceNo())))) {
                    clickOnElement(By.xpath(dynamicLocators(creditNote_TOD, context.getInvoiceNo())));
                    enterTextOnElement(discountTextBox, "21");
                    context.setSalesAnalystTodDiscValue("21");
                    clickOnElement(creditNoteOkButton);

                    break;
                } else {
                    clickOnElement(By.xpath(dynamicLocators(actionButton, context.getInvoiceNo())));
                    Thread.sleep(500);
                }
            } catch (Exception e) {

            }

        }
        return result;
    }

    public boolean saveUpdateCreditNoteTOD(ScenarioContext context) {
        boolean result = false;
        wait.until(ExpectedConditions.urlContains("createcreditnote_TOD.html"));
        if (driver.getCurrentUrl().contains("createcreditnote_TOD.html")) {
            double totalPriceValue = Double.parseDouble(context.getTotalPriceValue());

            double totalPriceData = totalPriceValue*(Double.parseDouble(context.getSalesAnalystTodDiscValue())/100);
            waitUntilElementIsDisplayed(cgstValue);
            double cgst = calculatePercentage(totalPriceData,Double.parseDouble(getTextOnElement(cgstValue)));
            double sgst = calculatePercentage(totalPriceData,Double.parseDouble(getTextOnElement(sgstValue)));

            double mrpValue = totalPriceData+cgst+sgst;
            waitUntilElementIsDisplayed(grandTotal);

            System.out.println("mrpValue "+mrpValue+"grandTotal "+getValueFromTextBox(driver.findElement(grandTotal))+" totalPriceData "+totalPriceData+" totalPriceValue "+totalPriceValue+" cgst"+cgst+" getTextOnElement(cgstValue)"+getTextOnElement(cgstValue));
            if((Math.round(mrpValue*100)/100)-Double.parseDouble(getValueFromTextBox(driver.findElement(grandTotal)))<0)
            {

                result = true;
            }


            enterTextOnElement(commentsBox, "demo text");
            clickOnElement(saveButton);
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();
            if (alert.getText().equalsIgnoreCase(new ConfigLoader().getProperty("SALES_OREDR.ALERT_MSG"))) {
                alert.accept();

            }
        }
        return result;
    }

}
