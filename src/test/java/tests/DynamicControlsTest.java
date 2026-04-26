package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class DynamicControlsTest extends BaseTest {
    @Test
    public void testDynamicControls() {

        dynamicControlsPage.open();
        dynamicControlsPage.clickRemoveButton();
        String messageText = dynamicControlsPage.getMessageText();
        assertEquals(messageText, "It's gone!", "Сообщение после удаления чекбокса некорректно.");
        assertFalse(dynamicControlsPage.isCheckboxPresent(), "Чекбокс не был удалён.");
        assertTrue(dynamicControlsPage.isInputDisabled(), "Инпут не находится в состоянии disabled.");
        dynamicControlsPage.clickEnableButton();
        messageText = dynamicControlsPage.getMessageText();
        assertEquals(messageText, "It's enabled!", "Сообщение после включения инпута некорректно.");
        assertTrue(dynamicControlsPage.isInputEnabled(), "Инпут не был включён.");
    }
}