package pages.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;
import scenarios.stepDefinitions.Masters.ProductStockItem_Stepdefs;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class ProductStockItemPage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Master_dropdown = By.id("ui-id-9");
    private final By Productstockitem = By.xpath("//th[text()='Products ( Stock Items) ']");
    private final By Add_Material = By.id("addButtn");
    private final By MainCategory = By.id("maincategoryContainer");
    private final By SubCategory = By.id("subcategContai");
    private final By name = By.id("matName");
    private final By code = By.id("materialCode");
    private final By hsncode = By.id("hsnCode");
    private final By vehiclesegment = By.id("evSegment");
    private final By tax_tab = By.xpath("//a[@id='nav-taxTab-tab']");
    private final By Tax_Add = By.xpath("//input[@onclick='addTaxDetails()']");
    private final By TaxName = By.id("taxNameDL");
    private final By OkButton = By.xpath("//input[@onclick='addTaxOpnLst()']");
    private final By SaveButton = By.xpath("(//input[@id='btnSave'])[1]");
    private final By Search = By.xpath("//input[@value='Search']");
    private final By DeleteButton = By.xpath("(//i[@id='deletegeneric'])[1]");
    private final By EditButton = By.xpath("(//i[@id='updategeneric'])[1]");
    private final By SequenceNo = By.id("seqNo");
    private final By MainCategories = By.id("maincategoryContainer");
    private final By ProductBrand = By.id("materialbrand");
    private final By uom = By.id("materialUom");
    private final By isoffer = By.id("isOfferTxt");
    private final By isfastmoving = By.id("isFastTxt");
    private final By ProductCode = By.id("productCodeDl");
    private final By CompatibilityTab = By.xpath("//a[@id='nav-compatibilityTab-tab']");
    private final By PriceTab = By.xpath("//a[@id='nav-priceTab-tab']");
    private final By Mrp = By.xpath("//input[@id='mrp']");
    private final By discount = By.xpath("//input[@id='discount']");
    private final By MaxDiscount = By.id("maxDiscount");
    private final By AdditionalMRP = By.xpath("//a[@id='nav-mrpTab-tab']");
    private final By AdditionalAdd = By.xpath("//input[@onclick='addMrpDetails()']");
    private final By MaterialType = By.xpath("//select[@id='matType']");
    private final By PrdBrand = By.xpath("//select[@id='productbrand']");
    private final By MRPP = By.xpath("//input[@id='mrpType']");
    private final By OkayButton = By.xpath("//input[@onclick='multipleMrpSelect()']");
    private final By AlternateItem = By.xpath("//a[@id='nav-altItemsTab-tab']");
    private final By AlternateAdd = By.xpath("//input[@onclick='addAlternativeItems()']");
    private final By PartNumber = By.id("itemMatCode");
    private final By SearchIcon = By.xpath("//i[@class='fa fa-search']");
    private final By selectbutton = By.xpath("(//input[contains(@id,'selectitems_')])[1]");
    private final By OkeButton = By.id("btnAddItemTax");
    private final By VehicleMake = By.id("txtaddMake");
    private final By VehicleModel = By.id("txtaddModel");
    private final By SearchComp = By.xpath("//input[@name='Search']");
    private final By SelectVariant = By.xpath("(//input[contains(@id,'selectid_')])[1]");
    private final By OkeyButton = By.xpath("//tr[@id='oktr']//input[@id='btnAddTax']");
    private final By Add_Compatibility = By.xpath("//input[@onclick='addCompat()']");
    private final By productCode = By.xpath("(//table[@id='myTable']/tbody/tr/td[2])[1]");
    private final By SearchTextField = By.id("myInput");
    private final String Brands = "//td[text()=' %s ']";
    private final By GallerTab = By.id("nav-galleryTab-tab");

    public ProductStockItemPage(WebDriver driver) {
        super(driver);
    }

    public void hamburgerIcon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(Master_dropdown);
    }

    public void ProductClick() {

        clickElementUsingJS(Productstockitem);
    }

    public void addMaterial() {

        clickOnElement(Add_Material);
    }

    public void basicMandatory(String main_category, String sub_category1, String Name, String vehicle_segment)
            throws InterruptedException {
        selectFromDropDown(MainCategory, main_category);
        Thread.sleep(2000);
        selectFromDropDown(SubCategory, sub_category1);
        Thread.sleep(2000);
        enterTextOnElement(name, Name);
        Thread.sleep(2000);
        int Code = ThreadLocalRandom.current().nextInt(100000, 1000000);
        WebElement textbox = driver.findElement(By.id("materialCode"));
        textbox.sendKeys(String.valueOf(Code));

        int HSN_Code = ThreadLocalRandom.current().nextInt(1000000, 10000000);
        WebElement text = driver.findElement(By.id("hsnCode"));
        text.sendKeys(String.valueOf(HSN_Code));

        selectFromDropDown(vehiclesegment, vehicle_segment);
        Thread.sleep(2000);
    }

    public void taxTab() {

        clickOnElement(tax_tab);
    }

    public void taxAddButton() {

        clickOnElement(Tax_Add);
    }

    public void taxSelectionDropDown(String Tax_Name) {
        selectFromDropDown(TaxName, Tax_Name);

    }

    public void OkButton() {

        clickOnElement(OkButton);
    }

    public void SaveButton() {
        clickOnElement(SaveButton);

    }

    public void SaveMaterial() throws InterruptedException {
        try {
            clickOnElement(SaveButton);
            Thread.sleep(700);
            // WebElement loading = driver.findElement(By.xpath("//div[@id=\"loading\"]"));
            wait.until(ExpectedConditions.alertIsPresent());
        } catch (Exception e) {

        }
    }

    public boolean materialSuccessfullyAddedMessage(String materialSuccessfullyAddedMessage)
            throws InterruptedException {

        verifyAlertMessage(materialSuccessfullyAddedMessage);
        return true;
    }

    public void mainCategory(String mainCategory) {
        selectFromDropDown(MainCategory, mainCategory);
        clickOnElement(Search);
    }

    public void deleteButton() {
        clickOnElement(DeleteButton);
    }

    public void deleteMessage(String deleteMessage) throws InterruptedException {
        verifyAlertMessage(deleteMessage);
    }

    public boolean deleteSuccessfulMessage(String deleteSuccessfulMessage) throws InterruptedException {
        verifyAlertMessage(deleteSuccessfulMessage);
        return true;
    }

    public void editButton() {
        clickOnElement(EditButton);
    }

    public void editMaterial(String Main_Categories, String Sub_Category, String Display_Sequence_No) {
        selectFromDropDown(MainCategories, Main_Categories);
        selectFromDropDown(SubCategory, Sub_Category);
        enterTextOnElement(SequenceNo, Display_Sequence_No);
    }

    public boolean materialUpdateMessage(String materialUpdateMessage) throws InterruptedException {
        return verifyAlertMessage(materialUpdateMessage);

    }

    public void mainSubBrands(String Main_Category, String Product_Brand) {
        selectFromDropDown(MainCategory, Main_Category);
        selectFromDropDown(ProductBrand, Product_Brand);
        clickOnElement(Search);
    }

    public boolean nullClick() {
        clickOnElement(SaveButton);
        try {
            WebElement text = driver.findElement(By.id("maincategoryContainer-error"));
            text.isDisplayed();
            return true;
        } catch (Exception e) {
            return false;
        }

    }

    public void allItems(String Main_Category, String Sub_Category, String Name, String Vehicle_Segment, String UOM,
            String Is_Offer, String Is_Fastmoving, String Product_Brand) throws InterruptedException {
        selectFromDropDown(MainCategory, Main_Category);
        Thread.sleep(2000);
        selectFromDropDown(SubCategory, Sub_Category);
        Thread.sleep(2000);
        enterTextOnElement(name, Name);
        Thread.sleep(2000);

        int Code = ThreadLocalRandom.current().nextInt(100000, 1000000);
        WebElement textbox = driver.findElement(By.id("materialCode"));
        textbox.sendKeys(String.valueOf(Code));

        int HSN_Code = ThreadLocalRandom.current().nextInt(1000000, 10000000);
        WebElement text = driver.findElement(By.id("hsnCode"));
        text.sendKeys(String.valueOf(HSN_Code));

        selectFromDropDown(vehiclesegment, Vehicle_Segment);
        Thread.sleep(2000);
        selectFromDropDown(uom, UOM);
        Thread.sleep(2000);
        selectFromDropDown(isoffer, Is_Offer);
        Thread.sleep(2000);
        selectFromDropDown(isfastmoving, Is_Fastmoving);
        Thread.sleep(2000);
        selectFromDropDown(ProductBrand, Product_Brand);
        Thread.sleep(2000);

    }

    public void productCode(String Main_Category, String Product_Brand) {
        selectFromDropDown(MainCategory, Main_Category);
        selectFromDropDown(ProductBrand, Product_Brand);
        clickOnElement(Search);
        enterTextOnElement(ProductCode, getTextOnElement(productCode));
        waitFor();
        clickOnElement(Search);
    }

    public void CompatibilityTab() {
        clickOnElement(CompatibilityTab);
        clickOnElement(Add_Compatibility);
    }

    public void PriceTab() {
        clickOnElement(PriceTab);
    }

    public void priceEdit(String MRP, String Discount, String Max_Discount) {
        enterTextOnElement(Mrp, MRP);
        enterTextOnElement(discount, Discount);
        enterTextOnElement(MaxDiscount, Max_Discount);
    }

    public void AdditionalMRPTab() {
        clickOnElement(AdditionalMRP);
    }

    public void additonalMrpData(String Material_Type, String Product_Brand, String MRP) {
        clickOnElement(AdditionalAdd);
        selectFromDropDown(MaterialType, Material_Type);
        selectFromDropDown(PrdBrand, Product_Brand);
        enterTextOnElement(MRPP, MRP);
    }

    public void additionalOkayButton() {
        clickOnElement(OkayButton);
    }

    public void alternateItemTab() {
        clickOnElement(AlternateItem);
    }

    public void alternateAdd() {
        clickOnElement(AlternateAdd);
    }

    public void partnumber(String part_number) {
        enterTextOnElement(PartNumber, part_number);
        clickOnElement(SearchIcon);
    }

    public void alternateselectandok() {
        clickOnElement(selectbutton);
        clickOnElement(OkeButton);
    }

    public void vehicleModel(String Vehicle_Make, String Vehicle_Model) throws InterruptedException {
        enterTextOnElement(VehicleMake, Vehicle_Make);
        Thread.sleep(1500);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();

        enterTextOnElement(VehicleModel, Vehicle_Model);
        Thread.sleep(1500);
        actions = new Actions(driver);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        Thread.sleep(1000);
        actions.sendKeys(Keys.BACK_SPACE).perform();
        actions.sendKeys(Keys.ARROW_DOWN).perform();
        actions.sendKeys(Keys.ENTER).perform();

        clickOnElement(SearchComp);
    }

    public void selectVariant() {
        clickOnElement(SelectVariant);
        clickOnElement(OkeyButton);

    }

    public void enterSearchField(String search) {
        enterTextOnElement(SearchTextField, search);
    }

    public boolean verifyVendorNameList() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(Brands, ProductStockItem_Stepdefs.Brand)));
        List<WebElement> data = driver.findElements(By.xpath(dynamicLocators(Brands, ProductStockItem_Stepdefs.Brand)));
        for (WebElement element : data) {
            if (element.getText().contains(ProductStockItem_Stepdefs.Brand)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

    public boolean verifiesVendorNameList() {
        boolean result = false;
        waitUntilElementIsDisplayed(By.xpath(dynamicLocators(Brands, ProductStockItem_Stepdefs.Brands)));
        List<WebElement> data = driver
                .findElements(By.xpath(dynamicLocators(Brands, ProductStockItem_Stepdefs.Brands)));
        for (WebElement element : data) {
            if (element.getText().contains(ProductStockItem_Stepdefs.Brands)) {
                result = true;
            } else {
                break;
            }
        }
        return result;
    }

    public void galleryClick() {
        clickOnElement(GallerTab);
    }
}
