package actiondriver;

import base.BaseClass;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ExtentManager;
import utilities.LoggerManager;

import java.time.Duration;

public class ActionDriver{
    private WebDriver driver;
    private WebDriverWait wait;
    public static final Logger logger = BaseClass.logger;


    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"))));
        logger.info("ActionDriver instance is created.");
    }

    //Method to check String is empty or not
    private boolean isNotEmpty(String value) {
        return value != null && (!value.isEmpty());
    }

    //Wait for element to be visible
    private void waitForElementToBeVisible(By by) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            logger.info("Element is visible. @logMessage ");
            ExtentManager.logStep("Element is visible. @ExtentManagerMessage ");
        } catch (Exception e) {
            logger.error("Element is not visible. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Element is not visible. @ExtentManagerMessage ", "Element is not visible @screenshot. @ExtentManagerMessage");
        }
    }

    //Wait for element to be clickable
    private void waitForElementToBeClickable(By by) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(by));
            logger.info("Element is clickable. @logMessage ");
            ExtentManager.logStep("Element is clickable. @ExtentManagerMessage ");
        } catch (Exception e) {
            logger.error("Element is not clickable. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Element is not clickable. @ExtentManagerMessage ", "Element is not clickable. @screenshot. @ExtentManagerMessage");
        }
    }

    //Wait for load a page
    public void waitForPageLoad(int timeOutInSec) {
        try {
            wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver).executeScript("return document.readyState").equals("complete"));
            logger.info("Page is loaded successfully. @logMessage ");
            ExtentManager.logStep("Page is loaded successfully. @ExtentManagerMessage ");
        } catch (Exception e) {
            logger.error("Page did not load with in " + timeOutInSec + " seconds. Exception : " + e.getMessage() + "@logMessage");
            ExtentManager.logFailure(BaseClass.getDriver(), "Page did not load with in given time. @ExtentManagerMessage ", "Page did not load with in given time. @screenshot. @ExtentManagerMessage");
        }
    }

    //Method to check if an element is displayed
    public boolean isDisplayed(By by) {
        try {
            waitForElementToBeVisible(by);
            boolean isDisplayed = driver.findElement(by).isDisplayed();
            if (isDisplayed) {
                logger.info("Element is displayed. @logMessage " + getElementDescription(by));
                ExtentManager.logStep("Element is displayed. @ExtentManagerMessage ");
                return isDisplayed;
            } else {
                logger.error("Element is not display. @logMessage ");
                ExtentManager.logFailure(BaseClass.getDriver(), "Element is not display. @ExtentManagerMessage ", "Element is not display @screenshot. @ExtentManagerMessage");
                return isDisplayed;
            }
        } catch (Exception e) {
            logger.error("Element is not display. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Element is not display. @ExtentManagerMessage ", "Element is not display @screenshot. @ExtentManagerMessage");
            return false;
        }
    }

    //Scroll to an element
    public void scrollToElement(By by) {
        try {
            applyBorder(by,"green");
            JavascriptExecutor js = (JavascriptExecutor) driver;
            WebElement element = driver.findElement(by);
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            logger.info("Page scrolled. @logMessage ");
            ExtentManager.logStep("Page scrolled. @ExtentManagerMessage ");
        } catch (Exception e) {
            applyBorder(by,"red");
            logger.error("Page is not scroll. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Page is not scroll. @ExtentManagerMessage ", "Element is not scroll. @screenshot @ExtentManagerMessage");
        }
    }

    //Method to click an element
    public void click(By by) {
        String elementDescription = getElementDescription(by);
        try {
            waitForElementToBeClickable(by);
            applyBorder(by,"green");
            driver.findElement(by).click();
            logger.info("Clicked on an element successfully --> " + elementDescription + " @logMessage ");
            ExtentManager.logStep("Clicked on an element successfully. @ExtentManagerMessage " + elementDescription);
        } catch (Exception e) {
            applyBorder(by,"red");
            logger.error("Unable to click an element. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Unable to click an element. @ExtentManagerMessage ", "Unable to click an element. @screenshot @ExtentManagerMessage");
        }
    }

    //Method to enter text into an input field(SendKeys)
    public void enterText(By by, String value) {
        try {
            waitForElementToBeVisible(by);
            applyBorder(by,"green");
            driver.findElement(by).clear();
            driver.findElement(by).sendKeys(value);
            logger.info("First clear then filled the text @logMessage ");
            ExtentManager.logStep("First clear then filled the text. @ExtentManagerMessage ");
        } catch (Exception e) {
            applyBorder(by,"red");
            logger.error("Unable to enter the text. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Unable to enter the text. @ExtentManagerMessage ", "Unable to enter the text. @screenshot @ExtentManagerMessage");
        }
    }

    //Method to get text from an input filed
    public String getText(By by) {
        try {
            waitForElementToBeVisible(by);
            applyBorder(by,"green");
            logger.info("Extracting the text. @logMessage");
            ExtentManager.logStep("Extracting the text. @ExtentManagerMessage");
            return driver.findElement(by).getText();

        } catch (Exception e) {
            applyBorder(by,"red");
            logger.error("Unable to extract the text. " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Unable to extract the text. @ExtentManagerMessage ", "Unable to extract the text, @screenshot @ExtentManagerMessage");
            return "";
        }
    }

    //Method to compare Two text
    public boolean compareText(By by, String expectedText) {
        try {
            waitForElementToBeVisible(by);
            String actualText = driver.findElement(by).getText();
            if (expectedText.equals(actualText)) {
                applyBorder(by,"green");
                logger.info("Both texts are matching assertion passed. @logMessage " + actualText + " equals " + expectedText);
                ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Comparing text. @ExtentManagerMessage ", "Comparing text. @ExtentManagerMessage " + actualText + " equals " + expectedText);
                return true;
            } else {
                applyBorder(by,"red");
                logger.error("Both texts are not matching. @logMessage " + actualText + " equals " + expectedText);
                ExtentManager.logFailure(BaseClass.getDriver(), "Comparing text failed. @ExtentManagerMessage ", "Comparing text. @ExtentManagerMessage " + actualText + " equals " + expectedText);
                return false;
            }
        } catch (Exception e) {
            applyBorder(by,"red");
            logger.error("Unable to compare the text. @logMessage  " + e.getMessage());
        }
        return false;
    }

    //Method to get description of an element using By locator
    public String getElementDescription(By locator) {
        if (driver == null) {
            return "Driver is null";
        }
        if (locator == null) {
            return "Locator is null";
        }
        try {
            //finding the element using locator
            WebElement element = driver.findElement(locator);

            //getting element attribute
            String name = element.getDomAttribute("name");
            String id = element.getDomAttribute("id");
            String text = element.getText();
            String className = element.getDomAttribute("class");
            String placeholder = element.getDomAttribute("placeholder");

            //returning the description based on the attribute
            if (isNotEmpty(name)) {
                return "Element with name : " + name;
            } else if (isNotEmpty(id)) {
                return "Element with id : " + id;
            } else if (isNotEmpty(text)) {
                return "Element with text : " + text;
            } else if (isNotEmpty(className)) {
                return "Element with className : " + className;
            } else if (isNotEmpty(placeholder)) {
                return "Element with placeholder : " + placeholder;
            }
        } catch (Exception e) {
            logger.error("Unable to get the description of an element. @logMessage " + e.getMessage());
            ExtentManager.logFailure(BaseClass.getDriver(), "Unable to get the description of an element. @ExtentManagerMessage ", "Unable to get the description of an element. @ExtentManagerMessage");
        }
        return "Unable to get the description of an element.";
    }

    //Utility method to border an element
    public void applyBorder(By by,String color) {
        try {
            WebElement element =  driver.findElement(by);
            String script = "arguments[0].style.border='3px solid "+color+"'";
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript(script,element);
            logger.info("Applied the border with color "+color+ " to element : "+getElementDescription(by));
        } catch (Exception e) {
            logger.warn("Failed to apply the border to an element : "+getElementDescription(by));
        }
    }

}