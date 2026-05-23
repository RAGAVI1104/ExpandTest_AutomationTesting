package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");
    private By confirmPasswordInput = By.id("confirmPassword");
    private By registerButton = By.xpath("//button[@type='submit']");
    private By errorMessage = By.cssSelector(".alert-danger, .invalid-feedback");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void openRegisterPage() {
        driver.get("https://practice.expandtesting.com/notes/app/register");
    }

    public void register(String email, String password, String confirmPassword) {
        type(emailInput, email);
        type(passwordInput, password);
        type(confirmPasswordInput, confirmPassword);
        click(registerButton);
    }

    public boolean isValidationDisplayed() {
        return isDisplayed(errorMessage);
    }
}