package pages.PartsOrder;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import java.time.Duration;
import java.util.List;

public class CreateOrderPage extends BasePage {

    public CreateOrderPage(WebDriver driver) {
        super(driver);
    }

    private final By partsOrderDropdown = By.xpath("//h4//b[text()='Parts Order']");
    private final By CreateOrder = By.xpath("//th[text()='Create Order']");
    private final By addItem_btn = By.xpath("//*[@onclick='addOrderItemPopUp()']");
    private final By OrderTitle = By.xpath("//h4[text()='Order']");
    private final By errorMessage = By.id("customerDL-error");// xpath changed
    private final By cusName = By.id("customerDL");
    private final By customerList = By.xpath("//ul[@unselectable=\"on\"]//li/div");
    private final By DropdownList = By.id("kEmpName");
    private final By EnquiryNo = By.id("orderEnqNumber");
    private final By ClickIcon = By.xpath("//span[@onclick='searchpaymentdetails()']");
    private final By ClickSIcon = By.xpath("//span[@id='searchpaymentdetails']/i");
    private final By CommonItems = By.id("commonItemradio");
    private final By AddBtn = By.xpath("(//input[@value='Add'])[1]");
    private final By Quantity = By
            .xpath("(//div[@id='editPopListContainer']/table/tbody/tr/following-sibling::tr/td[6]/input)[1]");
    private final By SaveBtn = By.xpath("//input[@value='Save']");
    private final By addBtn3 = By.xpath("//table[@id='myTable']/tbody/tr[3]/td[1]/input");
    private final By addbrand = By.id("materialbrand_0");
    private final By addBtn4 = By.xpath("(//input[@value='Add'])[1]");
    private final By SearchIconE = By.xpath("(//span[@class='searchmobilebutton'])[1]");
    private final By SearchIcons = By.xpath("(//span[@class='searchmobilebutton'])[3]");
    private final By partNumber = By.id("popproductCodeDl");
    private final By selectMake = By.id("make_0");
    private final By OrderErrorMessage = By.id("orderEnqNumber-error");
    private final By PaymentType1 = By.xpath("//table[@id='myTable']/tbody/child::tr[1]/td[1]");
    private final By Limit1 = By.xpath("//table[@id='myTable']/tbody/child::tr[1]/td[2]");
    private final By NoOfDays1 = By.xpath("//table[@id='myTable']/tbody/child::tr[1]/td[3]");
    private final By OutstandingAmount1 = By.xpath("//table[@id='myTable']/tbody/child::tr[1]/td[4]");
    private final By PaymentButton = By.id("paymentDetails");
    private final By CloseIcon = By.xpath("(//div[@id='allmodalDelete']/i)[2]");
    private final By PlusButton = By.id("button1");
    private final By SelectVehicle = By.id("vehiclesearch");
    private final By SelectBrand = By.xpath("//div[@onclick=\"onMakeChange('AUDI')\"]");
    private final By SelectModel = By.xpath("//div[@onclick=\"onModelChange('A3')\"]");
    private final By SelectFuelType = By.xpath("//div[@onclick=\"onfuelChange('PETROL')\"]");
    private final By SelectYear = By.xpath("//div[@onclick=\"vehcileYearChange('2008')\"]");
    private final By SelectVariant = By.xpath("//div[@onclick=\"onVariantChange('(8P7) 1.6L TFSI','4547')\"]");
    private final By PartName = By.id("popproductDL");
    private final By SearchBtn = By.xpath("(//input[@id='btnAddMaterialItem'])[1]");
    private final By saveBtn = By.xpath("(//input[@id='btnAddMaterialItem'])[2]");
    private final By VehicleNumber = By.id("txtVehicleNumber");
    private final By PartNumber = By.id("partcodeable");
    private final By addBtn2 = By.xpath("//table[@id='myTable']/tbody/tr[4]/td[1]/input");
    private final By saveorderBtn = By.id("newInvoice");
    private final By Overridesavebtn = By.id("overrideSaveBtnTr");
    private final By saveBtn1 = By.xpath("(//input[@value='Save'])[2]");
    private final By Dynamicele = By.xpath("(//div[normalize-space()='Front Brake Pads'])[1]");
    private final By saveb = By.xpath("(//input[@value='Save'])");
    public boolean isTitle;

    private final By ccat = By.id("customercatg");
    private final By vnum = By.id("txtVehicleNum");
    private final By ocom = By.id("orderComments");
    private final By pcode = By.xpath("(//input[@type='text'])[6]");
    private final By qtys = By.id("itemQty");
    private final By elementqty=By.xpath("(//div[@id='editPopListContainer']/table/tbody/tr/following-sibling::tr/td[6]/input)[1]");


    public void selectbrand() {
        selectFromDropDownByIndex(addbrand, 5);
    }

    public void clickCategories() {
        clickOnElement(Dynamicele);
    }

    public void clickIcon() {
        clickOnElement(ClickSIcon);
    }

    public void clickCreateOrderButton() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(2000));
        try {
            clickOnElement(partsOrderDropdown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(CreateOrder));
                    if (isDisplayed(CreateOrder)) {
                        break;
                    } else {
                        clickOnElement(CreateOrder);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickCreateOrder() {
        try {
            clickOnElement(CreateOrder);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clickAddBtn() {
        waitUntilElementIsDisplayed(addBtn3);
        clickOnElement(addBtn3);
    }

    public void ClickBtn() {
        clickOnElement(addBtn4);
    }

    public void addItem() {
        clickOnElement(addItem_btn);
    }

    public void SelectDropdown(String value) {
        selectFromDropDown(DropdownList, value);
    }

    public void ClickSearchIcons() {
        int randomnumber = generateRandomNumber();
        enterTextOnElement(EnquiryNo, String.valueOf(randomnumber));
        clickOnElement(ClickIcon);
    }

    public void TitlePageOrder(String title) {
        isTitle = verifyTitle(OrderTitle, title);
    }

    public String ErrorMessage() {
        return getTextOnElement(errorMessage);
    }

    public String OrderErrorMessage() {
        return getTextOnElement(OrderErrorMessage);
    }

    public void enterNameTextbox(String name) {
        try {

            Thread.sleep(1000);
            enterTextOnElement(cusName, name);
            Thread.sleep(1000);
            driver.findElement(cusName).sendKeys(Keys.BACK_SPACE);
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

    public void ClickCommonItems() {
        clickOnElement(CommonItems);
    }

    public void ClickAddBtn() {
        clickOnElement(AddBtn);
    }

    public void EnterQuantity(String value1) {
        enterTextOnElement(Quantity, value1);
    }

    public void ClickSave() {
        waitFor();
        WebElement scroll = driver.findElement(By.xpath("//input[@value='Save']"));
        scrollToElement(scroll);
        clickOnElement(SaveBtn);

    }

    public void EnterPartNumber(String value) {
        enterTextOnElement(partNumber, value);

    }

    public void ClickSearchIconPartNumber() {
        clickOnElement(SearchIcons);
    }

    public void SelectDropdownMake(String val) {
        selectFromDropDown(selectMake, val);
    }

    public boolean getPaymentDetails1() {
        if (isDisplayed(PaymentType1) && isDisplayed(Limit1) && isDisplayed(NoOfDays1)
                && isDisplayed(OutstandingAmount1)) {
            getTextOnElement(PaymentType1);
            getTextOnElement(Limit1);
            getTextOnElement(NoOfDays1);
            getTextOnElement(OutstandingAmount1);
            System.out.println("the payment type is:- " + getTextOnElement(PaymentType1));
            System.out.println("the limit amount of customer is:-" + getTextOnElement(Limit1));
            System.out.println("the total number of days of customer:-" + getTextOnElement(NoOfDays1));
            System.out.println("the outstanding amount of customer:-" + getTextOnElement(OutstandingAmount1));
            clickOnElement(CloseIcon);
        } else {
            clickOnElement(CloseIcon);
        }

        return true;
    }

    public void clickPaymentButton() {
        clickOnElement(PaymentButton);
    }

    public void ClickPlusButton() {
        clickOnElement(PlusButton);
    }

    public void ClickVehicleButton() {
        clickOnElement(SelectVehicle);
    }

    public void selectVehicleDetails() {
        waitFor();
        clickOnElement(SelectBrand);
        clickOnElement(SelectModel);
        waitFor();
        clickOnElement(SelectFuelType);
        clickOnElement(SelectYear);
        waitFor();
        clickOnElement(SelectVariant);
    }

    public void clickCategory() {
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//div[normalize-space()='Front Brake Pads'])[1]"));
        ag.doubleClick(category).build().perform();
    }

    public void ClickSaveBtn() {
        if (isDisplayed(saveBtn)) {
            System.out.println("the first save button is click");
            scrollToElement(saveBtn);
            waitFor();
            clickOnElement(saveBtn);
            waitFor();

        } else if (isDisplayed(saveBtn1)) {
            System.out.println("the second save button is click");
            scrollToElement(saveBtn1);
            clickOnElement(saveBtn1);
        } else if (isDisplayed(saveb)) {
            System.out.println("the third save button is click");
            scrollToElement(saveb);
            clickOnElement(saveb);
        } else {
            System.out.println("the forth save button is click");
            WebElement ele = driver.findElement(By.xpath("(//input[@value='Save'])[3]"));
            scrollToElement(ele);
            clickOnElement(By.xpath("(//input[@value='Save'])[3]"));
        }

    }

    public void ClickSaveBtn1() {
        waitFor();
        WebElement ele = driver.findElement(By.xpath("//input[@value='Save']"));
        scrollToElement(ele);
        clickOnElement(By.xpath("//input[@value='Save']"));

    }

    public void EnterVehicleNumber(String value) {

        enterTextOnElement(VehicleNumber, value);
    }

    public void ClickSearchIcon(String val) {
        enterTextOnElement(EnquiryNo, val);
        clickOnElement(SearchIconE);
    }

    public void ClickPartNumber() {
        waitFor();
        clickOnElement(PartNumber);
    }

    public void clickAddBtn1() {

        clickOnElement(addBtn2);
    }

    public void EnterPartName(String value) {
        waitFor();
        enterTextOnElement(PartName, value);
        waitFor();
        clickOnElement(SearchBtn);
        waitFor();
    }

    public void ClickButtonDisplayed() {
        waitFor();
        WebElement savebtn = driver.findElement(By.id("newInvoice"));
        WebElement Overridesave = driver.findElement(By.id("overrideSaveBtnTr"));
        waitFor();
        if (savebtn.isDisplayed()) {
            waitFor();
            clickOnElement(saveorderBtn);
        } else if (Overridesave.isDisplayed()) {
            waitFor();
            clickOnElement(Overridesavebtn);
        }
    }

    public void EnterInvaliddatacat(String ccategory, String vnumber, String enumber, String ocomments) {
        enterTextOnElement(ccat, ccategory);
        enterTextOnElement(vnum, vnumber);
        enterTextOnElement(EnquiryNo, enumber);
        enterTextOnElement(ocom, ocomments);

    }

    public String getEnteredinvaliddatacreate() {
        return getEnteredTextFromInputField(ccat);
    }

    public String getEnteredinvaliddatavnum() {
        return getEnteredTextFromInputField(vnum);
    }

    public String getEnteredinvaliddataenu() {
        return getEnteredTextFromInputField(EnquiryNo);
    }

    public String getEnteredinvaliddataocom() {
        return getEnteredTextFromInputField(ocom);
    }

    public void enterinvalidqty(String qty) {
        enterTextOnElementWithoutClear(Quantity, qty);
    }

    public void enterinvalidpartnumber(String pnumb) {
        enterTextOnElement(partNumber, pnumb);
    }

    public String getEnteredinvalidpnum() {
        return getEnteredTextFromInputField(partNumber);
    }

    public void enterinvalidquapcode(String pacode, String qty) {
        clearAndEnterInvalidInput(pcode,pacode);
        clearAndEnterInvalidInput(qtys, qty);
    }

    public String getEnteredinvalidquant() {
        return getEnteredTextFromInputField(qtys);
    }

    public String getEnteredinvalidpcode() {

        return getEnteredTextFromInputField(pcode);
    }

    public void enterinvalidvehnumpname(String vnumb, String pname) {
        enterTextOnElement(VehicleNumber, vnumb);
        enterTextOnElement(PartName, pname);
    }

    public String getEnteredinvalidvn() {
        return getEnteredTextFromInputField(VehicleNumber);
    }

    public String getEnteredinvalidpname() {
        return getEnteredTextFromInputField(PartName);
    }


    public void enterQty(String qtys) {
        clearAndEnterInvalidInput(elementqty, qtys);
    }
    public String getEnteredinvalidqty() {
        return getEnteredTextFromInputField(Quantity);
    }

}
