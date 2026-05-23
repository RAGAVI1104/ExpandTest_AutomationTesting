package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class FormPage extends BasePage {

    private By inputNumber = By.xpath("//input[@type='number']");
    private By dropdown = By.id("dropdown");
    private By checkbox1 = By.xpath("(//input[@type='checkbox'])[1]");
    private By blueRadio = By.id("blue");
    private By redRadio = By.id("red");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void openInputsPage() {
        driver.get("https://practice.expandtesting.com/inputs");
    }

    public void openDropdownPage() {
        driver.get("https://practice.expandtesting.com/dropdown");
    }

    public void openCheckboxPage() {
        driver.get("https://practice.expandtesting.com/checkboxes");
    }

    public void openRadioButtonPage() {
        driver.get("https://practice.expandtesting.com/radio-buttons");
    }

    public void enterNumber(String number) {
        type(inputNumber, number);
    }

    public String getEnteredNumber() {
        return waitForElement(inputNumber).getAttribute("value");
    }

    public void selectDropdownByVisibleText(String text) {
        Select select = new Select(waitForElement(dropdown));
        select.selectByVisibleText(text);
    }

    public String getSelectedDropdownText() {
        Select select = new Select(waitForElement(dropdown));
        return select.getFirstSelectedOption().getText();
    }

    public void checkFirstCheckbox() {
        if (!waitForElement(checkbox1).isSelected()) {
            click(checkbox1);
        }
    }

    public void uncheckFirstCheckbox() {
        if (waitForElement(checkbox1).isSelected()) {
            click(checkbox1);
        }
    }

    public boolean isFirstCheckboxSelected() {
        return waitForElement(checkbox1).isSelected();
    }

    public void selectBlueRadio() {
        click(blueRadio);
    }

    public void selectRedRadio() {
        click(redRadio);
    }

    public boolean isBlueRadioSelected() {
        return waitForElement(blueRadio).isSelected();
    }

    public boolean isRedRadioSelected() {
        return waitForElement(redRadio).isSelected();
    }
}