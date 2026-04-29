package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class FileUploaderPage extends BasePage {
    private final By fileInput = By.id("file-upload");
    private final By uploadButton = By.id("file-submit");
    private final By uploadedFiles = By.id("uploaded-files");
    public FileUploaderPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(BASE_URL + "/upload");
    }

    public void loadFile() {
        File file = new File("src/test/resources/test.txt");
        driver.findElement(fileInput).sendKeys(file.getAbsolutePath());
    }

    public void clickUpload() {
        driver.findElement(uploadButton).click();
    }

    public String getUploadedFileName() {
        return driver.findElement(uploadedFiles).getText();
    }
}