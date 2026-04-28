package pages.Customer;

import context.ScenarioContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;

import java.time.Duration;

public class SearchByCodePage extends BasePage {
    public ScenarioContext scenarioContext = new ScenarioContext();

    public SearchByCodePage(WebDriver driver) {

        super(driver);
    }

    private final By customerDropdown = By.xpath("//h4//b[text()='Customer']");
    private final By searchByCode = By.xpath("//th[text()='Search By Code']");
    private final By cusCode = By.id("customerCode");
    private final By cusName = By.id("customerName");
    private final By cusMobileNumber = By.id("mobileNo");
    private final By cusGstIn = By.id("gstin");
    private final By cusCity = By.id("cityDL");
    private final By cusSearch = By.id("search");
    private final By cusDeActive = By.id("deact");

    public void clickSearchCodeButton() {
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofMillis(2000));
        try {
            clickOnElement(customerDropdown);
            waitFor();
        } catch (Exception e) {

            for (int i = 0; i <= 3; i++) {
                try {
                    wait1.until(ExpectedConditions.visibilityOfElementLocated(searchByCode));
                    if (isDisplayed(searchByCode)) {
                        break;
                    } else {
                        clickOnElement(searchByCode);
                    }
                } catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
        }

    }

    public void clickSearchByCode() {
        try {
            clickOnElement(searchByCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EnterCusCode(String cCode) {

        enterTextOnElement(cusCode, cCode);
        waitFor();
    }

    public void clickSearchBtn() {
        clickOnElement(cusSearch);
        waitFor();
    }

    public void enterCusName() {
        enterTextOnElement(cusName, CustomerPage.cnameA);
        waitFor();

    }

    public void enterCusGst() {
        enterTextOnElement(cusGstIn, CustomerPage.cGst);
        waitFor();
    }

    public void enterCusMobile() {
        enterTextOnElement(cusMobileNumber, CustomerPage.cMobileA);
        System.out.println("entered mobile number is " + CustomerPage.cMobileA);
    }

    public void enterCity(String cCity) {
        // String cCity = scenarioContext.getCustomerCity();
        selectFromDropDown(cusCity, cCity);
    }

    public void clickDeAct() {
        clickOnElement(cusDeActive);
    }

}
