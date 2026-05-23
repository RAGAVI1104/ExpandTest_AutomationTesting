package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("[data-testid='login-submit']");

    private By logoutButton = By.xpath("//button[contains(text(),'Logout')] | //a[contains(text(),'Logout')]");
    private By errorMessage = By.cssSelector(".alert-danger, .invalid-feedback");
    private By notesPageText = By.xpath("//*[contains(text(),'My Notes') or contains(text(),'Add Note')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        driver.get("https://practice.expandtesting.com/notes/app/login");
    }

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
    }

    public void logout() {
        click(logoutButton);
    }

    public boolean isLoginSuccessful() {
        return isDisplayed(notesPageText);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("/login")
                || driver.getCurrentUrl().contains("/notes/app")
                || isDisplayed(loginButton);
    }
}