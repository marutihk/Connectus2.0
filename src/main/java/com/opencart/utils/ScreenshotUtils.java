package com.opencart.utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.opencart.factory.DriverFactory;



public class ScreenshotUtils {

    public static String takeScreenshot(String testName) {

        WebDriver driver = DriverFactory.getDriver();

        File src = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String screenshotPath = System.getProperty("user.dir")
                + "/screenshots/" + testName + ".png";

        try {
            FileUtils.copyFile(src, new File(screenshotPath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return screenshotPath;
    }
}
