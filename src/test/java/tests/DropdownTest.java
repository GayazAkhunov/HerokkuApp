package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DropdownTest {

    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/dropdown");
    }

    @Test
    public void testDropdownOptionsContent() {
        WebElement dropdownElement = driver.findElement(By.id("dropdown"));
        Select dropdown = new Select(dropdownElement);

        java.util.List<WebElement> options = dropdown.getOptions();
        java.util.List<String> optionTexts = new java.util.ArrayList<>();
        for (WebElement option : options) {
            optionTexts.add(option.getText());
        }

        Assert.assertTrue(optionTexts.contains("Option 1"), "В списке нет варианта 'Option 1'");
        Assert.assertTrue(optionTexts.contains("Option 2"), "В списке нет варианта 'Option 2'");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}