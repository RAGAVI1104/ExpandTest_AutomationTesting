package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NotesPage extends BasePage {

    private By addNoteButton = By.xpath("//button[contains(text(),'Add Note')]");
    private By titleInput = By.id("title");
    private By descriptionInput = By.id("description");
    private By categoryDropdown = By.id("category");
    private By saveButton = By.xpath("//button[contains(text(),'Create') or contains(text(),'Save')]");
    private By editButton = By.xpath("(//button[contains(text(),'Edit')])[1]");
    private By deleteButton = By.xpath("(//button[contains(text(),'Delete')])[1]");
    private By confirmDeleteButton = By.xpath("//button[contains(text(),'Delete')]");
    private By searchInput = By.xpath("//input[contains(@placeholder,'Search')]");
    private By validationMessage = By.cssSelector(".invalid-feedback, .alert-danger");

    public NotesPage(WebDriver driver) {
        super(driver);
    }

    public void createNote(String title, String description, String category) {
        click(addNoteButton);
        type(titleInput, title);
        type(descriptionInput, description);

        click(categoryDropdown);
        click(By.xpath("//option[contains(text(),'" + category + "')]"));

        click(saveButton);
    }

    public boolean isNoteDisplayed(String title) {
        return isDisplayed(By.xpath("//*[contains(text(),'" + title + "')]"));
    }

    public void editFirstNote(String newTitle, String newDescription) {
        click(editButton);
        type(titleInput, newTitle);
        type(descriptionInput, newDescription);
        click(saveButton);
    }

    public void deleteFirstNote() {
        click(deleteButton);
        click(confirmDeleteButton);
    }

    public void searchNote(String title) {
        type(searchInput, title);
    }


    public boolean isValidationMessageDisplayed() {
        return isDisplayed(validationMessage);
    }

    public boolean isNotesListDisplayed() {
        return isDisplayed(addNoteButton);
    }
    public void submitEmptyNote() {
        click(addNoteButton);
        click(saveButton);
    }
}