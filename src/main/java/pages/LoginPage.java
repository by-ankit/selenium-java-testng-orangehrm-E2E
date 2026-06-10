package pages;

import actiondriver.ActionDriver;
import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
    WebDriver driver;


    private ActionDriver actionDriver;

    //locators
    private By userNameField = By.name("username");
    private By passwordField = By.cssSelector("input[type='password']");
    private By loginButton = By.xpath("//button[text()=' Login ']");
    private By errorMessage = By.xpath("//p[text()='Invalid credentials']");

    //initialize the ActionDriver object by passing WebDriver instance
//    public LoginPage(WebDriver driver) {
//        this.actionDriver = new ActionDriver(driver);
//    }

    public LoginPage(WebDriver driver) {
        this.actionDriver = BaseClass.getActionDriver();
    }


    //method to perform login action
    public void login(String username, String password) {
        actionDriver.enterText(userNameField, username);
        actionDriver.enterText(passwordField, password);
        actionDriver.click(loginButton);
    }

    //method to check if error message is displayed
    public boolean isErrorMessageIsDisplayed() {
        return actionDriver.isDisplayed(errorMessage);
    }

    //method to get the text from error message
    public String getErrorMessage() {
        return actionDriver.getText(errorMessage);
    }

    //verify if error message is correct or not
    public boolean verifyErrorMessage(String expectedError) {
        return actionDriver.compareText(errorMessage, expectedError);
    }
}