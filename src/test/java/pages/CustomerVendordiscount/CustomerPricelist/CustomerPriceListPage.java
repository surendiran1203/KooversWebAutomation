package pages.CustomerVendordiscount.CustomerPricelist;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import scenarios.stepDefinitions.CustomerVendordiscount.CustomerPricelist.CustomerPriceStepDef;

import java.time.Duration;
import java.util.List;

public class CustomerPriceListPage extends BasePage {

    public CustomerPriceListPage(WebDriver driver) {
        super(driver);
    }

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By VendorDropdown = By.xpath("//h4//b[text()='Vendor  Discount']");
    private final By CPriceList = By.xpath("//th[text()='Customer Discount [stage]']");
    private final By AddButton = By.xpath("//input[@onclick='discountAdd()']");
    private final By PriceListName = By.id("txtInvoiceNum");
    private final By PriceListName1 = By.name("txtInvoiceNum");
    private final By addButton = By.xpath("//input[@onclick='discountAdd()']");
    private final By MainCategory = By.id("maincategoryContainer");
    private final By SubCategory = By.id("subcategContai");
    private final By Brands = By.id("brandmodal");
    private final By AddDButton = By.id("addDiscount");
    private final By Discount = By.xpath("//input[@id='discountid_0']");
    private final By OkButton = By.xpath("//input[@onclick='discountOk()']");
    private final By CompanyBranch = By.id("fromwhDL");
    private final By CustomerName = By.xpath("//input[@id='customerDL']");
    private final By customerList = By.xpath("//ul[@unselectable='on']//li/div");
    private final By SaveBtn = By.id("saveId");
    private final By refreshCustomer = By.xpath("(//input[@id='refreshButton'])[1]");
    private final By ClickrefreshIcon = By.xpath("//input[@id='headerrefreshimg']");
    private final By CompanyBranchL = By.id("companyBranchDL");
    private final By ClickSearch = By.xpath("//input[@id='search']");
    private final By PriceListNum = By.id("pricenumber");
    public static String text = null;
    public static String text1 = null;
    private final By SearchText = By.xpath("//input[@id='myInput']");
    private final String UpdateS = "(//*[text()='%s']/following-sibling::td[4])[1]";
    public static String Status = null;
    private final By Add = By.xpath("//input[@value='Add']");
    private final By saveBtn = By.id("saveId");
    private final By DeleteIcon = By.xpath("(//i[@id='delete-po'])[1]");
    private final By Inputdiscount = By.xpath("(//table[@id='myTable']/tbody/tr/td/following::td[4])[1]/input");
    private final String CopyFeatureBtn = "(//*[text()='%s']/following-sibling::td[5])[1]";
    private final By Ptype = By.id("pricelistType");
    private final By refresh = By.id("headerrefreshimg");
    private final By clickele = By.xpath("(//*[contains(text(),'Price List')])[1]");

    public void ClikList() {
        clickOnElement(clickele);
    }

    public void ClickPriceList(String val) {
        selectFromDropDown(Ptype, val);
    }

    public void ClickCopyFeature() {
        String text = dynamicLocators(CopyFeatureBtn, CustomerPriceStepDef.cname);
        clickOnElement(By.xpath(text));
    }

    public void EnterDiscount1(String val) {
        enterTextOnElement(Inputdiscount, val);
    }

    public void ClickDeleteIcon() {
        clickOnElement(DeleteIcon);
    }

    public void ClickSaveBtn() {
        waitFor();
        clickOnElement(saveBtn);
    }

    public void ClickAccept() {

        driver.switchTo().alert().accept();
        waitFor();
    }

    public void ClickAdd() {
        clickOnElement(Add);
    }

    public void ClickUpdateInActive() throws InterruptedException {
        waitFor();
        String text5 = dynamicLocators(UpdateS, CustomerPriceStepDef.cname);
        doubleClick(By.xpath(text5));
        String inActive = "(//*[text()='%s']/following-sibling::td[4]//div[@class='dropdown-menu show']//a[text()='INACTIVE'])[1]";
        waitFor();
        String text1 = dynamicLocators(inActive, CustomerPriceStepDef.cname);
        clickOnElement(By.xpath(text1));
        waitFor();
    }

    public void ClickUpdateActive() throws InterruptedException {
        waitFor();
        String text2 = dynamicLocators(UpdateS, CustomerPriceStepDef.cname);
        doubleClick(By.xpath(text2));
        String SActive = "(//*[text()='%s']/following-sibling::td[4]//div[@class='dropdown-menu show']//a[text()='ACTIVE'])[1]";
        String text3 = dynamicLocators(SActive, CustomerPriceStepDef.cname);
        clickOnElement(By.xpath(text3));
    }

    public void ClickUpdateHold() throws InterruptedException {
        waitFor();
        String text4 = dynamicLocators(UpdateS, CustomerPriceStepDef.cname);
        doubleClick(By.xpath(text4));
        String SHold = "(//*[text()='%s']/following-sibling::td[4]//div[@class='dropdown-menu show']//a[text()='HOLD'])[1]";
        String text6 = dynamicLocators(SHold, CustomerPriceStepDef.cname);
        clickOnElement(By.xpath(text6));
    }

    public void ClickUpdateCancelled() throws InterruptedException {
        waitFor();
        String text7 = dynamicLocators(UpdateS, CustomerPriceStepDef.cname);
        doubleClick(By.xpath(text7));
        String SCancelled = "(//*[text()='%s']/following-sibling::td[4]//div[@class='dropdown-menu show']//a[text()='CANCELLED'])[1]";
        String text8 = dynamicLocators(SCancelled, CustomerPriceStepDef.cname);
        clickOnElement(By.xpath(text8));
    }

    public void ClickEditIcon() {
        waitFor();
        String Editicon = "(//td[text()='%s']/following-sibling::td[6]/i)";
        clickOnElement(By.xpath(dynamicLocators(Editicon, CustomerPriceStepDef.cname)));
    }

    public void ClickEditIcon1() {
        waitFor();
        String Editicon1 = "//td[text()='%s']//following-sibling::td//i[@id=\"updatepricelist\"]";
        clickOnElement(By.xpath(dynamicLocators(Editicon1, CustomerPriceStepDef.cname)));
    }

    public void GetPriceListName() {
        String PListName = "(//td[text()='%s']/preceding-sibling::td)[2]";
        String PName = getTextOnElement(By.xpath(dynamicLocators(PListName, CustomerPriceStepDef.cname)));
        System.out.println(PName);
    }

    public void pNum() {
        enterTextOnElement(PriceListNum, text);
    }

    public void EnterSearch() throws InterruptedException {
        waitFor();
        enterTextOnElement(SearchText, text);
        Thread.sleep(6000);
    }

    public String GetPLNum() {
        String PNum = "(//td[contains(text(),'%s')]/preceding-sibling::td)[1]";
        text = getTextOnElement(By.xpath(dynamicLocators(PNum, CustomerPriceStepDef.cname)));
        System.out.println("the price list number" + text);
        return text;
    }

    public String GetText() {
        String ty = "//td[text()='%s']";
        text1 = getTextOnElement(By.xpath(dynamicLocators(ty, CustomerPriceStepDef.cname)));
        System.out.println("the vendor price list name is " + text1);
        waitFor();
        return text1;

    }

    public boolean GetStatus() {
        String status = "(//td[text()='%s']/following-sibling::td)[2]";
        Status = getTextOnElement(By.xpath(dynamicLocators(status, CustomerPriceStepDef.cname)));
        System.out.println(Status);
        return true;
    }

    public void SelectCompanyP(String val) {
        selectFromDropDown(CompanyBranchL, val);
    }

    public void SelectCompanyBranch(String val) {
        selectFromDropDown(CompanyBranchL, val);
        clickOnElement(ClickSearch);
    }

    public void ClickSearchBtn() {
        waitFor();
        clickOnElement(ClickSearch);
    }

    public void RefreshIcon() {
        clickOnElement(ClickrefreshIcon);
    }

    public void enterDetails() {
        waitFor();
        clickOnElement(refreshCustomer);
        waitFor();

    }

    public void Hamburger_icon() {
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

    public void clickCustomerPriceListButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(VendorDropdown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(CPriceList));
                    if (isDisplayed(CPriceList)) {
                        break;
                    } else {
                        clickOnElement(CPriceList);
                    }
                } catch (Exception e1) {

                }
            }
        }

    }

    public void clickPriceList() {
        try {
            Thread.sleep(2000);
            clickOnElement(CPriceList);
        } catch (Exception e) {

        }
    }

    public void ClickAddBtn() {
        waitFor();
        clickOnElement(AddButton);
        waitFor();
    }

    public void EnterPriceList() {
        enterTextOnElement(PriceListName, getRandomName());
        clickOnElement(addButton);
    }

    public void clickEditbtn() {
        clickOnElement(addButton);
    }

    public void EnterCategory() {
//        selectFromDropDown(MainCategory, val1);
//        selectFromDropDown(SubCategory, val2);
//        selectFromDropDown(Brands, val3);

        selectFromDropDownByIndex(MainCategory, 2);
        selectFromDropDownByIndex(Brands, 2);
        clickOnElement(AddDButton);

    }

    public void EnterPriceListN() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            Thread.sleep(2000);
            wait1.until(ExpectedConditions.visibilityOfElementLocated(PriceListName1));
            enterTextOnElement(PriceListName1, getRandomName());
        } catch (Exception e) {

        }

    }

    public void EnterDiscount(String val1) {
        enterTextOnElement(Discount, val1);
        clickOnElement(OkButton);
    }

    public void SelectCompany(String val) {
        waitFor();
        selectFromDropDown(CompanyBranch, val);
        waitFor();
    }

    public void cleardata() {
        driver.findElement(CustomerName).clear();
    }

    public void datac() {
        driver.switchTo().alert().accept();
    }

    public void enterNameTextbox(String name) {
        try {
            enterTextOnElement(CustomerName, name);
            Thread.sleep(5000);

            int backspaceCount = 0;
            while (true) {

                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();

                wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
                List<WebElement> customers = driver.findElements(customerList);
                if (customers.size() > 0) {
                    break;
                }
            }

            List<WebElement> customers = driver.findElements(customerList);
            int listofcustomers = customers.size();
            System.out.println(listofcustomers);
            for (WebElement customer : customers) {
                System.out.println(customer.getText());
                if (customer.getText().contains(name)) {
                    customer.click();
                    break;
                }
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void enterTextName(String name) throws InterruptedException {
        enterTextOnElement(CustomerName, name);
        Thread.sleep(1000);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();
    }

    public void enterNameTextbox1(String name) {
        try {
            enterTextOnElement(CustomerName, name);
            Thread.sleep(5000);

            int backspaceCount = 0;
            while (true) {

                Actions actions = new Actions(driver);
                actions.sendKeys(Keys.BACK_SPACE).sendKeys(Keys.BACK_SPACE).perform();

                wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
                List<WebElement> customers = driver.findElements(customerList);
                if (customers.size() > 0) {
                    break;
                }
            }

            List<WebElement> customers = driver.findElements(customerList);
            int listofcustomers = customers.size();
            System.out.println(listofcustomers);
            for (WebElement customer : customers) {
                System.out.println(customer.getText());
                if (customer.getText().contains(name)) {
                    customer.click();
                    break;
                }
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public void ClickSave() {
        clickOnElement(SaveBtn);
    }

}
