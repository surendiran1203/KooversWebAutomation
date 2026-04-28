package pages.PartsOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;

import java.time.Duration;

public class EstimateEnquiryDetailsPage extends BasePage {

    public EstimateEnquiryDetailsPage(WebDriver driver) {
        super(driver);
    }

    private final By PartsTabDrop = By.xpath("//h4//b[text()='Parts Order']");
    private final By EnquiryDetails = By.xpath("//th[text()='Estimate Enquiry Details']");
    private final By SearchEs = By.xpath("//input[@id='search']");
    private final By SelectBy = By.id("srchBy");
    private final By EnquiryNo = By.id("enqnum");
    private final By EditIcon = By.xpath("(//table[@id='myTable']/tbody/tr/td[position()=2])[1]/i");
    private final By EnterQuan = By.id("txtOrderQnty");
    private final By EnterRemarks = By.id("txtDescription");
    private final By SaveBtn = By.xpath("//input[@id='btnAdd']");
    private final By StatusItem = By.id("itemStatus");
    private final By SearchIns = By.id("searchins");
    private final By selectIns = By.id("itemStatusins");
    private final By selectInsOrder = By.id("srchByins");
    private final By selecInsurance = By.id("nav-contactsTab-tab");
    private final By SearchBtn = By.xpath("//input[@id='search']");
    private final By EnqNum = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[5]");
    private final By Edit = By.xpath("(//table[@id='myTable']/tbody/tr/td[position()=last()-2])[1]");
    private final By clickSearch = By.xpath("//input[@id='search']");
    private final By clickEdit = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[2]/i");
    private final By SelectStatus = By.id("txtItemStatus");
    private final By EditsI = By.xpath("//table[@id='myTable']/tbody/tr[position()=last()]/td[8]/i");
    private final By Epartcode=By.id("txtPartsCode");
    private final By EMRP=By.id("txtMRP");
    private final By EDiscount=By.id("txtDiscount");
    private final By ERemarks=By.xpath("//*[@id='txtDescription']");


    public void clickSearchBtn() {
        clickOnElement(clickSearch);
    }

    public void clickEditIcon(String val) {
        clickOnElement(clickEdit);
        selectFromDropDown(SelectStatus, val);
        clickOnElement(SaveBtn);
    }

    public void clickEdit() {
        waitFor();
        clickOnElement(Edit);
    }

    public void clickEditI() {
        clickOnElement(EditsI);
    }

    public void clickSearch() {
        clickOnElement(SearchBtn);
    }

    public void SelectInsurance() {
        clickOnElement(selecInsurance);
    }

    public void SelectSearchIns() {
        clickOnElement(SearchIns);
    }

    public void SelectStatusIns(String val) {
        selectFromDropDown(selectIns, val);
    }

    public void SelectOrderStatus(String val) {
        selectFromDropDown(selectInsOrder, val);
        waitFor();
        clickOnElement(SearchIns);
    }

    public void ClickSearchIns() {
        clickOnElement(SearchIns);
    }

    public void clickEstimateEnqDetailsButton() throws InterruptedException {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(5000));
        Thread.sleep(3000);
        try {
            clickOnElement(PartsTabDrop);
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(EnquiryDetails));
                    if (isDisplayed(EnquiryDetails)) {
                        break;
                    } else {
                        clickOnElement(EnquiryDetails);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickEstimateEnqDetails() {
        try {
            clickOnElement(EnquiryDetails);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void SelectSearchBy(String val) {
        waitFor();
        selectFromDropDown(SelectBy, val);
        waitFor();
        clickOnElement(SearchEs);
    }

    public void EnterEnquiryNo() {
        clickOnElement(SearchEs);
        enterTextOnElement(EnquiryNo, getTextOnElement(EnqNum));
        clickOnElement(SearchEs);
    }

    public void ClickEditIcon() {
        clickOnElement(EditIcon);
    }

    public void EnterQuantity(String val) {
        waitFor();
        enterTextOnElement(EnterQuan, val);
    }

    public void EnterRemarks(String val) {
        enterTextOnElement(EnterRemarks, val);
        clickOnElement(SaveBtn);
    }

    public void SelectItemStatus(String val) {
        selectFromDropDown(StatusItem, val);
        clickOnElement(SearchEs);
    }
    public void invalidenqnum(String enqnum) {
        enterTextOnElement(EnquiryNo, enqnum);
    }
    public String getEnqirynum() {
        return getEnteredTextFromInputField(EnquiryNo);
    }

    public void invaliddetails1(String Pt_code,String Or_qty,String MRPdata,String DSC,String Rmks){
        clearAndEnterInvalidInput(Epartcode,Pt_code);
        clearAndEnterInvalidInput(EnterQuan,Or_qty);
        clearAndEnterInvalidInput(EMRP,MRPdata);
        clearAndEnterInvalidInput(EDiscount,DSC);
        clearAndEnterInvalidInput(ERemarks,Rmks);
    }

    public String getpatcode(){
        return getEnteredTextFromInputField(Epartcode);
    }
    public String getorderQty(){
        return getEnteredTextFromInputField(EnterQuan);
    }
    public String getMRPdata(){
        return getEnteredTextFromInputField(EMRP);
    }
    public String getDisc(){
        return getEnteredTextFromInputField(EDiscount);
    }
    public String getRmks(){
        return getEnteredTextFromInputField(ERemarks);
    }
}
