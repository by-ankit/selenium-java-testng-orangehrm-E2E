package OrangeHRMTest;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utilities.APIUtility;
import utilities.ExtentManager;
import utilities.RetryAnalyzer;

public class ApiTest {

    //@Test(retryAnalyzer = RetryAnalyzer.class)  ----> now this done by the listener class
    @Test
    public void verifyGetUserAPI() {

        SoftAssert softAssert = new SoftAssert();

        //STEP 1 : DEFINING THE API ENDPOINT
        String endPoint = "https://jsonplaceholder.typicode.com/users/1";
        ExtentManager.logStep(" API EndPoint : " + endPoint);

        //STEP 2 : SEND GET REQUEST
        ExtentManager.logStep(" Sending the GET request");
        Response response = APIUtility.sendGetRequest(endPoint);

        ExtentManager.logStep("Actual Status Code : " + response.getStatusCode());

        //STEP 3 : Validate status code
        ExtentManager.logStep("Validating the status code");
        boolean isStatusCodeValid = APIUtility.validateStatusCode(response, 200);
        softAssert.assertTrue(isStatusCodeValid, "Status code is not valid as expected");

        if (isStatusCodeValid) {
            ExtentManager.logStepValidationForAPI("Status code validation is Passed !");
        } else {
            ExtentManager.logFailureAPI("Status code validation Failed !");
        }

        //STEP 4 : validate username(json)
        ExtentManager.logStep("Validating response body for username");
        String userName = APIUtility.getJsonValue(response, "username");
        boolean isUserNameValid = "Bret".equals(userName);
        softAssert.assertTrue(isUserNameValid, "userName is not valid");
        if (isUserNameValid) {
            ExtentManager.logStepValidationForAPI("userName validation is Passed !");
        } else {
            ExtentManager.logFailureAPI("userName validation is Failed !");
        }
        //STEP 4 : validate email(json)
        ExtentManager.logStep("Validating response body for email");
        String userEmail = APIUtility.getJsonValue(response, "email");
        boolean isEmailValid = "Sincere@april.biz".equals(userEmail);
        softAssert.assertTrue(isEmailValid, "userEmail is not valid");
        if (isEmailValid) {
            ExtentManager.logStepValidationForAPI("userEmail validation is Passed !");
        } else {
            ExtentManager.logFailureAPI("userEmail validation is Failed !");
        }
        softAssert.assertAll();
    }
}