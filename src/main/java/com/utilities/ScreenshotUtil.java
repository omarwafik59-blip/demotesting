package com.utilities;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String screenshotName) throws IOException {

        File source =
                ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String destination =
                "test-output/screenshots/" + screenshotName + ".png";

        File finalDestination = new File(destination);

        FileUtils.copyFile(source, finalDestination);

        return destination;
    }
}