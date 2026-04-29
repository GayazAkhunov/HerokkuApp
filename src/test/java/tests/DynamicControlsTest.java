package tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static org.testng.Assert.*;

public class DynamicControlsTest extends BaseTest {
    @Test
    public void testDynamicControls() {
        dynamicControlsPage.open();
        dynamicControlsPage.clickRemoveButton();
        SoftAssert softAssert = new SoftAssert();
        String messageText = dynamicControlsPage.getMessageText();
        softAssert.assertEquals(messageText, "It's gone!", "Сообщение после удаления чекбокса некорректно.");
        softAssert.assertFalse(dynamicControlsPage.isCheckboxPresent(), "Чекбокс не был удалён.");
        softAssert.assertTrue(dynamicControlsPage.isInputDisabled(), "Инпут не находится в состоянии disabled.");
        dynamicControlsPage.clickEnableButton();
        messageText = dynamicControlsPage.getMessageText();
        softAssert.assertEquals(messageText, "It's enabled!", "Сообщение после включения инпута некорректно.");
        softAssert.assertTrue(dynamicControlsPage.isInputEnabled(), "Инпут не был включён.");
        softAssert.assertAll();
    }
}