package pages.Materialmanagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.ArrayList;
import java.util.List;

public class StockEntryModificationPage extends BasePage {

    public StockEntryModificationPage(WebDriver driver) {
        super(driver);
    }

    private final By Common_items = By.xpath("//input[@id='commonItemradio']");
    private final By MaterialManagement = By.xpath("//h4/b[contains(text(),'Material Management')]");
    private final By StockModification = By.xpath("//th[contains(text(),'Stock Entry Modification')]");
    public static String pcode;
    private final By Matcode = By.id("materialCode");
    private final By searchbtn = By.id("searchins");
    private final By Stockdate = By.xpath("//table[@id='myTable']/tbody/tr/td/following-sibling::td[4]");
    private final By MaterialCode = By.xpath("//table[@id='myTable']/tbody/tr/td/following-sibling::td[2]");
    private final By selectDropdownStock = By.id("companyBranchDL");
    private final By searchTextfiled = By.id("myInput");
    private final By GRNNumber = By.xpath("//table[@id='myTable']/tbody/tr/td/following-sibling::td[1]");
    private final By Editicon = By.xpath("(//table[@id='myTable']/tbody/tr/td/following-sibling::td[14])[1]");
    private final By Headertitle = By.xpath("//h3[@id='allModalHeader']");
    private final By ClickCancel = By.id("btncancel");
    private final By EnterMRP = By.id("transferMRP");
    private final By PD = By.id("availablePD");
    private final By CGST = By.id("taxPercentageCgst");
    private final By SaveBtn = By.id("btnTransferAdd");

    public void ModifyMaterialDetails(String val1, String val2) {
        enterTextOnElement(EnterMRP, val1);
        enterTextOnElement(PD, val2);
        selectFromDropDownByIndex(CGST, 4);
        clickOnElement(SaveBtn);
    }

    public void clickCommontItems() {
        clickOnElement(Common_items);
    }

    public List<String> getPartcodeList() {
        List<String> partlist = new ArrayList<>();

        List<WebElement> listpart = driver
                .findElements(By.xpath("//table[@id='myTable']/tbody/tr[2]/following-sibling::tr/td[5]"));
        for (int i = 0; i < listpart.size(); i++) {
            WebElement partcode = listpart.get(i);
            partlist.add(partcode.getText());
            if (i == 19) {
                pcode = partcode.getText();

                WebElement addbtn = driver.findElement(By.xpath("(//input[@value='Add'])[20]"));
                addbtn.click();
                break;
            }

        }

        return partlist;
    }

    public void clickStockModification() {
        waitFor();
        clickOnElement(MaterialManagement);
        waitFor();
        clickOnElement(StockModification);
    }

    public void entermatcode() {
        enterTextOnElement(Matcode, pcode);
        waitFor();
        clickOnElement(searchbtn);
    }

    public void getstockdate() {
        waitFor();

    }

    public String getmatcode() {
        waitFor();
        return getTextOnElement(MaterialCode);
    }

    public void SelectCompanyBranch() {
        selectFromDropDownByIndex(selectDropdownStock, 1);
    }

    public void EntertText() {
        enterTextOnElement(searchTextfiled, getTextOnElement(GRNNumber));
    }

    public void clickEditicon() {
        clickOnElement(Editicon);
    }

    public String HeaderTitle() {
        return getTextOnElement(Headertitle);
    }

    public void ClickCancel() {
        clickOnElement(ClickCancel);
    }

}
