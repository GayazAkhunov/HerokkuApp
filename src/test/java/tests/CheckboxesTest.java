package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class CheckboxesTest {

    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testCheckboxes() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        By checkboxLocator = By.cssSelector("[type=checkbox]");

        List<WebElement> checkboxes = driver.findElements(checkboxLocator);

        Assert.assertFalse(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть не отмечен");

        checkboxes.get(0).click();
        Assert.assertTrue(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть отмечен");
        Assert.assertTrue(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть отмечен");
        checkboxes.get(1).click();
        Assert.assertFalse(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть не отмечен");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}