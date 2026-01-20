package com.meta.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtil {

    private static final String SCREENSHOT_DIR = "target/screenshots";

    public static void takeScreenshot(AndroidDriver driver, String namePrefix) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            Path destDir = Path.of(SCREENSHOT_DIR);
            Files.createDirectories(destDir);
            Path dest = destDir.resolve(namePrefix + "_" + ts + ".png");
            Files.copy(src.toPath(), dest);
            System.out.println("Saved screenshot: " + dest.toAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
