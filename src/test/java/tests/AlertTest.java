package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void verifyJsAlertAccept() {
        AlertPage alert = new AlertPage(driver);

        try {
            alert.openAlertPage();
            alert.acceptJsAlert();

            Assert.assertTrue(alert.getResultText().contains("OK"),
                    "JS Alert accept message not displayed");

        } catch (Exception e) {
            Assert.fail("JS Alert test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyJsConfirmDismiss() {
        AlertPage alert = new AlertPage(driver);

        try {
            alert.openAlertPage();
            alert.dismissJsConfirm();

            Assert.assertTrue(alert.getResultText().contains("Cancel"),
                    "JS Confirm cancel message not displayed");

        } catch (Exception e) {
            Assert.fail("JS Confirm test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyJsPromptAccept() {
        AlertPage alert = new AlertPage(driver);

        try {
            alert.openAlertPage();
            alert.enterPromptText("Ragavi");

            Assert.assertTrue(alert.getResultText().contains("Ragavi"),
                    "Prompt entered text not displayed");

        } catch (Exception e) {
            Assert.fail("JS Prompt test failed: " + e.getMessage());
        }
    }
}