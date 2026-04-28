package pages.Masters;

import org.apache.commons.math3.analysis.function.Add;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;

public class CreateVendorPage extends BasePage {

    public CreateVendorPage(WebDriver driver) {
        super(driver);
    }

    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By MasterDropdown = By.xpath("(//div[@class='row'])[9]/div[2]/h4/b");
    private final By Vendor = By.xpath("((//table[@class='tblaltclrmenuPanel'])[9]/tbody/tr[1]/th)[1]");
    private final By AddV = By.xpath("//input[@value='Add Vendor']");
    private final By Name = By.id("txtName");
    private final By Gstin = By.id("txtGstIn");
    private final By Payment = By.id("txtpayment");
    private final By DropDown = By.id("evSegment");
    private final By Region = By.id("mainregion");
    private final By Address = By.id("txtAddrLine1");
    private final By State = By.id("stateList");
    private final By CheckBox = By.id("addId");
    private final By SaveBtn = By.id("btnSave");
    public static String vename = getRandomName();

    public void enterDetails() {
        waitFor();
        clickElementUsingJS(icon);
        waitFor();
        clickElementUsingJS(MasterDropdown);
        waitFor();
        clickElementUsingJS(Vendor);
    }

    public void ClickButtonAndEnterDetails(String val1, String val2, String val4, String val5, int val3) {
        clickOnElement(AddV);
        vename = getRandomName();
        enterTextOnElement(Name, vename);
        enterTextOnElement(Gstin, generateRandomGSTIN());
        selectFromDropDown(Region, val1);
        selectFromDropDown(DropDown, val2);
        enterTextOnElement(Address, val4);
        selectFromDropDown(State, val5);
        enterTextOnElement(Payment, String.valueOf(val3));
        clickOnElement(CheckBox);
        clickOnElement(SaveBtn);

    }

}
