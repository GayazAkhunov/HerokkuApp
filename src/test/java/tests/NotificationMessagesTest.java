package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class NotificationMessagesTest {

    private final By notificationLocator = By.id("flash");
    private final By buttonLocator = By.cssSelector("a[href*='notification_message']");
    private final String SUCCESS_KEYWORD = "successful";
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void waitForSuccessfulNotificationTest() {
        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");
        boolean successFound = false;

        while (!successFound) {
            driver.findElement(buttonLocator).click();

            WebElement notification = wait.until(ExpectedConditions.visibilityOfElementLocated(notificationLocator));

            String messageText = notification.getText().toLowerCase();

            if (messageText.contains(SUCCESS_KEYWORD)) {
                Assert.assertTrue(true, "Уведомление об успехе получено: " + notification.getText());
                successFound = true; // Выходим из цикла
            } else {
                System.out.println("Получено сообщение об ошибке: " + notification.getText() + ". Перезагрузка...");
                driver.navigate().refresh();
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {
                }
            }
        }
    }
}