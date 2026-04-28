package pages.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;
import scenarios.stepDefinitions.Masters.GenericMasterInquiry_StepDef;

import java.util.List;

public class GenericMasterInquiryPage extends BasePage {

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Master_dropdown = By.id("ui-id-9");
    private final By GenericMasterInquiry = By.xpath("//th[text()='Generic Master Inquiry']");
    private final By Mastercode = By.id("txtmastercodename");
    private final By Search = By.id("search-genericmaster");
    private final By text = By.xpath("//input[@id='myInput']");
    private final By DeleteIcon = By.xpath("(//i[@id='deletegeneric'])[1]");
    private final By EditIcon = By.xpath("(//i[@id='updategeneric'])[1]");
    private final By HSNCode = By.id("txtHsnCode");
    private final By SaveButton = By.id("btnSave");
    private final By AddGenericMasterButton = By.xpath("(//input[@value='Add Generic Master'])[1]");
    private final By MaterialName = By.id("txtMaterialName");
    private final By category = By.id("maincategoryContainer");
    private final By VehicleSegment = By.xpath("//select[@id='evSegment']");
    private final By location = By.xpath("//input[@id='txtlocation']");
    private final By city = By.id("txtcity");
    private final By state = By.id("txtstate");
    private final By region = By.xpath("//select[@id='txtregion']");
    private final By pincode = By.id("txtpincode");
    private final By description = By.id("txtregiondescription");
    private final By RackNUmber = By.id("txtRackNames");
    private final By serviceType = By.xpath("//input[@id='txtsrvctyp']");
    private final By UserType = By.xpath("//input[@id='usrtyp']");
    private final By AppUserType = By.xpath("//input[@id='appusrtyp']");
    private final By MainRegion = By.id("txtmainregion");
    private final By RegionCode = By.xpath("//input[@id='regioncode']");
    private final By VendorName = By.id("txttrnsVnd");
    private final String MaterialType = "//td[normalize-space()='%s']";

    public GenericMasterInquiryPage(WebDriver driver) {
        super(driver);
    }

    public void Hamburger_icon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(Master_dropdown);
    }

    public void GenericMasterClick() {
        clickElementUsingJS(GenericMasterInquiry);
    }

    public void mastersCodeSelect(String mastercode) throws InterruptedException {
        selectFromDropDown(Mastercode, mastercode);
        clickOnElement(Search);
        Thread.sleep(5000);
    }

    public void searchTextField(String Text) throws InterruptedException {
        enterTextOnElement(text, Text);
        Thread.sleep(5000);
    }

    public void deleteIcon() {
        clickOnElement(DeleteIcon);
    }

    public void EditIcon() {
        clickOnElement(EditIcon);
    }

    public void HSN(String HSN_Code) {
        enterTextOnElement(HSNCode, HSN_Code);
        clickOnElement(SaveButton);
    }

    public boolean detailsUpdatedMessage(String detailsUpdatedMessage) throws InterruptedException {
        return verifyAlertMessage(detailsUpdatedMessage);

    }

    public void addGenericMaster() {
        clickOnElement(AddGenericMasterButton);
    }

    public boolean saveButtonClick() {
        clickOnElement(SaveButton);
        try {
            WebElement text = driver.findElement(By.id("txtcity-error"));
            text.isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void addMandatoryDetails(String Master_Code, String HSN_Code) {
        selectFromDropDown(Mastercode, Master_Code);
        enterTextOnElement(HSNCode, HSN_Code);

    }

    public boolean mandatoryDetailsSave(String detailsCreatedMessage) throws InterruptedException {
        clickOnElement(SaveButton);
        return verifyAlertMessage(detailsCreatedMessage);
    }

    public void necessaryDetails(String Master_Code, String HSN_Code, String Material_Name, String Vehicle_Segment,
            String Category) {
        selectFromDropDown(Mastercode, Master_Code);
        enterTextOnElement(HSNCode, HSN_Code);
        enterTextOnElement(MaterialName, Material_Name);
        selectFromDropDown(VehicleSegment, Vehicle_Segment);
        selectFromDropDown(category, Category);
    }

    public void masterCodeSelect(String Master_Code) {
        selectFromDropDown(Mastercode, Master_Code);
    }

    public boolean regionErrorMessage() {
        clickOnElement(SaveButton);
        try {
            WebElement text = driver.findElement(By.id("txtlocation-error"));
            text.isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void regionMandatoryDetails(String Location, String City) {
        enterTextOnElement(location, Location);
        enterTextOnElement(city, City);
    }

    public void regionNecessaryDetails(String Location, String City, String State, String Region, String Pincode,
            String Description) {
        enterTextOnElement(location, Location);
        enterTextOnElement(city, City);
        selectFromDropDown(state, State);
        selectFromDropDown(region, Region);
        enterTextOnElement(pincode, Pincode);
        enterTextOnElement(description, Description);
    }

    public void rackNumbers(String Rack_Number) {
        enterTextOnElement(RackNUmber, Rack_Number);
    }

    public void serviceType(String Service_Type) {
        enterTextOnElement(serviceType, Service_Type);
    }

    public void userType(String User_Type) {
        enterTextOnElement(UserType, User_Type);
    }

    public void appUserType(String App_User_Type) {
        enterTextOnElement(AppUserType, App_User_Type);
    }

    public void mainRegion(String Main_Region, String Region_Code) {
        enterTextOnElement(MainRegion, Main_Region);
        enterTextOnElement(RegionCode, Region_Code);

    }

    public void transportVendor(String Vendor_Name) {
        enterTextOnElement(VendorName, Vendor_Name);
    }

    public void deleteMessage(String deleteMessage) throws InterruptedException {
        verifyAlertMessage(deleteMessage);
    }

    public boolean deleteSuccessfulMessage(String deleteSuccessfulMessage) throws InterruptedException {
        return verifyAlertMessage(deleteSuccessfulMessage);
    }

    public boolean verifyMaterialList() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(MaterialType, GenericMasterInquiry_StepDef.MaterialType)));
        List<WebElement> data = driver
                .findElements(By.xpath(dynamicLocators(MaterialType, GenericMasterInquiry_StepDef.MaterialType)));
        for (WebElement element : data) {
            if (element.getText().contains(GenericMasterInquiry_StepDef.MaterialType)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

}
