package com.meta.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class HomePage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    // HORIZON CENTRAL icon on Home Screen
    @AndroidFindBy(xpath = "//*[@text='Horizon Central' or @content-desc='Horizon Central']")
    private WebElement horizonCentralIcon;

    // TAP ICON
    public void tapHorizonCentralApp() {
        wait.until(ExpectedConditions.visibilityOf(horizonCentralIcon)).click();
    }
    
    public void tapHamburgerMenu() {
        try {
            driver.executeScript("mobile: clickGesture", Map.of(
                    "x", 2213,
                    "y", 76
            ));
            System.out.println("Hamburger menu clicked successfully.");
            Thread.sleep(800);
        } catch (Exception e) {
            System.out.println("Failed to tap hamburger menu: " + e.getMessage());
        }
    }

    
}
