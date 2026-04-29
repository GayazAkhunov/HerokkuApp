package tests;


import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ContextMenuTest extends BaseTest {
    @Test
    public void addRightClick() {
        contextMenuPage.open();
        contextMenuPage.rightClickOnHotSpot();
        assertEquals(contextMenuPage.getAlertText(), "You selected a context menu", "Текст алерта не совпадает с ожидаемым.");
        contextMenuPage.acceptAlert();
    }
}