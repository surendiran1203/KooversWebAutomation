package pages.PartsOrder;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class OrderSearchPage extends BasePage {

    public OrderSearchPage(WebDriver driver) {
        super(driver);
    }

    private final By partsOrderDropdown = By.xpath("//h4//b[text()='Parts Order']");
    private final By assignTo = By.id("kEmpName");
    private final By ClickUpdateBtn = By.xpath("//a[@id='updateButton']");
    private final By SearchBar = By.id("myInput");
    public final String EditIcon = "(//*[contains(text(),'%s')]/following-sibling::td//i)[1]";
    private final By addBtn = By.xpath("//table[@id='myTable']/tbody/tr[3]/td[1]/input");
    private final By SearchPartNumber = By.id("popproductCodeDl");
    private final By OrderSearch = By.xpath("//th[text()='Order Search']");
    private final By searchIcon = By.xpath("(//span[@class='searchmobilebutton'])[2]");
    private final By InsuranceTab = By.id("nav-contactsTab-tab");
    private final By ISearchBtn = By.id("searchins");
    private final By IconEdit = By.xpath("((//table[@id='myTable'])[2]/tbody/tr/td[position()>last()-4])[1]");
    private final By SelectStatus = By.id("status");
    private final By SelectText = By.xpath("(//table[@id='myTable']/tbody/tr/child::td[5])[1]");
    private final By SelectCancelled = By.xpath("//div[@class='dropdown-menu show']/a[4]");
    private final By EnterRemarksCan = By.id("txtCancelComments");
    private final By ClickSaveButton = By.id("txtOrderReasonStatus");
    private final By EnqNumber = By.id("inqnum1");
    private final By EnquiryNumber = By.xpath("((//table[@id='myTable'][1])[1]/tbody/tr[1]/td[position()=2])[1]");
    private final By SelectStatus1 = By.id("statusins");
    private final By ISelectText = By.xpath("((//table[@id='myTable'])[2]/tbody/tr/child::td[5])[1]");
    private final By ICancelled = By.xpath("(//div[@class='dropdown show']/div/a[position()>last()-2])[1]");
    private final By AddItem = By.xpath("//a[@id='addButton']");
    private final By RefreshIcon = By.id("headerrefreshimg");
    private final By backBtn = By.id("cancelButton");
    private final By NewOrderButton = By
            .xpath("//form[@id='salesreportinqform']/table/tbody/tr/td[position()>last()-1]");
    private final By SearchButton = By.id("search");
    private final By addBtn2 = By.id("btnAdd_55698948");
    private final By ClickEditIcon = By.xpath("(//table[@id='myTable']/tbody/tr/child::td[i])[1]/i");
    private final By SearchIcon1 = By.id("searchpaymentdetails");
    private final By InputCheckBox = By.xpath("(//input[@type='checkbox'])[1]");
    private final By PrintItem = By.xpath("//a[@id='printButton']");
    private final By InputCheckBox2 = By.xpath("(//input[@type='checkbox'])[2]");
    private final By StockButon = By.xpath("//input[@onclick='viewVendorRemarks(id)']");
    private final By SearchEnquiryNum = By.id("inqnum2ins");
    private final By SearchIns = By.id("searchins");
    private final By EnquirySearch = By.xpath("(//table[@class='tblaltclrmenuPanel'])[3]/tbody/tr[4]/th");
    private final By EditIcons = By.xpath("((//table[@id='myTable'])[1]/tbody/tr[1]/td[position() > last() -4])[1]");
    private final By OverrideSave = By.id("overrideSaveBtnTr");
    private final By EnquirySearchs = By.id("inqnum1ins");
    private final By SearchIButton = By.xpath("//input[@id='searchins']");

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Invoice = By.xpath("//h4//b[text()='Invoice']");
    private final By CGSTInvoice = By.xpath("//th[text()='Consolidated Invoice List ']");
    private final By customerList = By.xpath("//ul[@unselectable='on']//li/div");
    private final By customernameDl = By.id("customerDL");
    private final By actions = By.xpath("//a[contains(text(),'Actions')]");
    public final String checkbox = "//input[@id='txt_%s']";
    private final By Paymenttype = By.id("paymentType");
    private final By enterQuantity = By.xpath("(//input[contains(@name,'itemInvoiceQty')])[1]");
    private final By quantityInPopUp = By.xpath("(//input[contains(@id,'txtOrderQty')])[1]");
    private final By saveOrderButton = By.xpath("//a[@id='saveButton']");
    private final By ButtonOk = By.xpath("(//input[@id='btnAddMaterialItem'])[2]");
    private final By Clicksearch = By.xpath("(//input[@id='search'])[1]");
    private final By ClickCreateBtn = By.id("createInvoice");
    private final By searchfromdate = By.id("searchDateFrom");
    private final By searchtodate = By.id("searchDateTo");
    private final By regioncontainer = By.id("regionContainer");
    private final By regionte = By.xpath("(//table[@id=\"myTable\"]//tbody//tr//td[6])[1]");


    private final By vnu=By.id("txtVehicleNum");
    private final By hcode=By.xpath("(//input[@class='itemQuantity'])[1]");
    private final By comments=By.id("comments");
    private final By prices=By.xpath("(//input[@class='itemQuantity'])[2]");
    private final By oqty=By.xpath("(//input[@class='itemQuantity'])[3]");
    private final By iqty=By.xpath("(//input[@class='itemQuantity'])[4]");
    private final By tremarks=By.xpath("//textarea[@class='descrp tableinputField']");
    private final By pcodess=By.xpath("//input[@class='slashClass']");


    public void selectDates(String fromdate, String todate) {
        datePicker(searchfromdate, fromdate);
        datePicker(searchtodate, todate);
        clickOnElement(Clicksearch);
    }

    public void selectRegion() {
        selectFromDropDownByIndex(regioncontainer, 1);
        clickOnElement(Clicksearch);
        getTextOnElement(regionte);
        System.out.println("the region showing is" + getTextOnElement(regionte));
        waitFor();
        selectFromDropDownByIndex(regioncontainer, 7);
        clickOnElement(Clicksearch);
        getTextOnElement(regionte);
        System.out.println("the region showing is" + getTextOnElement(regionte));
        waitFor();
        selectFromDropDownByIndex(regioncontainer, 11);
        clickOnElement(Clicksearch);
        getTextOnElement(regionte);
        System.out.println("the region showing is" + getTextOnElement(regionte));
        waitFor();

    }

    public void clickregion() {
        clickOnElement(regioncontainer);
        selectByVisibleText(regioncontainer, "Select");
        clickOnElement(Clicksearch);

    }

    public void ClickEnquiry(String Sonum) {
        enterTextOnElement(EnquirySearchs, Sonum);
        clickOnElement(SearchIButton);

    }

    public void ClickEditIcon() {
        waitFor();
        clickOnElement(EditIcons);
    }

    public void SearchInput(String soNum) {
        enterTextOnElement(SearchEnquiryNum, soNum);
        clickOnElement(SearchIns);
    }

    public void ClickSaveBtn() {
        clickOnElement(OverrideSave);
    }

    public void clickStockButton() {
        clickOnElement(StockButon);
    }

    public void handleNewWindowAndGetText() {
        String originalWindow = driver.getWindowHandle();

        Set<String> windowHandles = driver.getWindowHandles();

        for (String handle : windowHandles) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }

        waitFor();
        String text = driver.findElement(By.xpath("//b[@id='order']")).getText();
        System.out.println("the order id is :" + text);
        driver.close();

        driver.switchTo().window(originalWindow);
    }

    public void SelectVendorName() {
        waitFor();
        WebElement lists = driver.findElement(By.id("vendoridn"));
        Select se = new Select(lists);
        se.selectByIndex(6);

    }

    public void ClickCheckbox() {
        clickOnElement(InputCheckBox);
    }

    public void ClickCheckboxes() {
        clickOnElement(InputCheckBox);
        clickOnElement(InputCheckBox2);
    }

    public void clickPrintOptionInList() {
        waitFor();
        WebElement category1 = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])"));
        category1.click();
        waitFor();
        clickOnElement(PrintItem);
    }

    public void ClickSearchIcon() {
        clickOnElement(SearchIcon1);
    }

    public void EnterSearchData(String value) {
        enterTextOnElement(SearchBar, value);
    }

    public void clickEditIcon() {

        clickOnElement(ClickEditIcon);

    }

    public void ClickEditIcon(String value) {
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(EditIcon, value)));
        clickOnElement(By.xpath(dynamicLocators(EditIcon, value)));

    }

    public void ClickAddBtn() {
        waitFor();
        clickOnElement(addBtn);
    }

    public void ClickBtn() {
        clickOnElement(addBtn);
    }

    public void EnterPartNumber(String value) {
        enterTextOnElement(SearchPartNumber, value);
        clickOnElement(searchIcon);
    }

    public void selectAssignTo() {
        waitFor();
        selectFromDropDownByIndex(assignTo, 2);
    }

    public void clickUpdateOptionInList() {
        waitFor();
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])"));
        waitUntilElementIsDisplayed(By.xpath("(//a[@id='dropdownMenuLink'])"));
        ag.doubleClick(category).build().perform();
        clickOnElement(ClickUpdateBtn);
    }

    public boolean SelectStatusText() {
        System.out
                .println("the selected " + getTextOnElement(SelectText) + "   " + "order status details are displayed");
        return true;
    }

    public boolean ISelectStatusText() {
        System.out.println(
                "the selected " + getTextOnElement(ISelectText) + "   " + "order status details are displayed");
        return true;
    }

    public void SelectOrderStatus(String val) {
        waitFor();
        selectFromDropDown(SelectStatus, val);
    }

    public void SelectOrderStatus1(String val) {
        selectFromDropDown(SelectStatus1, val);
    }

    public void SelectUpdateStatus(String val2) {
        waitFor();
        Actions ac = new Actions(driver);
        WebElement ele = driver
                .findElement(By.xpath("((//table[@id='myTable'][1])[1]/tbody/tr[1]/td[position()>last()-3])[1]"));
        ac.doubleClick(ele).build().perform();
        waitFor();
        clickOnElement(SelectCancelled);
        waitFor();
        enterTextOnElement(EnterRemarksCan, val2);
        clickOnElement(ClickSaveButton);
    }

    public void SelectUpdateStatus1(String val2) {
        Actions ac = new Actions(driver);
        WebElement ele = driver
                .findElement(By.xpath("((//table[@id='myTable'])[2]/tbody/tr[1]/td[position() > last() - 3])[1]"));
        ac.doubleClick(ele).build().perform();
        waitFor();
        clickOnElement(ICancelled);
        waitFor();
        enterTextOnElement(EnterRemarksCan, val2);
        waitFor();
        clickOnElement(ClickSaveButton);
    }

    public void ClickSearch() {
        clickOnElement(SearchButton);
    }

    public void EnterEnquiryNumber(String val) {
        enterTextOnElement(EnqNumber, val);
    }

    public void SelectEnquiryNumber() {
        System.out.println(getTextOnElement(EnquiryNumber));
    }

    public void ClickInsuranceTab() {
        clickOnElement(InsuranceTab);
    }

    public void SearchButton() {
        clickOnElement(ISearchBtn);
    }

    public void EditIconClick() {
        clickOnElement(IconEdit);
    }

    public void clickOrderSearchButton() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(partsOrderDropdown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(OrderSearch));
                    if (isDisplayed(OrderSearch)) {
                        break;
                    } else {
                        clickOnElement(OrderSearch);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickOrdersearch() {
        try {
            clickOnElement(OrderSearch);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void ClickDropDown() {
        WebElement DropDown = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])[1]"));
        Actions ac = new Actions(driver);
        ac.doubleClick(DropDown).build().perform();
        clickOnElement(AddItem);
    }

    public void ClickRefreshIcon() {

        clickOnElement(RefreshIcon);
    }

    public void ClickEnquirySearchOption() {
        clickOnElement(EnquirySearch);
    }

    public void ClickBackBtn() {

        clickOnElement(backBtn);
    }

    public void ClickNewOrderButton() {

        clickOnElement(NewOrderButton);
    }

    public void clickAddBtn() {

        clickOnElement(addBtn2);
    }

    public void HamburgerIcon() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(Invoice));
                    if (isDisplayed(Invoice)) {
                        break;
                    }
                } catch (Exception e) {
                    clickOnElement(icon);
                }
            }
        }

    }

    public void clickCGSTIGSTButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(Invoice);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(CGSTInvoice));
                    if (isDisplayed(CGSTInvoice)) {
                        break;
                    } else {
                        clickOnElement(CGSTInvoice);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickCGST() {
        try {
            Thread.sleep(2000);
            clickOnElement(CGSTInvoice);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void enterNameTextbox(String name) {
        try {

            Thread.sleep(1000);
            enterTextOnElement(customernameDl, name);
            Thread.sleep(1000);
            driver.findElement(customernameDl).sendKeys(Keys.BACK_SPACE);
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
        clickOnElement(ClickCreateBtn);
    }

    public void enterBranch(String val1) {
        selectFromDropDown(Paymenttype, val1);
    }

    public void enterQuantity(String quantity) throws InterruptedException {
        clickOnElement(enterQuantity);
        enterTextOnElement(quantityInPopUp, quantity);
        clickOnElement(ButtonOk);
        waitFor();
        doubleClick(actions);
        waitFor();
        clickOnElement(saveOrderButton);
        waitFor();
    }

    public void invlidEnum(String enumber){
        enterTextOnElement(EnqNumber,enumber);
    }
    public String getenteredenum(){
        return getEnteredTextFromInputField(EnqNumber);
    }


    public void enterinvalidvnumhcodecom(String vnumber,String comme,String hscode){
        enterTextOnElement(vnu,vnumber);
        enterTextOnElement(comments,comme);
        clearAndEnterInvalidInput(hcode,hscode);

    }

    public String getenteredvenumber(){
        return getEnteredTextFromInputField(vnu);
    }
    public String getentercom(){
        return getEnteredTextFromInputField(comments);
    }

    public String getentredhsncode(){
        return getEnteredTextFromInputField(hcode);
    }

    public void enterinvalidmqinqtyrem(String mrp,String qtyo,String qtyi,String remarkso,String pcodes){
        clearAndEnterInvalidInput(prices,mrp);
        clearAndEnterInvalidInput(oqty,qtyo);
        clearAndEnterInvalidInput(iqty,qtyi);
        enterTextOnElement(tremarks,remarkso);
        clearAndEnterInvalidInput(pcodess,pcodes);

    }
    public String getenteredprice(){
        return getEnteredTextFromInputField(prices);
    }
    public String getenteredoqty(){
        return getEnteredTextFromInputField(oqty);
    }
    public String getenterediqty(){
        return getEnteredTextFromInputField(iqty);
    }

    public String getenteredremarks(){
        return getEnteredTextFromInputField(tremarks);
    }

























}
