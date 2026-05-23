package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @Test
    public void verifyInputFieldAcceptsValue() {
        FormPage form = new FormPage(driver);

        try {
            form.openInputsPage();
            form.enterNumber("12345");

            Assert.assertEquals(form.getEnteredNumber(), "12345");

        } catch (Exception e) {
            Assert.fail("Input field test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyDropdownSelection() {
        FormPage form = new FormPage(driver);

        try {
            form.openDropdownPage();
            form.selectDropdownByVisibleText("Option 1");

            Assert.assertEquals(form.getSelectedDropdownText(), "Option 1");

        } catch (Exception e) {
            Assert.fail("Dropdown test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyCheckboxCheckAndUncheck() {
        FormPage form = new FormPage(driver);

        try {
            form.openCheckboxPage();

            form.checkFirstCheckbox();
            Assert.assertTrue(form.isFirstCheckboxSelected(), "Checkbox was not checked");

            form.uncheckFirstCheckbox();
            Assert.assertFalse(form.isFirstCheckboxSelected(), "Checkbox was not unchecked");

        } catch (Exception e) {
            Assert.fail("Checkbox test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyRadioButtonSelection() {
        FormPage form = new FormPage(driver);

        try {
            form.openRadioButtonPage();

            form.selectBlueRadio();
            Assert.assertTrue(form.isBlueRadioSelected(), "Blue radio button not selected");

            form.selectRedRadio();
            Assert.assertTrue(form.isRedRadioSelected(), "Red radio button not selected");
            Assert.assertFalse(form.isBlueRadioSelected(), "Blue radio should be unselected");

        } catch (Exception e) {
            Assert.fail("Radio button test failed: " + e.getMessage());
        }
    }
}