package pages.Dashboard;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By refreshCustomer = By.xpath("(//input[@id='refreshButton'])[1]");
    private final By refreshWorkshop = By.xpath("(//input[@id='refreshButton'])[2]");
    private final By Hometitle = By.xpath("//h4[contains(text(),'Home')]");

    public String TitleVerify() {
        return getTextOnElement(Hometitle);
    }

    public void clickRefreshCustomerList() {
        waitFor();
        clickOnElement(refreshCustomer);
        waitFor();
    }

    public void clickRefreshWorkshopList() {
        clickOnElement(refreshWorkshop);
    }

    public void CustomerListDisplayed() {
        WebElement CustomerList = driver.findElement(By.xpath("(//input[@id='refreshButton'])[1]"));
        boolean display = CustomerList.isDisplayed();
        if (display) {
            System.out.println("The customer list button is visible");
        } else {
            System.out.println("The customer list button is not visible");
        }

    }

    public void WorkshopListDisplayed() {
        WebElement CustomerList = driver.findElement(By.xpath("(//input[@id='refreshButton'])[2]"));
        boolean display = CustomerList.isDisplayed();
        if (display) {
            System.out.println("The customer list button is visible");
        } else {
            System.out.println("The customer list button is not visible");
        }

    }

}
