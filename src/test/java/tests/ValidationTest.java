package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NotesPage;
import pages.RegisterPage;
import utilities.ConfigReader;

public class ValidationTest extends BaseTest {

    @Test
    public void verifyCreateNoteWithEmptyTitleValidation() {
        LoginPage login = new LoginPage(driver);
        NotesPage notes = new NotesPage(driver);

        login.openLoginPage();
        login.login(
                ConfigReader.getProperty("validEmail"),
                ConfigReader.getProperty("validPassword")
        );

        notes.submitEmptyNote();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/notes/app"),
                "Empty note should not be created"
        );
    }

    @Test
    public void verifyRegisterWithShortPasswordValidation() {
        RegisterPage register = new RegisterPage(driver);

        register.openRegisterPage();
        register.register("testuser" + System.currentTimeMillis() + "@gmail.com", "123", "123");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/register"),
                "Short password should not complete registration"
        );
    }

    @Test
    public void verifyInvalidEmailLoginValidation() {
        LoginPage login = new LoginPage(driver);

        login.openLoginPage();
        login.login(
                ConfigReader.getProperty("invalidEmail"),
                ConfigReader.getProperty("validPassword")
        );

        Assert.assertTrue(login.isErrorDisplayed(), "Invalid email validation not displayed");
    }
}