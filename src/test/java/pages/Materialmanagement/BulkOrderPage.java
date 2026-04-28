package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import scenarios.stepDefinitions.Materialmanagement.BulkOrderStepdef;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.util.List;

import static utilities.ExcelReader.getRowData;

public class BulkOrderPage extends BasePage {

    private final By dataUploadTitle = By.xpath("//h4[text()='DATA UPLOAD']");
    private final By uploadButton = By.id("uploadFile");
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By partsorder_dropdown = By.xpath("(//div[@class='row'])[3]/div[2]/h4/b");
    private final By Bulkdata_upload = By.xpath("(//table[@class='tblaltclrmenuPanel'])[3]/tbody/tr[5]/th");
    private final By searchButton = By.id("search");
    private final By chooseFileButton = By.id("uploadFileSelect");

    private final By customerList = By.xpath("//ul[@unselectable=\"on\"]//li/div");

    public String partName = "//td[contains(text(),'%s')]/preceding-sibling::td[2]";

    public String partCode = "//td[contains(text(),'%s')]";

    private final By saveButton = By.id("addEstimateOrder");
    private final By searchorderid = By.id("myInput");
    public String orderNumber = "(//table[@id=\"myTable\"]/tbody/tr[count(following-sibling::tr) < 2])[1]/td[5]";

    public BulkOrderPage(WebDriver driver) {
        super(driver);
    }

    public void parts_orderTab() {
        clickOnElement(icon);

    }

    public void parts_order_option() {
        clickOnElement(partsorder_dropdown);
        clickOnElement(Bulkdata_upload);
    }

    public boolean verifyTitle(String title) {
        boolean result = false;
        if (driver.findElement(dataUploadTitle).getText().equals(title.trim())) {
            result = true;
        }
        return result;
    }

    public void chooseFileButton() {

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

            List<List<String>> data = getRowData(new CredsLoader().getProperty("SHEET_NAME"));
            Thread.sleep(1000);
            for (int i = 0; i < data.size(); i++) {
                if (driver.findElement(By.xpath(dynamicLocators(partCode, data.get(i).get(0)))).getText()
                        .equals(data.get(i).get(0))
                        && driver.findElement(By.xpath(dynamicLocators(partCode, data.get(i).get(1)))).getText()
                                .equals(data.get(i).get(1))) {
                    result = true;
                }
            }
        } catch (Exception e) {

        }

        return result;

    }

    public void clickSaveButton() {
        clickOnElement(saveButton);

    }

    public void clickSearchButton() {

        clickOnElement(searchButton);
        waitFor();
        enterTextOnElement(searchorderid, BulkOrderStepdef.orderNumber);
    }

    public String getOrderNumber() {
        waitUntilElementIsDisplayed(By.xpath(orderNumber));
        return driver.findElement(By.xpath(orderNumber)).getText();
    }

}