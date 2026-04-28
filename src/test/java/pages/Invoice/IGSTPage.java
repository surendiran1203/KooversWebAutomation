package pages.Invoice;

import context.ScenarioContext;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import utilities.ConfigLoader;

import java.util.ArrayList;
import java.util.List;

public class IGSTPage extends BasePage {
    private final By igst = By.xpath("//th[text()='IGST invoice List(Manager)']");
    private final By companyBranch = By.xpath("//select[@id=\"companyBranchDL\"]");
    private final By searchButton = By.xpath("//input[@value=\"Search\"]");
    private final By createInvoiceButton = By.xpath("(//input[@value=\"Create Invoice\"])[1]");
    private final By actionButton = By.xpath("(//a[@id=\"dropdownMenuLink\"])[1]");
    private final By saveLink = By.xpath("(//a[@id=\"saveButton\"])[1]");
    private final By invoiceNumber = By.xpath("(//td[@class=\"viewInvoiceheadertext\"])[1]");
    private final By igstMrp = By
            .xpath("(//table[@id=\"invoicemyTable\"]//tr[1]//td//input[@class=\"numbervalid\"])[1]");
    private final By changeStatusSaveButton = By.xpath("//a[@id=\"saveButton\"]");
    private final By editButton = By.xpath("(//table[@id=\"myTable\"]//td)[11]");
    private final By overrideAndSaveButton = By.xpath("//a[text()='Override And Save']");
    private final By profitMarginErrorMsg = By.xpath("//p[@id=\"msgtxt\"]");
    private final By searchtextBox = By.xpath("//input[@id=\"myInput\"]");
    // private final String createInvoice =
    // "//td[contains(text(),'%s')]/following-sibling::td[9]//input";
    private String createInvoice = "//tr[@testid='%s']//input[@value=\"Create Invoice\"]";

    public IGSTPage(WebDriver driver) {
        super(driver);
    }

    public boolean verifyIgst() {
        waitUntilElementIsDisplayed(igst);
        return driver.findElement(igst).isDisplayed();
    }

    public boolean clickIgst() {
        boolean result = verifyIgst();
        clickOnElement(igst);
        return result;

    }

    public String selectCompanyBranch() {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd (Delhi)");
        clickOnElement(searchButton);
        clickOnElement(createInvoiceButton);
        waitUntilElementIsDisplayed(actionButton);
        clickAgain(actionButton);
        clickOnElement(saveLink);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        waitUntilElementIsDisplayed(invoiceNumber);
        return getTextOnElement(invoiceNumber);

    }

    public boolean verifyProfitMarginErrorMsg(String msg) {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd (Delhi)");
        clickOnElement(searchButton);
        clickOnElement(createInvoiceButton);
        waitUntilElementIsDisplayed(actionButton);
        clickAgain(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(saveLink)) {
                    clickOnElement(saveLink);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        boolean result = false;
        waitUntilElementIsDisplayed(profitMarginErrorMsg);
        if (isDisplayed(profitMarginErrorMsg)) {
            if (getTextOnElement(profitMarginErrorMsg).contains(msg)) {
                result = true;
            }
        }
        return result;
    }

    public boolean verifyProfitMarginErrorMsgForConsolidatedInvoice(String msg) throws InterruptedException {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        selectFromDropDown(companyBranch, "KRSV Innovative Auto Solutions Pvt. Ltd");
        clickOnElement(searchButton);
        clickOnElement(createInvoiceButton);
        // Re entering the amount
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).clear();
        datePicker(By.xpath("//input[contains(@id,'itemMrp')]"), "1");
        Thread.sleep(4000);
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")));

        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        clickOnElement(By.xpath("//td[text()=' OIL FILTER (SOGEFI) ']"));

        Thread.sleep(6000);
        moveToElementAndClick(By.xpath("//input[contains(@id,'itemDisc-')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemDisc-')]")).clear();
        //
        waitUntilElementIsDisplayed(actionButton);
        doubleClick(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(saveLink)) {
                    clickOnElement(saveLink);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        doubleClick(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(overrideAndSaveButton)) {
                    clickOnElement(overrideAndSaveButton);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        boolean result = false;
        waitUntilElementIsDisplayed(profitMarginErrorMsg);
        if (isDisplayed(profitMarginErrorMsg)) {

            if (getTextOnElement(profitMarginErrorMsg).contains(msg)) {
                result = true;
            }
        }
        return result;
    }

    public boolean enterMarginLockOrderQtyForCreditLock(String msg) throws InterruptedException {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        selectFromDropDown(companyBranch, new ConfigLoader().getProperty("IGST.STATE"));
        clickOnElement(searchButton);
        clickOnElement(createInvoiceButton);
        // Re entering the amountm
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).clear();
        datePicker(By.xpath("//input[contains(@id,'itemMrp')]"), "1");
        Thread.sleep(4000);
        enterTextForDisabled(By.xpath("//input[contains(@id,'itemMrp')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")));

        driver.findElement(By.xpath("//input[contains(@id,'itemMrp')]")).click();
        clickOnElement(By.xpath("//td[text()=' GEAR OIL 75W90 1LTR ']"));

        Thread.sleep(6000);
        moveToElementAndClick(By.xpath("//input[contains(@id,'itemDisc-')]"));
        driver.findElement(By.xpath("//input[contains(@id,'itemDisc-')]")).clear();
        //
        waitUntilElementIsDisplayed(actionButton);
        doubleClick(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(700);
                if (isDisplayed(saveLink)) {
                    clickOnElement(saveLink);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

//        doubleClick(actionButton);
//        try{
//            for(int i=0;i<3;i++)
//            {
//                Thread.sleep(700);
//                if(isDisplayed(overrideAndSaveButton))
//                {
//                    clickOnElement(overrideAndSaveButton);
//                    break;
//                }else {
//                    clickOnElement(actionButton);
//                    Thread.sleep(700);
//                }
//            }
//        }catch (Exception e)
//        {
//
//        }

        boolean result = false;
        waitUntilElementIsDisplayed(profitMarginErrorMsg);
        if (isDisplayed(profitMarginErrorMsg)) {
            System.out.println("The msg is " + getTextOnElement(profitMarginErrorMsg));
            if (getTextOnElement(profitMarginErrorMsg).contains(msg)) {
                result = true;
            }
        }
        return result;
    }

    public String createCGST_IGST_InvoiceButton() {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        driver.navigate().refresh();
        // selectFromDropDown(companyBranch,"KRSV Innovative Auto Solutions Pvt. Ltd
        // (Delhi)");
        // clickOnElement(searchButton);
        clickOnElement(createInvoiceButton);
        waitUntilElementIsDisplayed(actionButton);
        clickAction(actionButton, saveLink);
        clickOnElement(saveLink);

        clickAction(actionButton, overrideAndSaveButton);

        clickOnElement(overrideAndSaveButton);
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        waitUntilElementIsDisplayed(invoiceNumber);

        return getTextOnElement(invoiceNumber);
    }

    public void createCGST_IGST_No_CreditInvoiceButton(String name, ScenarioContext context)
            throws InterruptedException {
        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        driver.navigate().refresh();
        // selectFromDropDown(companyBranch,"KRSV Innovative Auto Solutions Pvt. Ltd
        // (Delhi)");
        // clickOnElement(searchButton);
        enterTextOnElement(searchtextBox, name);
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(createInvoice, context.getInvoiceID())));
        clickOnElement(By.xpath(dynamicLocators(createInvoice, context.getInvoiceID())));
//        waitUntilElementIsDisplayed(actionButton);
//        clickOnElement(actionButton);
//        for (int i = 0; i < 3; i++) {
//            Thread.sleep(700);
//            if (isDisplayed(saveLink)) {
//                clickOnElement(saveLink);
//                break;
//            } else {
//                clickOnElement(actionButton);
//                Thread.sleep(700);
//            }
//        }

    }

    public String selectConsolidatedCompanyBranch() throws InterruptedException {

        List<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(0));
        driver.navigate().refresh();
        clickOnElement(createInvoiceButton);
        waitUntilElementIsDisplayed(actionButton);
        doubleClick(actionButton);

        try {
            for (int i = 0; i < 3; i++) {
                if (isDisplayed(saveLink)) {
                    clickOnElement(saveLink);
                    Thread.sleep(700);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }

        doubleClick(actionButton);
        try {
            for (int i = 0; i < 3; i++) {
                if (isDisplayed(overrideAndSaveButton)) {
                    clickOnElement(overrideAndSaveButton);
                    break;
                } else {
                    clickOnElement(actionButton);
                    Thread.sleep(700);
                }
            }
        } catch (Exception e) {

        }
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        waitUntilElementIsDisplayed(invoiceNumber);
        return getTextOnElement(invoiceNumber);

    }

    public boolean editIgstAmount() throws InterruptedException {
        boolean result = false;

        clickOnElement(editButton);
        moveToElementAndClick(igstMrp);
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.DELETE).perform();
        for (int j = 0; j < 1; j++) {
            Thread.sleep(2000);

            enterTextOnElement(igstMrp, String.valueOf(40));

            clickOnElement(actionButton);
            try {
                for (int i = 0; i < 3; i++) {
                    Thread.sleep(700);
                    if (isDisplayed(changeStatusSaveButton)) {
                        clickOnElement(changeStatusSaveButton);
                        result = true;
                        break;
                    } else {
                        clickOnElement(actionButton);
                        Thread.sleep(700);
                    }
                }
            } catch (Exception e) {

            }
            // clickOnElement(changeStatusSaveButton);
        }
        waitFor();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        return result;
    }

}
