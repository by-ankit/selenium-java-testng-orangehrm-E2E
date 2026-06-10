package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static HashMap<Long, WebDriver> map = new HashMap<>();

    //initialize the extentreports
    public synchronized static ExtentReports getReporter() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/src/test/resources/ExtentReport/itsextentreport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Automation Test Report --> ");
            spark.config().setDocumentTitle("OrangeHRM Report --> ");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);

            //Adding system information
            extent.setSystemInfo("Operating System ", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version ", System.getProperty("java.version"));
            extent.setSystemInfo("User Name ", System.getProperty("user.name"));
        }
        return extent;
    }

    //start the text
    public synchronized static ExtentTest startTest(String testName) {
        ExtentTest extentTest = getReporter().createTest(testName);
        test.set(extentTest);
        return extentTest;
    }

    //end a test
    public static void endTest() {
        getReporter().flush();
    }

    //get current threads test
    public static ExtentTest getTest() {
        return test.get();
    }

    //method to get the name of the current test
    public static String getTestName() {
        ExtentTest currentTest = getTest();
        if (currentTest != null) {
            return currentTest.getModel().getName();
        } else {
            return "No test is currently active for this thread ";
        }
    }

    public static void logStep(String logMessage) {
        if (getTest() != null) {
            getTest().info(logMessage);
        } else {
            System.out.println(logMessage);
        }
    }

    public static void logSkip(String logMessage) {
        String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
        getTest().skip(colorMessage);
    }

    public static void logFailure(WebDriver driver, String logMessage, String screenShotMessage) {
        if (getTest() != null) {
            String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
            getTest().fail(colorMessage);
            attachScreenshot(driver, screenShotMessage);
        } else {
            System.out.println("extent failed " + logMessage);
        }
    }

    //take a screenshot with date and time in the file
    public synchronized static String takeScreenshot(WebDriver driver, String screenshotName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File fs = ts.getScreenshotAs(OutputType.FILE);

        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

        //saving the screenshot into the file
        String destinationPath = System.getProperty("user.dir") + "/src/test/resources/screenshots/" + screenshotName + "_" + timeStamp + ".png";
        File finalPath = new File(destinationPath);
        try {
            FileUtils.copyFile(fs, finalPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        //convert screenshot to BASEX64 for embedding in the report
        String base64Format = convertToBase64Format(fs);
        return base64Format;
    }

    //convert screenshot to base64 format
    public synchronized static String convertToBase64Format(File screenshotFile) {
        String base64format = "";
        //reading the file content into a byte array
        try {
            byte[] fileContent = FileUtils.readFileToByteArray(screenshotFile);
            base64format = Base64.getEncoder().encodeToString(fileContent);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return base64format;
    }

    //Attach screenshot to report using Base64
    public synchronized static void attachScreenshot(WebDriver driver, String message) {
        try {
            String screenShotBase64 = takeScreenshot(driver, getTestName());
            getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(screenShotBase64).build());
        } catch (Exception e) {
            getTest().fail("Failed to attach the screenshot. " + message);
            e.printStackTrace();
        }
    }

    public static void logStepWithScreenshot(WebDriver driver, String logMessage, String screenShotMessage) {
        getTest().pass(logMessage);
        attachScreenshot(driver, screenShotMessage);
    }

    //Register WebDriver for current Thread
    public static void registerDriver(WebDriver driver) {
        map.put(Thread.currentThread().getId(), driver);
    }

    // Log a failure for API
    public static void logFailureAPI(String logMessage) {
        if (getTest() != null) {
            String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
            getTest().fail(colorMessage);
        }

    }

    // Log step validation for API
    public static void logStepValidationForAPI(String logMessage) {
        if(getTest() !=null) {
            String colorMessage = String.format("<span style='color:red;'>%s</span>", logMessage);
            getTest().pass(logMessage);
        }

    }
}