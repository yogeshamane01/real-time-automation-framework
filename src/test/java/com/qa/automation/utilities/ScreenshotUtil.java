
package com.qa.automation.utilities;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver, String fileName) {

        // Step 1: Convert WebDriver into TakesScreenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        // Step 2: Capture screenshot as a temporary file
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);

        // Step 3: Get current date and format it
        LocalDate date = LocalDate.now();

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd");

        String formattedDate = date.format(dateFormatter);

        // Step 4: Create date-specific folder
        File destinationFolder = new File("Screenshot", formattedDate);

        if (!destinationFolder.exists()) {
            destinationFolder.mkdirs();
        }

        // Step 5: Generate timestamp
        LocalDateTime time = LocalDateTime.now();

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

        String formattedTime = time.format(timeFormatter);

        // Step 6: Define destination file
        File destinationFile =
                new File(destinationFolder, fileName + "_" + formattedTime + ".png");

        // Step 7: Copy screenshot to destination
        try {

            Files.copy(sourceFile.toPath(), destinationFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved: "
                    + destinationFile.getAbsolutePath());
            return destinationFile.getAbsolutePath();

        } catch (IOException e) {

            System.out.println("Failed to save screenshot: " + e.getMessage());
            return null;

        }
    }
}
