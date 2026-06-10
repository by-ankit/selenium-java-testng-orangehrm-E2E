package listeners;

import base.BaseClass;
import org.testng.IAnnotationTransformer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.ITestAnnotation;
import utilities.ExtentManager;
import utilities.RetryAnalyzer;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class TestListener implements ITestListener, IAnnotationTransformer {
    @Override
    public void transform(ITestAnnotation annotation, Class testClass, Constructor testConstructor, Method testMethod) {
        annotation.setRetryAnalyzer(RetryAnalyzer.class);
    }

    //trigger when a test starts
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        //start logging in Extent reports
        ExtentManager.startTest(testName);
        ExtentManager.logStep("Test started : " + testName + " @ExtentManagerMessage");
    }

    //Triggered when a test succeeds
    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        if (!result.getTestClass().getName().toLowerCase().contains("api")) {
            ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Test passed successfully ", "Test End : " + testName + " - Test Passed @ExtentManagerMessage");
        } else {
            ExtentManager.logStepValidationForAPI("Test End : " + testName + " - Test Passed @ExtentManagerMessage");
        }
    }

    //Triggered when a test fail
    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String failureMessage = result.getThrowable().getMessage();
        ExtentManager.logStep(failureMessage);
        if (!result.getTestClass().getName().toLowerCase().contains("api")) {
            ExtentManager.logFailure(BaseClass.getDriver(), "Test failed ", "Test End : " + testName + " - Test Failed @ExtentManagerMessage");
        } else {
            ExtentManager.logFailureAPI("Test End : " + testName + "- Test Failed @ExtentManagerMessage");
        }
    }

    //Triggered when a test skip
    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentManager.logSkip("Test skipped : " + testName);
    }

    @Override
    public void onStart(ITestContext context) {
        //Initialize the extent reports
        ExtentManager.getReporter();
    }

    @Override
    public void onFinish(ITestContext context) {
        //Flushing the extent reports
        ExtentManager.endTest();
    }
}