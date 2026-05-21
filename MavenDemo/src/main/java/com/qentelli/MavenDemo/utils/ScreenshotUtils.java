package com.qentelli.MavenDemo.utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver,
            String fileName) {

        String destination = "./screenshots/" + fileName + ".png";

        try {

            TakesScreenshot ts = (TakesScreenshot) driver;

            File src = ts.getScreenshotAs(OutputType.FILE);

            File dest = new File(destination);

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot Captured");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return destination;
    }
}