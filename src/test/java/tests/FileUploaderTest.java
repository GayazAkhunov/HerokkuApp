package tests;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FileUploaderTest extends BaseTest {
    @Test
    public void checkFileDownload() {
        fileUploaderPage.open();
        fileUploaderPage.loadFile();
        fileUploaderPage.clickUpload();
        String uploadedFileName = fileUploaderPage.getUploadedFileName();
        assertEquals(uploadedFileName, "test.txt");
    }

}