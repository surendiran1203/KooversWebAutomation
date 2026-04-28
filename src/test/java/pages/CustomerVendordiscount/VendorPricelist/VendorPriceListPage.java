package pages.CustomerVendordiscount.VendorPricelist;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import scenarios.stepDefinitions.CustomerVendordiscount.VendorPricelist.VendorPriceListStepDef;

import java.time.Duration;
import java.util.List;

public class VendorPriceListPage extends BasePage {

    public VendorPriceListPage(WebDriver driver) {
        super(driver);
    }

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By VendorDropdown = By.xpath("//h4//b[text()='Vendor  Discount']");
    private final By VPriceList = By.xpath("//th[text()='Vendor Price List']");
    private final By AddButton = By.xpath("//input[@onclick='discountAdd()']");
    private final By PriceListName = By.xpath("//input[@id='txtInvoiceNum']");
    private final By addButton = By.xpath("//input[@onclick='discountAdd()']");
    private final By MainCategory = By.id("maincategoryContainer");
    private final By SubCategory = By.id("subcategContai");
    private final By Brands = By.id("brandmodal");
    private final By AddDButton = By.id("addDiscount");
    private final By Discount = By.xpath("//input[@id='discountid_10002']");
    private final By pd = By.xpath("//input[@id='purchaseDiscountid_10002']");
    private final By tod = By.xpath("//input[@id='turnOverdiscountid_10002']");
    private final By cd = By.xpath("//input[@id='cashDiscountid_10002']");
    private final By OkButton = By.xpath("//input[@onclick='discountOk()']");
    private final By VendorName = By.xpath("//input[@id='vendorDL']");
    private final By SaveBtn = By.id("saveId");
    private final By customerList = By.xpath("//ul[@unselectable='on']//li/div");
    private final By PriceListNum = By.xpath("(//table[@id='myTable']/tbody/tr[position()=last()]/td)[1]");
    private final By RefreshList = By.xpath("//input[@id='headerrefreshimg']");
    private final By refreshCustomer = By.xpath("(//input[@id='refreshButton'])[1]");
    private final By SearchBtn = By.xpath("//input[@id='search']");
    private final By VendorText = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[3]");
    private final By EnterNumber = By.id("pricenumber");
    private final By EnterSearch = By.xpath("//input[@id='myInput']");
    private final By UpdateStatus = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[6]/div/a");
    private final By SelectInactive = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[6]/div/div/a[2]");
    private final By Selectactive = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[6]/div/div/a[1]");
    private final By SelectHold = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[6]/div/div/a[3]");
    private final By SelectCancelled = By
            .xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[6]/div/div/a[4]");
    private final By CopyFeature = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[7]/input");
    private final By PDiscount = By.xpath("(//input[@class='isNumbDec'])[1]");
    private final By EditIcon = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[8]/i");
    private final By ClickAdd = By.xpath("(//input[@type='button'])[1]");
    private final By DeleteIcon = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()-1]/td/i");

    public void ClickDelete() {
        clickOnElement(DeleteIcon);
    }

    public void ClickAccept() {

        driver.switchTo().alert().accept();
        waitFor();
    }

    public void ClickAdd() {
        clickOnElement(ClickAdd);
    }

    public void ClickEdit() {
        clickOnElement(EditIcon);
    }

    public void CopyPriceList(String Val) {
        clickOnElement(CopyFeature);
        enterTextOnElement(PDiscount, Val);
    }

    public void SelectStatus() throws InterruptedException {
        waitFor();
        doubleClick(UpdateStatus);
        clickOnElement(SelectInactive);
    }

    public void SelectStatusActive() throws InterruptedException {
        waitFor();
        doubleClick(UpdateStatus);
        clickOnElement(Selectactive);
    }

    public void SelectStatusHold() throws InterruptedException {
        waitFor();
        doubleClick(UpdateStatus);
        clickOnElement(SelectHold);
    }

    public void SelectStatusCancelled() throws InterruptedException {
        waitFor();
        doubleClick(UpdateStatus);
        clickOnElement(SelectCancelled);
    }

    public void SearchText(String searchText) {
        enterTextOnElement(EnterSearch, searchText);
    }

    public void EnterDetails() {
        clickOnElement(refreshCustomer);
        waitFor();

    }

    public void Hamburger_icons() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(VendorDropdown));
                    if (isDisplayed(VendorDropdown)) {
                        break;
                    }
                } catch (Exception e) {
                    clickOnElement(icon);
                }
            }
        }

    }

    public void clickVendorPriceListButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(VendorDropdown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(VPriceList));
                    if (isDisplayed(VPriceList)) {
                        break;
                    } else {
                        clickOnElement(VPriceList);
                    }
                } catch (Exception e1) {

                }
            }
        }

    }

    public void clickVendorList() {
        try {
            Thread.sleep(2000);
            clickOnElement(VPriceList);
        } catch (Exception e) {

        }
    }

    public void EnterDetails1() {
        clickOnElement(icon);
        waitFor();
        clickOnElement(VendorDropdown);
        clickOnElement(VPriceList);

    }

    public void clickAddButton() {
        clickOnElement(AddButton);
    }

    public void EnterPriceListName() {
        enterTextOnElement(PriceListName, BasePage.getRandomName());
        clickOnElement(addButton);
    }

    public void EnterCategory() {
//        selectFromDropDown(MainCategory, val1);
//        selectFromDropDown(SubCategory, val2);
        selectFromDropDownByIndex(MainCategory, 3);
        selectFromDropDownByIndex(SubCategory, 1);

    }

    public void EnterDiscounts(String discount, String PD, String CD, String Tod) {
        enterTextOnElement(Discount, discount);
        enterTextOnElement(pd, PD);
        enterTextOnElement(tod, Tod);
        enterTextOnElement(cd, CD);
        clickOnElement(OkButton);
    }

    public void enterNameTextbox(String name) {
        try {

            Thread.sleep(1000);
            enterTextOnElement(VendorName, name);
            Thread.sleep(1000);
            driver.findElement(VendorName).sendKeys(Keys.BACK_SPACE);
            Thread.sleep(1000);

            wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
            List<WebElement> customers = driver.findElements(customerList);
            int listofcustomers = customers.size();
            System.out.println(listofcustomers);
            for (WebElement customer : customers) {
                System.out.println(customer.getText());
                if (customer.getText().contains(name)) {
                    Thread.sleep(1000);
                    customer.click();
                    break;

                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickSaveBtn() {
        clickOnElement(SaveBtn);
    }

    public void ClickRefreshList() {
        clickOnElement(RefreshList);
    }

    public void GetText() {
        System.out.println(getTextOnElement(PriceListNum));
    }

    public void ClickSearch() {
        clickOnElement(SearchBtn);
    }

    public String GetVendorText() {
        return getTextOnElement(VendorText);
    }

    public void getPriceListNumber() {
        waitFor();
        enterTextOnElement(EnterNumber, getTextOnElement(PriceListNum));
        clickOnElement(SearchBtn);
    }

}
