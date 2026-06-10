package base;

import actiondriver.ActionDriver;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;
import utilities.ExtentManager;
import utilities.LoggerManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public class BaseClass {

    protected static Properties prop;
    // protected static WebDriver driver;
    // private static ActionDriver actionDriver;

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
    protected  ThreadLocal<SoftAssert> softAssert= ThreadLocal.withInitial(SoftAssert::new);

    public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

    @BeforeSuite
    public void loadConfig() throws IOException {
        prop = new Properties();
        FileInputStream fileInput = new FileInputStream(System.getProperty("user.dir")+"/src/main/resources/config.properties");
        prop.load(fileInput);
        logger.info("Config.prop file is loaded successfully. @logMessage ");

        //starting the extent report
        // ExtentManager.getReporter();  ----> this is now triggering by itestlistener
    }

    @BeforeMethod
    public synchronized void setUp()  {
        System.out.println("Setting up browser for the test " + this.getClass().getSimpleName());
        launchBrowser();
        configureBrowser();
        staticWait(3);
        logger.info("WebDriver is initializing and browser is maximize successfully. @logMessage ");

        //initialize the actionDriver only one
//        if (actionDriver == null) {
//            actionDriver = new ActionDriver(driver);
//            logger.info("ActionDriver instance is created." +Thread.currentThread().getId());
//        }

        //initialize ActionDriver for the current thread
        actionDriver.set(new ActionDriver(getDriver()));
        logger.info("ActionDriver instance is created for the current thread. @logMessage " + Thread.currentThread().getId());
    }

    private synchronized void launchBrowser() {
        //initializing the browser
        String browser = prop.getProperty("browser");
        if (browser.equalsIgnoreCase("chrome")) {
            // driver = new ChromeDriver();
            driver.set(new ChromeDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("ChromeDriver instance is created successfully. @logMessage");
        } else if (browser.equalsIgnoreCase("firefox")) {
            //  driver = new FirefoxDriver();
            driver.set(new FirefoxDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("FirefoxDriver instance is created successfully. @logMessage");
        } else if (browser.equalsIgnoreCase("edge")) {
            //   driver = new EdgeDriver();
            driver.set(new EdgeDriver());
            ExtentManager.registerDriver(getDriver());
            logger.info("EdgeDriver instance is created successfully. @logMessage");
        } else {
            throw new IllegalArgumentException("Browser not supported. " + browser);
        }
    }

    private synchronized void configureBrowser() {
        //implicit wait
        int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        //maximize the browser
        getDriver().manage().window().maximize();

        //navigate to the url
        try {
            String url = prop.getProperty("url");
            getDriver().get(url);
        } catch (Exception e) {
            throw new RuntimeException();
        }
    }

    //driver getter method
//    public WebDriver getdriver() {
//        return driver;
//    }
//
//    //driver setter method
//    public void setDriver( WebDriver driver) {
//        this.driver = driver;
//
//    }

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            System.out.println("WebDriver is not initialized");
            throw new IllegalStateException("WebDriver is not initialized");
        }
        return driver.get();
    }

    public static ActionDriver getActionDriver() {
        if (actionDriver.get() == null) {
            System.out.println("ActionDriver is not initialized");
            throw new IllegalStateException("ActionDriver is not initialized");
        }
        return actionDriver.get();
    }

    //prop getter method
    public static Properties getProp() {
        return prop;
    }


    //Static wait for pause
    public void staticWait(int seconds) {
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
    }

    public SoftAssert getSoftAssert() {
        return softAssert.get();
    }

    //closing or quiting the browser
    @AfterMethod
    public synchronized void tearDown() {
        try {
            if (getDriver() != null) {
                getDriver().quit();
            }
        } catch (Exception e) {
            System.out.println("Unable to quit the browser. " + e.getMessage());
        }
        logger.info("WebDriver instance is closed successfully. @logMessage");
        driver.remove();
        actionDriver.remove();
        // ExtentManager.endTest();  ----> this is now triggering by itestlistener

        //driver = null;
        //actionDriver = null;
    }
}