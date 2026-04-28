package pages.PartsOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import utilities.ConfigLoader;
import java.time.Duration;
import java.util.List;

public class EstimateEnquirySearchPage extends BasePage {

    public EstimateEnquirySearchPage(WebDriver driver) {
        super(driver);
    }

    private final By PartsOrderDropDown = By.xpath("//h4//b[text()='Parts Order']");
    private final By EstimateEnquirySearch = By.xpath("//th[text()='Estimate Enquiry Search']");
    private final By NewEstimateOrderBtn = By.id("newOrder");
    private final By EstimateTitle = By.xpath("//h4[text()='Estimate Order']");
    private final By AddItemBtn = By.id("cancelButtonbtn");
    private final By CustomerName = By.id("customerDL");
    private final By customerList = By.xpath("//ul[@unselectable=\"on\"]//li/div");
    private final By SaveBtn = By.id("saveButton");
    private final By CreateOrderCheckBox = By.id("cbAll");
    private final By ClickCreateOrderBtn = By.xpath("(//a[@id='btnCreateorder'])[4]");
    private final By EditIconClick = By
            .xpath("(//table[@class='tblaltclr table-bordered']/tbody/tr/child::td[last()-2])[1]");
    private final By EditClick = By
            .xpath("(//table[@class='tblaltclr table-bordered']/tbody/tr/child::td[last()])[1]/i");
    private final By UploadImage = By.xpath("(//table[@class='tblaltclr table-bordered']/tbody/tr/child::td[i])[2]");
    private final By UpdateOrderQuan = By.id("txtEditOrderQnty");
    private final By EnterRemarks = By.id("txtEditDescription");
    private final By ClickOkBtn = By.xpath("(//input[@id='btnEdit'])[1]");
    private final By ChooseFileBtn = By.id("imageSelect1");
    private final By ClickUploadImageBtn = By.id("imageSelect1Btn");
    private final By ClickCloseIcon = By.xpath("(//div[@id='allmodalDelete']/i)[6]");
    private final By addButton = By.xpath("(//input[@value='Add'])[1]");
    private final By saveButton = By.xpath("(//input[@id='btnAddMaterialItem'])[2]");
    private final By ClickSearchIcon = By.xpath("(//span[@class='searchmobilebutton'])[2]");
    private final By partNumber = By.id("popproductCodeDl");
    private final By AddButton7 = By.id("btnAdd_55698948");
    private final By RefreshList = By.xpath("//input[@id='headerrefreshimg']");
    private final By SearchButton = By.id("search");
    private final By additionalItem = By.id("additionalItem");
    private final By updateItemStatus = By.id("updateItemStatusAll");
    private final By ClickSaveBtn = By.xpath("(//a[@id='btnCreateorder'])[4]");
    private final By updateItemStatus1 = By.id("updateItemStatus");
    private final By UpdateStatus = By.xpath("(//a[@id='btnCreateorder'][1])[1]");
    private final By SendNotification = By.xpath("(//a[@id='btnItemnotification'])[1]");
    private final By SelectAssignTo = By.id("assignemployeeContainer");
    private final By UpdateAssignTo = By.xpath("(//a[@id='btnassignto'])[1]");
    private final By UpdateCheckboxAssignTo = By.id("cbAssignToAll");
    private final By UpdateETA = By.xpath("(//a[@id='btnCreateorder'])[3]");
    private final By EnterETA = By.id("updateETA");
    private final By ClickUploadImage = By.xpath("(//table[@id='invoicemyTable']/tbody/tr/td[position()=5])[1]");
    private final By ChooseFileButton = By.id("imageSelect1");
    private final By UploadImageButton = By.id("imageSelect1Btn");
    private final By ChooseFileButton1 = By.id("imageSelect2");
    private final By UploadImageButton1 = By.id("imageSelect2Btn");
    private final By ChooseFileButton2 = By.id("imageSelect3");
    private final By ChooseFileButton3 = By.id("imageSelect4");
    private final By UploadImageButton2 = By.id("imageSelect3Btn");
    private final By UploadImageButton3 = By.id("imageSelect4Btn");
    private final By EnquiryNo = By.id("inqnum2");
    private final By SelectStatus = By.id("orderStatus");
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By PartsTabDrop = By.xpath("//h4//b[text()='Parts Order']");
    private final By EnquiryInsurance = By.id("nav-contactsTab-tab");
    private final By EnquiryNumberI = By.id("inqnum2ins");
    private final By InsSearch = By.id("searchins");
    private final By StockDetailsBtn = By.xpath("//input[@onclick='viewVendorStock(id)']");
    private final By HeaderId = By.xpath("(//h3[@id='allModalHeader'])[13]");
    private final By SearchIcon = By.xpath("(//span[@class='searchmobilebutton'])[1]");
    private final By Statusselection = By.xpath("(//select[@class='selectoption'])[2]");
    private final By Updatestatus = By.id("updateItemStatusAll");
    private final By Statusupdate = By.xpath("(//a[@id='dropdownMenuLink'])[1]");
    private final By saveOrderButton = By.xpath("//a[@onclick='updateSalesOrder()']");
    private final By backButton = By.id("backtoorderlistbtn");
    private final By Enquiryvalue = By.xpath("((//table[@id='myTable'])[1]/tbody/tr/td)[1]");
    private final By EditIcon = By.xpath("(//table[@class='tblaltclr table-bordered']/tbody/tr/child::td[i])[1]");
    private final By estimatesearch = By.id("enqnumins");
    private final By estimateBtn = By.id("searchins");
    public String EnqNumber = "//td//img[@id=\"imageUrl\"]/../following-sibling::td[contains(text(),'%s')]";
    private final By ebrand = By.xpath("(//select[@class='form-control selectoptionformcontrol required'])[2]");
    private final By searchbar = By.id("myInput");
    public boolean isTitle;

    public final By NewKooverscat = By.id("customercatg");
    public final By VehicleNum = By.id("txtVehicleNum");
    private final By VehicleNumber1 = By.id("txtVehicleNumber");
    private final By PartNumber1 = By.id("popproductDL");
    private final By Quantity1 = By
            .xpath("(//div[@id='editPopListContainer']/table/tbody/tr/following-sibling::tr/td[6]/input)[1]");
    private final By Partcode=By.xpath("(//input[@class='slashValidation'])[1]");
    private final By EditOrderQty=By.xpath("(//input[@class='numberNum'])[1]");
    private final By EditMRP=By.xpath("(//input[@class='pricealign'])[1]");
    private final By Discount=By.xpath("(//input[@class='pricealign'])[2]");
    private final By ERemarks=By.xpath("(//*[@class='descrp tableinputField'][2])[1]");

    public void enterSearch(String name) {
        enterTextOnElement(searchbar, name);
    }

    public void clickEdit() {
        clickOnElement(EditClick);
    }

    public void selectBrands() {
        handleLoading();
        clickOnElement(RefreshList);
        selectFromDropDown(ebrand, "AUDI");
    }

    public void clickbtn(String Eenum) {
        waitFor();
        enterTextOnElement(estimatesearch, Eenum);
        clickOnElement(estimateBtn);

    }

    public String GetENo(String ENO) {
        return getTextOnElement(By.xpath(dynamicLocators(EnqNumber, ENO)));
    }

    public void ClickIcon() {
        clickOnElement(EditIcon);
    }

    public void clickBack() {
        clickOnElement(backButton);
    }

    public String SelectBranch() {
        return getTextOnElement(HeaderId);
    }

    public void ClickStockDetails() {
        clickOnElement(StockDetailsBtn);
    }

    public void ClickSearchIcon() {
        clickOnElement(SearchIcon);
    }

    public void clickEstimateEnqSearchButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(PartsOrderDropDown);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(EstimateEnquirySearch));
                    if (isDisplayed(EstimateEnquirySearch)) {
                        break;
                    } else {
                        clickOnElement(EstimateEnquirySearch);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickEstimateSearch() {
        try {
            clickOnElement(EstimateEnquirySearch);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void NewEstimateBtn() {
        clickOnElement(NewEstimateOrderBtn);
    }

    public void TitleEsenPage(String title) {
        isTitle = verifyTitle(EstimateTitle, title);
    }

    public void ClickAddItemBtn() {
        clickOnElement(AddItemBtn);
    }

    public void enterCustomerNameTextbox(String name) {
        try {

            Thread.sleep(1000);
            enterTextOnElement(CustomerName, name);
            Thread.sleep(1000);
            driver.findElement(CustomerName).sendKeys(Keys.BACK_SPACE);
            Thread.sleep(1000);

            wait.until(ExpectedConditions.presenceOfElementLocated(customerList));
            List<WebElement> customers = driver.findElements(customerList);
            int ListOfCustomers = customers.size();
            System.out.println(ListOfCustomers);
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

    public void ClickSaveBtn() {
        clickOnElement(SaveBtn);
    }

    public void clickEditIcon() {
        waitFor();
        clickOnElement(EditIconClick);
    }

    public void ClickCreateOrder() {
        clickOnElement(CreateOrderCheckBox);
    }

    public void clickCreateBtnInList() {
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        ag.doubleClick(category).build().perform();
        clickOnElement(ClickCreateOrderBtn);
    }

    public void ClickEditIcon() {
        waitFor();
        clickOnElement(EditIconClick);
    }

    public void ClickUploadImage() {
        clickOnElement(UploadImage);
        waitUntilElementIsDisplayed(ChooseFileBtn);
        driver.findElement(ChooseFileBtn).sendKeys(
                System.getProperty("user.dir") + new ConfigLoader().getProperty("estimateenquirysearch.Image_Data"));
    }

    public void clickAddBtn() {
        clickOnElement(addButton);
    }

    public void EnterQuan(String Quan, String text) {
        enterTextOnElement(UpdateOrderQuan, Quan);
        enterTextOnElement(EnterRemarks, text);
        clickOnElement(ClickOkBtn);
    }

    public void ClickUploadImageBtn() {
        clickOnElement(ClickUploadImageBtn);
    }

    public void CloseIcon() {
        clickOnElement(ClickCloseIcon);
    }

    public void ClickSaveButton() {
        clickOnElement(saveButton);
    }

    public void EnterPartNum(String value) {
        enterTextOnElement(partNumber, value);
        clickOnElement(ClickSearchIcon);
    }

    public void ClickAddButton7() {

        clickOnElement(AddButton7);
    }

    public void EnterInquiryNo() {
        enterTextOnElement(EnquiryNo, getTextOnElement(Enquiryvalue));
        System.out.println("the enquiry number is" + getTextOnElement(Enquiryvalue));
    }

    public void SelectOrderStatus2(String val) {
        selectFromDropDown(SelectStatus, val);
    }

    public void CheckUploadImage() {
        WebElement image1 = driver.findElement(By.id("imageSelect1Btn"));
        WebElement image2 = driver.findElement(By.id("imageSelect2Btn"));
        WebElement image3 = driver.findElement(By.id("imageSelect3Btn"));
        WebElement image4 = driver.findElement(By.id("imageSelect4Btn"));

        boolean uploadSuccessful = false;

        try {
            if (image1.isDisplayed()) {
                driver.findElement(ChooseFileButton)
                        .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("JPEG_IMAGE"));
                clickOnElement(UploadImageButton);
                uploadSuccessful = true; // Mark as successful
            } else if (image2.isDisplayed()) {
                driver.findElement(ChooseFileButton1)
                        .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("JPEG_IMAGE"));
                clickOnElement(UploadImageButton1);
                uploadSuccessful = true;
            } else if (image3.isDisplayed()) {
                driver.findElement(ChooseFileButton2)
                        .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("JPEG_IMAGE"));
                clickOnElement(UploadImageButton2);
                uploadSuccessful = true;
            } else if (image4.isDisplayed()) {
                driver.findElement(ChooseFileButton3)
                        .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("JPEG_IMAGE"));
                clickOnElement(UploadImageButton3);
                uploadSuccessful = true;
            }

            if (!uploadSuccessful) {
                System.out.println("No upload options are displayed. Skipping image upload.");
                driver.findElement(By.xpath("//div[@id='openImagePopUp']//div/following-sibling::div/i")).click();
            }

        } catch (Exception e) {
            System.err.println("An error occurred during the image upload check: " + e.getMessage());
        }

    }

    public void ClickImageUpload() {
        clickOnElement(ClickUploadImage);
    }

    public void ClickUpdateItemStatus(String val) {
        selectFromDropDown(updateItemStatus1, val);
    }

    public void ClickDropdownMenu() {
        waitFor();
        Actions ag = new Actions(driver);
        WebElement link = driver.findElement(By.xpath("(//a[normalize-space()='Update'])[1]"));
        ag.doubleClick(link).build().perform();
        waitFor();
        clickOnElement(UpdateStatus);
    }

    public void ClickSearch() {
        clickOnElement(SearchButton);
    }

    public void ClickAdditionalItem() {
        clickOnElement(additionalItem);
    }

    public void ClickUpdateItem() {
        clickOnElement(updateItemStatus);
    }

    public void clickSaveOptionInList() {
        waitFor();
        clickOnElement(RefreshList);
        clickOnElement(updateItemStatus);
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        waitUntilElementIsDisplayed(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        ag.doubleClick(category).build().perform();
        clickOnElement(ClickSaveBtn);
    }

    public void clickSaveOptionInList1() {
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        waitUntilElementIsDisplayed(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        ag.doubleClick(category).build().perform();
        clickOnElement(SendNotification);
    }

    public void clickSaveOptionInList2() {
        waitFor();
        clickOnElement(RefreshList);
        waitFor();
        Actions ag = new Actions(driver);
        WebElement category = driver.findElement(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        waitUntilElementIsDisplayed(By.xpath("(//a[@id='dropdownMenuLink'])[2]"));
        ag.doubleClick(category).build().perform();
        clickOnElement(ClickSaveBtn);
    }

    public void ClickUpdateAssignTo(String val) {
        selectFromDropDown(SelectAssignTo, val);
    }

    public void ClickDropdownMenu1() {
        waitFor();
        Actions ag = new Actions(driver);
        WebElement link = driver.findElement(By.xpath("(//a[normalize-space()='Update'])[1]"));
        ag.doubleClick(link).build().perform();
        clickOnElement(UpdateAssignTo);
    }

    public void UpdateAssignToCheckBox() {
        clickOnElement(UpdateCheckboxAssignTo);
    }

    public void ClickDropdownMenu2() {
        Actions ag = new Actions(driver);
        WebElement link = driver.findElement(By.xpath("(//a[normalize-space()='Update'])[1]"));
        ag.doubleClick(link).build().perform();
        clickOnElement(UpdateETA);
    }

    public void EnterETADate(String val) {
        datePicker(EnterETA, val);
    }

    public void Hamburger_icon() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        try {
            clickOnElement(icon);
        } catch (Exception e1) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(PartsTabDrop));
                    if (isDisplayed(PartsTabDrop)) {
                        break;
                    }
                } catch (Exception e) {
                    clickOnElement(icon);
                }
            }
        }

    }

    public void ClickInsuranceTab() {
        clickOnElement(EnquiryInsurance);
    }

    public void SelectInsurance(String val) {

        enterTextOnElement(EnquiryNumberI, val);
        clickOnElement(InsSearch);

    }

    public void clickStatus(String selectstatus) throws InterruptedException {
        selectFromDropDown(Statusselection, selectstatus);
        clickOnElement(Updatestatus);
        doubleClick(Statusupdate);
        waitFor();
        clickOnElement(saveOrderButton);

    }
    public void invalidenum(String ennum) {
        enterTextOnElement(EnquiryNo, ennum);
    }

    public String getEnteredenum() {
        return getEnteredTextFromInputField(EnquiryNo);
    }

    public void invalidKcatandVehnum(String kcat, String vehnum) {
        enterTextOnElement(NewKooverscat, kcat);
        enterTextOnElement(VehicleNum, vehnum);
    }

    public String getKcatandVnum() {
        return getEnteredTextFromInputField(NewKooverscat);
    }

    public String getvnum() {
        return getEnteredTextFromInputField(VehicleNum);
    }

    public void invalidVnumandpartname(String Vnum, String pname) {
        enterTextOnElement(VehicleNumber1, Vnum);
        enterTextOnElement(PartNumber1, pname);
    }

    public String getVehnumber() {
        return getEnteredTextFromInputField(VehicleNumber1);
    }

    public String getpartname() {
        return getEnteredTextFromInputField(PartNumber1);
    }

    public void invalidQuantity(String Qun) {
        enterTextOnElement(Quantity1, Qun);
    }

    public String getQuantity1() {
        return getEnteredTextFromInputField(Quantity1);
    }

    public void Partnum(String patnumber) {
        enterTextOnElement(partNumber, patnumber);
    }

    public String getpatnum() {

        return getEnteredTextFromInputField(partNumber);
    }
    public void invaliddetails(String VehicleNumber,String PartCode,String OrderQty,String MRPice,String DP,String Remark){
        enterTextOnElement(VehicleNum,VehicleNumber);
        enterTextOnElement(Partcode,PartCode);
        enterTextOnElement(EditOrderQty,OrderQty);
        enterTextOnElement(EditMRP,MRPice);
        enterTextOnElement(Discount,DP);
        enterTextOnElement(ERemarks,Remark);
    }
    public String getVehicleNum(){return getEnteredTextFromInputField(VehicleNum);
    }
    public String getPartcode1(){return getEnteredTextFromInputField(Partcode);
    }
    public String getorderqty(){return  getEnteredTextFromInputField(EditOrderQty);
    }
    public String getMRP1(){return getEnteredTextFromInputField(EditMRP);
    }
    public String getDiscount1(){return  getEnteredTextFromInputField(Discount);
    }
    public String getRemarks1(){return getEnteredTextFromInputField(ERemarks);
    }
}
