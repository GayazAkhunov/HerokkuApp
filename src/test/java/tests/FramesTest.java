package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FramesTest extends BaseTest {
    @Test
    public void checkContent() {
        framesPage.open();
        framesPage.switchToIFrame();

        String actualText = framesPage.getParagraphText();
        String expectedText = "Your content goes here.";

        assertEquals(actualText, expectedText,
                "Текст внутри параграфа не соответствует ожидаемому.");
    }
}