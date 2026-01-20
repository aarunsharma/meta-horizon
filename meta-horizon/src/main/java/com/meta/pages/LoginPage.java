package com.meta.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    // ====================== ELEMENTS ======================

    @FindBy(xpath = "//*[@text='Use another profile']")
    private WebElement useAnotherProfile;

    // NEW — Correct Login button
    @AndroidFindBy(accessibility = "Log in")
    private WebElement btnLogin;

    @FindBy(xpath = "//*[@text='Log into another account']")
    private WebElement loginAnotherAccount;

    @AndroidFindBy(accessibility = "Username, email or mobile number,")
    private WebElement txtUsername;

    @AndroidFindBy(accessibility = "Enter password instead")
    private WebElement btnEnterPasswordInstead;

    @AndroidFindBy(xpath = "//android.widget.EditText[@password='true']")
    private WebElement txtPassword;

    @AndroidFindBy(accessibility = "Next")
    private WebElement nextBtnAfterUsername;

    @AndroidFindBy(accessibility = "Next")
    private WebElement nextAfterPassword;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@bounds='[45,956][1035,1080]']")
    private WebElement btnNotNow;

    // ====================== ACTION METHODS ======================

    public void tapUseAnotherProfile() {
        wait.until(ExpectedConditions.visibilityOf(useAnotherProfile)).click();
    }

    // UPDATED — Now uses the new Login button
    public void tapLoginIntoAnotherAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(txtUsername)).sendKeys(username);
    }

    public void tapNextAfterUsername() {
        wait.until(ExpectedConditions.elementToBeClickable(nextBtnAfterUsername)).click();
    }

    public void tapEnterPasswordInstead() {
        wait.until(ExpectedConditions.visibilityOf(btnEnterPasswordInstead)).click();
    }

    public void enterPassword(String pwd) {
        wait.until(ExpectedConditions.visibilityOf(txtPassword)).sendKeys(pwd);
    }

    public void tapNextAfterPassword() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(nextAfterPassword)).click();
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Fallback: Clicking Next using UIAutomator…");
            driver.findElement(
                    AppiumBy.androidUIAutomator("new UiSelector().descriptionContains(\"Next\")")
            ).click();
        }
    }

    // OPTIONAL — clicks only if visible
    public void tapNotNowIfPresent() {
        try {
            Thread.sleep(1500);

            if (btnNotNow != null && btnNotNow.isDisplayed()) {
                btnNotNow.click();
                System.out.println("Not Now clicked.");
            } else {
                System.out.println("Not Now NOT visible.");
            }
        } catch (Exception e) {
            System.out.println("Not Now popup not shown.");
        }
    }
}
