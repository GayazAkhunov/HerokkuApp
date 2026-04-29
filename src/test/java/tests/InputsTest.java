package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class InputsTest {

    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void openPage() {
        driver.get("http://the-internet.herokuapp.com/inputs");
    }

    @Test(description = "Проверка увеличения значения стрелкой вверх")
    public void testArrowUpIncreasesValue() {
        WebElement input = driver.findElement(By.tagName("input"));
        String initialValue = input.getAttribute("value");
        int startValue = initialValue.isEmpty() ? 0 : Integer.parseInt(initialValue);

        input.sendKeys(Keys.ARROW_UP);

        String newValue = input.getAttribute("value");
        int actualValue = newValue.isEmpty() ? 0 : Integer.parseInt(newValue);

        Assert.assertEquals(actualValue, startValue + 1,
                "Значение должно увеличиться на 1 после нажатия стрелки вверх");
    }

    @Test(description = "Проверка уменьшения значения стрелкой вниз")
    public void testArrowDownDecreasesValue() {
        WebElement input = driver.findElement(By.tagName("input"));
        String initialValue = input.getAttribute("value");
        int startValue = initialValue.isEmpty() ? 0 : Integer.parseInt(initialValue);

        input.sendKeys(Keys.ARROW_DOWN);

        String newValue = input.getAttribute("value");
        int actualValue = newValue.isEmpty() ? 0 : Integer.parseInt(newValue);

        Assert.assertEquals(actualValue, startValue - 1,
                "Значение должно уменьшиться на 1 после нажатия стрелки вниз");
    }

    @Test(description = "Проверка ввода нецифровых символов")
    public void testNonNumericInputIsRejected() {
        WebElement input = driver.findElement(By.tagName("input"));
        String initialValue = input.getAttribute("value");

        input.sendKeys("abc");

        String newValue = input.getAttribute("value");

        Assert.assertEquals(newValue, initialValue,
                "Ввод нецифровых символов не должен изменять значение поля");
    }

    @Test(description = "Проверка ввода цифр с последующим изменением стрелками")
    public void testNumericInputAndArrowUp() {
        WebElement input = driver.findElement(By.tagName("input"));

        input.clear();
        input.sendKeys("42");

        for (int i = 0; i < 3; i++) {
            input.sendKeys(Keys.ARROW_UP);
        }

        String newValue = input.getAttribute("value");

        Assert.assertEquals(Integer.parseInt(newValue), 45,
                "После ввода 42 и трёх нажатий стрелки вверх должно быть 45");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}