package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertPage extends BasePage {

    private By jsAlertButton = By.xpath("//button[normalize-space()='Js Alert']");
    private By jsConfirmButton = By.xpath("//button[normalize-space()='Js Confirm']");
    private By jsPromptButton = By.xpath("//button[normalize-space()='Js Prompt']");
    private By resultText = By.id("dialog-response");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertPage() {
        driver.get("https://practice.expandtesting.com/js-dialogs");
    }

    public void acceptJsAlert() {
        click(jsAlertButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    public void dismissJsConfirm() {
        click(jsConfirmButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
    }

    public void enterPromptText(String text) {
        click(jsPromptButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(text);
        alert.accept();
    }

    public String getResultText() {
        return getText(resultText);
    }
}