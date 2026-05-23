package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {
                        ConfigReader.getProperty("validEmail"),
                        ConfigReader.getProperty("validPassword"),
                        true
                },
                {
                        ConfigReader.getProperty("validEmail"),
                        ConfigReader.getProperty("wrongPassword"),
                        false
                }
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithValidAndInvalidCredentials(String email, String password, boolean expectedResult) {
        LoginPage login = new LoginPage(driver);

        try {
            login.openLoginPage();
            login.login(email, password);

            if (expectedResult) {
                Assert.assertTrue(login.isLoginSuccessful(), "Valid login failed");
            } else {
                Assert.assertTrue(login.isErrorDisplayed(), "Error message not displayed for invalid login");
            }

        } catch (Exception e) {
            Assert.fail("Login test failed due to exception: " + e.getMessage());
        }
    }

    @Test
    public void verifyLogoutRedirectsToLoginPage() {
        LoginPage login = new LoginPage(driver);

        login.openLoginPage();
        login.login(
                ConfigReader.getProperty("validEmail"),
                ConfigReader.getProperty("validPassword")
        );

        Assert.assertTrue(login.isLoginSuccessful(), "Login was not successful");

        login.logout();

        Assert.assertTrue(
                login.isLoginPageDisplayed(),
                "Logout did not redirect to login page"
        );
    }

    @Test
    public void verifyEmptyLoginFormValidation() {
        LoginPage login = new LoginPage(driver);

        try {
            login.openLoginPage();
            login.login("", "");

            Assert.assertTrue(login.isErrorDisplayed(), "Validation message not displayed");

        } catch (Exception e) {
            Assert.fail("Empty login validation test failed: " + e.getMessage());
        }
    }
}