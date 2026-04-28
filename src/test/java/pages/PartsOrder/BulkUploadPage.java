package pages.PartsOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import scenarios.stepDefinitions.PartsOrder.BulkOrderStepDef;
import utilities.ConfigLoader;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static utilities.ExcelReader.getRowData;

public class BulkUploadPage extends BasePage {

    private final By dataUploadTitle = By.xpath("//h4[text()='DATA UPLOAD']");
    private final By uploadButton = By.id("uploadFile");
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By partsOrderDropdown = By.xpath("//h4//b[text()='Parts Order']");
    private final By BulkDataUpload = By.xpath("//th[text()='Bulk Data upload ']");
    private final By customerNameTextbox = By.id("comBranchDL");
    private final By searchButton = By.id("search");
    private final By chooseFileButton = By.id("uploadFileSelect");
    private final By customerList = By.xpath("//ul[@unselectable='on']//li/div");
    public String partCode = "//td[contains(text(),'%s')]";
    private final By saveButton = By.id("addEstimateOrder");
    private final By searchOrderId = By.id("myInput");
    public String orderNumber = "//td//img[@id='imageUrl']/../following-sibling::td[contains(text(),'%s')]";
    public boolean isTitle;

    public BulkUploadPage(WebDriver driver) {
        super(driver);
    }

    public void HamburgerIcons() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(partsOrderDropdown));
                    if (isDisplayed(partsOrderDropdown)) {
                        break;
                    }
                } catch (Exception e) {
                    clickOnElement(icon);
                }
            }
        }

    }

    public void clickBulkUploadButton() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(partsOrderDropdown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(BulkDataUpload));
                    if (isDisplayed(BulkDataUpload)) {
                        break;
                    } else {
                        clickOnElement(BulkDataUpload);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickBulkUpload() {
        try {
            Thread.sleep(3000);
            clickOnElement(BulkDataUpload);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void TitlePage(String title) {
        isTitle = verifyTitle(dataUploadTitle, title);
    }

    public void enterNameTextbox(String name) throws InterruptedException {

        try {
            enterTextOnElement(customerNameTextbox, name);

            wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
            driver.findElement(customerNameTextbox).sendKeys(Keys.BACK_SPACE);

            List<WebElement> customers;

            do {
                driver.findElement(customerNameTextbox).sendKeys(Keys.BACK_SPACE);
                customers = driver.findElements(customerList);
            } while (customers.isEmpty());

            boolean customerFound = false;
            for (WebElement customer : customers) {
                String customerText = customer.getText();
                waitFor();
                System.out.println(customerText);
                if (customerText.contains(name)) {
                    customer.click();
                    customerFound = true;
                    break;
                }
            }

            if (!customerFound) {
                System.out.println("Customer not found in the suggestions.");
            }

        } catch (Exception e) {
            System.out.println("An error occurred while selecting the customer: " + e.getMessage());
        }
        waitUntilElementIsDisplayed(chooseFileButton);
        driver.findElement(chooseFileButton)
                .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("EXCEL_DATA"));
    }

    public void clickUploadButton() {
        clickOnElement(uploadButton);
    }

    public boolean verifyData() {
        boolean result = false;
        try {

            List<List<String>> data = getRowData(new ConfigLoader().getProperty("SHEET_NAME"));
            Thread.sleep(3000);
            for (List<String> datum : data) {
                System.out.println("*************"
                        + driver.findElement(By.xpath(dynamicLocators(partCode, datum.get(0).trim()))).getText());
                if (driver.findElement(By.xpath(dynamicLocators(partCode, datum.get(0)))).getText().equals(datum.get(0))
                        && driver.findElement(By.xpath(dynamicLocators(partCode, datum.get(1)))).getText()
                                .equals(datum.get(1))) {
                    result = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;

    }

    public void clickSaveButton() {
        clickOnElement(saveButton);

    }

    public void clickSearchButton() {

        clickOnElement(searchButton);
        waitFor();
        enterTextOnElement(searchOrderId, BulkOrderStepDef.orderNumber);
    }

    public List<String> getOrderNumber(String orderNo) {
        waitFor();
        List<String> dataList = new ArrayList<>();
        System.out.println(dynamicLocators(orderNumber, orderNo));
        List<WebElement> border = driver.findElements(By.xpath(dynamicLocators(orderNumber, orderNo)));
        for (WebElement data11 : border) {
            dataList.add(data11.getText());
        }
        System.out.println(dataList);
        return dataList;
    }

}
