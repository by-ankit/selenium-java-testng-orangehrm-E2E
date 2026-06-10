package OrangeHRMTest;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utilities.DataProviders;
import utilities.ExtentManager;

public class HomePageTest extends BaseClass {

    private HomePage homePage;
    private LoginPage loginPage;

    @BeforeMethod
    public void setupPages() {
        homePage = new HomePage(getDriver());
        loginPage = new LoginPage(getDriver());
    }

    @Test(dataProvider = "trueLoginData", dataProviderClass = DataProviders.class)
    public void verifyOrangeHrmLogo(String username, String password) {
        //  ExtentManager.startTest("Checking HomePage logo is visible or not. @HomePageTest");  ----> this is now triggering by itestlistener
        loginPage.login(username, password);
        Assert.assertTrue(homePage.verifyOrangeHrmLogo(), "HomePage logo is not visible. ");
    }
}