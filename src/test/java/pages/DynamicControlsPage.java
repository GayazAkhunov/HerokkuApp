package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {
    public final String BASE_URL = "https://the-internet.herokuapp.com";
    private final By checkbox = By.cssSelector("#checkbox");
    private final By removeButton = By.cssSelector("#checkbox-example > button");
    private final By message = By.id("message");
    private final By inputField = By.cssSelector("#input-example > input");
    private final By enableButton = By.cssSelector("#input-example > button");
    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/dynamic_controls");
    }

    public void clickRemoveButton() {
        driver.findElement(removeButton).click();
    }

    public String getMessageText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(message)).getText();
    }

    public boolean isCheckboxPresent() {
        return !driver.findElements(checkbox).isEmpty();
    }

    public boolean isInputDisabled() {
        return driver.findElement(inputField).getAttribute("disabled") != null;
    }

    public void clickEnableButton() {
        driver.findElement(enableButton).click();
    }

    public boolean isInputEnabled() {
        return driver.findElement(inputField).getAttribute("disabled") == null;
    }
}