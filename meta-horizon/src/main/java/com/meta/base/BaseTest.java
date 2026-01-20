package com.meta.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.net.URL;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setup() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("RZCY60F25PW");
        options.setAppPackage("com.oculus.twilight");
        options.setAppActivity("com.oculus.twilight.crossapp.activity.XOCMainActivity");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }

    @AfterClass
    public void teardown() {
        if (driver != null)
            driver.quit();
    }

    // ⭐ FIX — getter for TestListener
    public AndroidDriver getDriver() {
        return driver;
    }
}
