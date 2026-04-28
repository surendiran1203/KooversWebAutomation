package pages.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;
import scenarios.stepDefinitions.Masters.GenericMasterInquiry_StepDef;

public class FreeFlowSearchPage extends BasePage {
    private final By icon = By.xpath("//img[@id='headermenuicon']");
    private final By Master_dropdown = By.id("ui-id-9");
    private final By FreeFlowSearch = By
            .id("menubarrow_ktest/webapp_kb/templates/masterdata/material/materialsearchdetails.html");
    private final By MaterialCode = By.xpath("//input[@id='txtMaterialCode']");
    private final By MaterialCodeSearch = By.id("materialCodeSearch");

    public FreeFlowSearchPage(WebDriver driver) {
        super(driver);
    }

    public void Hamburger_icon() {
        clickElementUsingJS(icon);
        clickElementUsingJS(Master_dropdown);
    }

    public void FreeFlowSearch() {
        clickOnElement(FreeFlowSearch);
    }

    public void materialCode(String materialCode) {
        enterTextOnElement(MaterialCode, materialCode);
        clickOnElement(MaterialCodeSearch);

    }
}
