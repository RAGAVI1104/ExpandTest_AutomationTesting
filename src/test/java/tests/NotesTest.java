package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.NotesPage;
import utilities.ConfigReader;

public class NotesTest extends BaseTest {

    @BeforeMethod
    public void loginToNotesApp() {
        LoginPage login = new LoginPage(driver);
        login.openLoginPage();
        login.login(
                ConfigReader.getProperty("validEmail"),
                ConfigReader.getProperty("validPassword")
        );
    }

    @Test
    public void verifyCreateNewNote() {
        NotesPage notes = new NotesPage(driver);

        try {
            String title = "Automation Note";
            notes.createNote(title, "This note is created using Selenium", "Home");

            Assert.assertTrue(notes.isNoteDisplayed(title), "Created note is not displayed");

        } catch (Exception e) {
            Assert.fail("Create note test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyEditExistingNote() {
        NotesPage notes = new NotesPage(driver);

        try {
            String updatedTitle = "Updated Automation Note";

            notes.createNote("Old Note", "Old Description", "Work");
            notes.editFirstNote(updatedTitle, "Updated Description");

            Assert.assertTrue(notes.isNoteDisplayed(updatedTitle), "Updated note is not displayed");

        } catch (Exception e) {
            Assert.fail("Edit note test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDeleteNote() {
        NotesPage notes = new NotesPage(driver);

        try {
            String title = "Delete Note";

            notes.createNote(title, "This note will be deleted", "Personal");
            Assert.assertTrue(notes.isNoteDisplayed(title), "Note was not created");

            notes.deleteFirstNote();

            notes.searchNote(title);
            Assert.assertFalse(notes.isNoteDisplayed(title), "Deleted note is still displayed");

        } catch (Exception e) {
            Assert.fail("Delete note test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyFilterNoteByCategory() {
        NotesPage notes = new NotesPage(driver);

        try {
            notes.createNote("Work Category Note", "Filtering note", "Work");

            Assert.assertTrue(notes.isNotesListDisplayed(), "Notes list is not displayed");

        } catch (Exception e) {
            Assert.fail("Filter note test failed: " + e.getMessage());
        }
    }
}