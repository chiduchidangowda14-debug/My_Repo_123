package com.demowebshop.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot extends BaseUtility {

    public CaptureScreenshot(WebDriver driver) {
        super(driver);
    }

    public static byte[] getScreenshotBytes() {
        TakesScreenshot ts = (TakesScreenshot) driver;
        return ts.getScreenshotAs(OutputType.BYTES);
    }

}