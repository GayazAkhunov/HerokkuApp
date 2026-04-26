package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramesPage extends BasePage {
    private final By iFrameLocator = By.id("mce_0_ifr");
    private final By paragraphInsideIFrame = By.xpath("//p[contains(text(), 'Your content')]");
    public FramesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/iframe");
    }

    public void switchToIFrame() {
        driver.switchTo().frame(driver.findElement(iFrameLocator));
    }

    public String getParagraphText() {
        return driver.findElement(paragraphInsideIFrame).getText();
    }

}