package OrangeHRMTest;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.LoginPage;
import utilities.DataProviders;
import utilities.ExtentManager;

public class LoginPageTest extends BaseClass {
    private LoginPage loginPage;
    private HomePage homePage;
    SoftAssert softAssert = getSoftAssert();

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(getDriver());
        homePage = new HomePage(getDriver());

    }

    @Test(dataProvider = "trueLoginData", dataProviderClass = DataProviders.class)
    public void verifyValidLoginText(String username, String password) {
        //  ExtentManager.startTest("Verifying with valid login test. @LoginPageTest @ExtentManagerMessage");  ----> this is now triggering by itestlistener
        ExtentManager.logStep("Entering username and password for valid login @ExtentManagerMessage");
        loginPage.login(username, password);
        Assert.assertTrue(homePage.isAdminTabIsVisible(), "Admin tab should be visible after login.");
        homePage.logout();
        ExtentManager.logStep("Logout successfully with valid login test. @ExtentManagerMessage");
        staticWait(3);
    }

    @Test(dataProvider = "falseLoginData", dataProviderClass = DataProviders.class)
    public void invalidLoginTest(String username, String password) {
        //ExtentManager.startTest("Verifying with invalid login test. @LoginPageTest @ExtentManagerMessage");  ----> this is now triggering by itestlistener
        ExtentManager.logStep("Verifying with invalid login test. @LoginPageTest @ExtentManagerMessage");
        loginPage.login(username, password);
        String expectedErrorMessage = "Invalid credentials";
        softAssert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMessage), "Test Failed : 'INVALID CREDENTIALS' ");
        ExtentManager.logStep("Logging unsuccessfully with invalid login test. @LoginPageTest @ExtentManagerMessage");
        softAssert.assertAll();

    }
}