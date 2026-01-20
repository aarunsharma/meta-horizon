package com.meta.utils;

import com.meta.base.BaseTest;
import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object instance = result.getInstance();

        if (instance instanceof BaseTest) {
            AndroidDriver driver = ((BaseTest) instance).getDriver();
            ScreenshotUtil.takeScreenshot(driver, result.getName() + "_FAIL");
        }
    }
}
