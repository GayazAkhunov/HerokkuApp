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
import java.util.HashMap;

public class TyposTest {

    private final String URL = "https://the-internet.herokuapp.com/typos";
    private final String CORRECT_TEXT = "Sometimes you'll see a typo, other times you won't.";
    private WebDriver driver;

    @BeforeTest
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        HashMap<String, Object> chromePrefs = new HashMap<>();
        chromePrefs.put("credentials_enable_service", false);
        chromePrefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", chromePrefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-infobars");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @Test
    public void testTypos() {
        driver.get(URL);

        By paragraphLocator = By.cssSelector(".example > p:nth-last-child(1)");

        while (true) {
            WebElement paragraph = driver.findElement(paragraphLocator);
            String paragraphText = paragraph.getText();

            if (paragraphText.equals(CORRECT_TEXT)) {
                break;
            } else {
                driver.navigate().refresh();
            }
        }

        WebElement paragraph = driver.findElement(By.cssSelector(".example > p:nth-last-child(1)"));
        System.out.println("Последняя строка для сравнения: " + paragraph.getText());
        Assert.assertEquals(paragraph.getText(), CORRECT_TEXT,
                "Текст параграфа не соответствует ожидаемому!");
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}