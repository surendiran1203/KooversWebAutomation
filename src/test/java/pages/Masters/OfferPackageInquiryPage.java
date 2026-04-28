package pages.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import pages.BasePage;
import scenarios.stepDefinitions.Masters.OfferPackageInquiry_StepDef;

import java.util.List;

public class OfferPackageInquiryPage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Master_dropdown = By.id("ui-id-9");
    private final By OfferPackageInquiry = By.xpath("//th[text()='Offer Package Inquiry']");
    private final By Status = By.xpath("//select[@id='status']");
    private final By Search = By.xpath("//input[@value='Search']");
    private final By DeleteIcon = By
            .xpath("//body[1]/div[1]/section[1]/div[1]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[1]/td[2]");
    private final By AddButton = By.xpath("//input[@value='Add']");
    private final By SaveButtonClick = By.id("btnSave");
    private final By searchfield = By.xpath("//input[@id='myInput']");
    private final By EditIcon = By.xpath("(//i[@id='update-material'])[1]");
    private final By VehicleSegment = By.id("evSegment");
    private final By brand = By.xpath("//select[@id='brandContainer']");
    private final By taxName = By.xpath("//input[@id='taxNameDL']");
    private final By DeleteTax = By.xpath("(//i[@id='deleteOption'])[1]");
    private final String SearchType = "//td[text()='%s']";
    private final By Name = By.xpath("//input[@id='offName']");
    private final By Type = By.xpath("//select[@id='offType']");
    private final By ApplicationType = By.xpath("//select[@id='appType']");
    private final By CustomerTabClick = By.xpath("//a[@id='nav-priceTab-tab']");
    private final By ProductRadioButton = By.id("cbAll");
    private final By SamePromoCodeButton = By.id("genpromo");
    private final By DifferentPromoCodeButton = By.id("gendiffpromo");
    public static String packageName = getRandomName() + 123;;
    private final String name = "//td[.='%s']";

    public OfferPackageInquiryPage(WebDriver driver) {
        super(driver);
    }

    public void Hamburger_icon() {
        clickOnElement(icon);
        clickOnElement(Master_dropdown);
    }

    public void OfferPackageInquiry() {
        clickElementUsingJS(OfferPackageInquiry);
    }

    public void status(String status) {
        selectFromDropDown(Status, status);
        clickOnElement(Search);
    }

    public void deleteButton() {
        clickOnElement(DeleteIcon);
    }

    public void deleteMessage(String deleteMessage) throws InterruptedException {
        verifyAlertMessage(deleteMessage);
    }

    public boolean deleteSuccessfulMessage(String deleteSuccessfulMessage) throws InterruptedException {
        return verifyAlertMessage(deleteSuccessfulMessage);

    }

    public void AddButtonClick() {
        clickOnElement(AddButton);
    }

    public boolean SaveButtonClick() {
        clickOnElement(SaveButtonClick);
        try {
            WebElement text = driver.findElement(By.id("offName-error"));
            text.isDisplayed();
            System.out.println(getTextOnElement(By.id("offName-error")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void searchtextfield() {
        enterTextOnElement(searchfield, packageName);

    }

    public void editiconclick() {
        clickOnElement(EditIcon);
    }

    public void editBasic(String Vehicle_Segment, String Brand) {
        selectFromDropDown(VehicleSegment, Vehicle_Segment);
        selectFromDropDown(brand, Brand);

    }

    public void taxSelect(String Tax_Name) throws InterruptedException {
        enterTextOnElement(taxName, Tax_Name);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();
    }

    public boolean updateSuccessfulMessages(String updateSuccessfulMessages) throws InterruptedException {
        return verifyAlertMessage(updateSuccessfulMessages);

    }

    public void saveButton() {
        clickOnElement(SaveButtonClick);
    }

    public void deleteIcon() {
        clickOnElement(DeleteTax);
    }

    public void verifyOfferPackageList() {
        String pk = dynamicLocators(name, packageName);
        isDisplayed(By.xpath(pk));
    }

    public void necessaryFields(String type, String applicationType, String vehicleSegment) {
        enterTextOnElement(Name, packageName);
        selectFromDropDown(Type, type);
        selectFromDropDown(ApplicationType, applicationType);
        selectFromDropDown(VehicleSegment, vehicleSegment);
    }

    public void mandatoryFields(String type, String applicationType) {
        enterTextOnElement(Name, packageName);
        selectFromDropDown(Type, type);
        selectFromDropDown(ApplicationType, applicationType);
    }

    public void saveSuccessful(String alertmessages) throws InterruptedException {
        verifyAlertMessage(alertmessages);
    }

    public void selectType(String type) {
        selectFromDropDown(Type, type);
    }

    public void CustomerTabClick() {
        clickOnElement(CustomerTabClick);
    }

    public void ProductSelectForSamePromocode() {
        clickOnElement(ProductRadioButton);
        clickOnElement(SamePromoCodeButton);
    }

    public void ProductSelectForDifferentPromocode() {
        clickOnElement(ProductRadioButton);
        clickOnElement(DifferentPromoCodeButton);
    }
}
