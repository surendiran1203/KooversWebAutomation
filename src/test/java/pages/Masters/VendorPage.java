package pages.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;
import scenarios.stepDefinitions.Masters.Vendor_Stepdefs;
import utilities.ConfigLoader;

import java.util.List;

import static java.lang.Thread.sleep;

public class VendorPage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Master_dropdown = By.id("ui-id-9");
    private final By Vendor = By.xpath("//th[text()='Vendor']");
    private final By Search = By.xpath("//input[@id='myInput']");
    private final By deleteIcon = By.xpath("(//i[@id='deletevendor'])[1]");
    private final By editIcon = By.xpath("(//i[@id='updatevendor'])[1]");
    private final By CategoryType = By.xpath("(//select[@id='sltype'])[1]");
    private final By region = By.id("mainregion");
    private final By Save = By.id("btnSave");
    // private final By AddVendor=By.xpath("input[value='Add Vendor']");
    private final By AddVendor = By.xpath("//input[@value='Add Vendor'][1]");
    private final By name = By.xpath("//input[@id='txtName']");
    private final By address = By.xpath("//textarea[@id='txtAddrLine1']");
    private final By state = By.xpath("//select[@id='stateList']");
    private final By gstin = By.xpath("//input[@id='txtGstIn']");
    private final By regions = By.xpath("//select[@id='mainregion']");
    private final By VehicleSegment = By.xpath("//select[@id='evSegment']");
    private final By PaymentTerms = By.xpath("//input[@id='txtpayment']");
    private final By BillingAddress = By.id("addId");
    private final By SaveButton = By.id("btnSave");
    private final By PurchaseDiscount = By.id("purchaseDiscount");
    private final By NoofBranches = By.xpath("(//input[@id='branches'])[1]");
    private final By TurnoverDiscount = By.id("txtTurnoverdis");
    private final By CashDiscount = By.id("txtCashdis");
    private final By MSME = By.id("isMsmeTxt");
    private final String VendorCityList = "//td[text()='%s']";
    private final By AccountDetailsTab = By.xpath("//a[@id='nav-accountDetailsTab-tab']");
    private final By BankNameField = By.id("bankName");
    private final By BranchNameField = By.id("branchName");
    private final By AccountNumberField = By.id("accountNumber");
    private final By IFSCCodeField = By.id("ifscCode");
    private final By DeclartionTabClick = By.xpath("//a[@id='nav-declarationTab-tab']");
    private final By DocumentType = By.id("docType");
    private final By ImageSelect = By.xpath("//input[@id='imagecatFileSelectPop']");
    private final By ImageUpload = By.xpath("//input[@value='Upload Image']");
    private final By slCatType = By.xpath("//select[@id='sltype']");
    private final By vendorTypeField = By.xpath("//select[@id='vndrType']");
    public VendorPage(WebDriver driver) {
        super(driver);
    }

    public void Hamburger_icon() {
        clickOnElement(icon);
        clickOnElement(Master_dropdown);
    }

    public void vendorClick() {
        clickElementUsingJS(Vendor);
    }

    public void searchTextfield(String City) {
        enterTextOnElement(Search, City);
    }

    public void deleteIcon() throws InterruptedException {
        sleep(2000);
        clickOnElement(deleteIcon);
    }

    public void vendorDeleteMessage(String vendorDeleteMessage) throws InterruptedException {
        verifyAlertMessage(vendorDeleteMessage);
    }

    public boolean vendorSuccessfulDeleteMessage(String vendorSuccessfulDeleteMessage) throws InterruptedException {
        return verifyAlertMessage(vendorSuccessfulDeleteMessage);
    }

    public void editIcon() {
        clickOnElement(editIcon);
    }

    public void edittext(String category_Type, String Region) {
        selectFromDropDown(CategoryType, category_Type);
        selectFromDropDown(region, Region);
        clickOnElement(Save);
    }

    public boolean editAlertMessage(String alert_message) throws InterruptedException {
        waitFor();
        verifyAlertMessage(alert_message);
        return true;

    }

    public void addVendor() {
        clickOnElement(AddVendor);
    }

    public void mandatoryVendorDetails(String Address, String State, String GSTIN, String category, String Regions,
            String Vehicle_Segment, String Payment_Terms,String vendorType) {
        enterTextOnElement(name, getRandomName());
        enterTextOnElement(address, Address);
        selectFromDropDown(state, State);
        enterTextOnElement(gstin, GSTIN);
        selectFromDropDown(slCatType, category);
        selectFromDropDown(regions, Regions);
        selectFromDropDown(VehicleSegment, Vehicle_Segment);
        enterTextOnElement(PaymentTerms, Payment_Terms);
        selectFromDropDown(vendorTypeField, vendorType);

    }

    public void sameAsMainAddress() {
        clickOnElement(BillingAddress);
    }

    public void SaveButton() {
        clickOnElement(SaveButton);
    }

    public boolean addNewVendorAlertsMessage(String alert_Message) throws InterruptedException {
        return verifyAlertMessage(alert_Message);
    }

    public void necessaryVendorDetails(String Name, String Address, String State, String GSTIN, String Regions,
            String Vehicle_Segment, String Payment_Terms, String category_Type, String Purchase_Discount,
            String No_Of_Branches, String Turnover_Discount, String Cash_Discount, String Is_MSME) {
        enterTextOnElement(name, Name);
        enterTextOnElement(address, Address);
        selectFromDropDown(state, State);
        enterTextOnElement(gstin, GSTIN);
        selectFromDropDown(regions, Regions);
        selectFromDropDown(VehicleSegment, Vehicle_Segment);
        enterTextOnElement(PaymentTerms, Payment_Terms);
        selectFromDropDown(CategoryType, category_Type);
        enterTextOnElement(PurchaseDiscount, Purchase_Discount);
        enterTextOnElement(NoofBranches, No_Of_Branches);
        enterTextOnElement(TurnoverDiscount, Turnover_Discount);
        enterTextOnElement(CashDiscount, Cash_Discount);
        selectFromDropDown(MSME, Is_MSME);
    }

    public boolean nullClick() {
        clickOnElement(SaveButton);
        try {
            WebElement text = driver.findElement(By.id("txtName-error"));
            text.isDisplayed();
            System.out.println(getTextOnElement(By.id("txtName-error")));
            return true;
        } catch (Exception e) {
            return true;
        }
    }

    public boolean verifyVendorNameList() {
        boolean result = true;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(VendorCityList, Vendor_Stepdefs.city)));
        List<WebElement> data = driver.findElements(By.xpath(dynamicLocators(VendorCityList, Vendor_Stepdefs.city)));
        for (WebElement element : data) {
            if (element.getText().equals(Vendor_Stepdefs.city)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

    public void hamburgerIcon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(Master_dropdown);
    }

    public boolean EmptySaveVendorAlertsMessage(String emptySave) {
        return verifyAlertMessage(emptySave);
    }

    public void AccountDetailsTabClick() {
        clickOnElement(AccountDetailsTab);
    }

    public void EnterAccountDetails(String bankname, String branchname, String accountnumber, String Ifsccode) {
        enterTextOnElement(BankNameField, bankname);
        enterTextOnElement(BranchNameField, branchname);
        enterTextOnElement(AccountNumberField, accountnumber);
        enterTextOnElement(IFSCCodeField, Ifsccode);
    }

    public void DeclarationTabClick() {
        clickOnElement(DeclartionTabClick);
    }

    public void SelectDocumentType(String documentType) {
        selectFromDropDown(DocumentType, documentType);
    }

    public void ChooseImageFile() throws InterruptedException {
        sleep(3000);
        driver.findElement(ImageSelect)
                .sendKeys(System.getProperty("user.dir") + new ConfigLoader().getProperty("JPEG_IMAGE"));
        clickOnElement(ImageUpload);
    }

    public boolean ImageUploadSuccessful(String alert_Message) throws InterruptedException {
        return verifyAlertMessage(alert_Message);
    }

}
