package pages;

import actiondriver.ActionDriver;
import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private ActionDriver actionDriver;

    //        public HomePage(WebDriver driver) {
//        this.actionDriver = new ActionDriver(driver);
//        }
    public HomePage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }

    //locators
    private By adminTab = By.xpath("//span[text()='Admin']");
    private By userIDButton = By.className("oxd-userdropdown-name");
    private By logoutButton = By.xpath("//a[text()='Logout']");
    private By orangeHRMLogs = By.xpath("//div[@class='oxd-brand-banner']//img");

    //method to verify if Admin tab is visible
    public boolean isAdminTabIsVisible() {
        return actionDriver.isDisplayed(adminTab);
    }

    public boolean verifyOrangeHrmLogo() {
        return actionDriver.isDisplayed(orangeHRMLogs);
    }

    //method to perform logout operations
    public void logout() {
        actionDriver.click(userIDButton);
        actionDriver.click(logoutButton);
    }
}