package org.appium.saucelabs.tests;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Map;

public class LoginTest {


    private AndroidDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() throws Exception {
        String appPath = Paths.get("apps", "mda-2.2.0-25.apk").toAbsolutePath().toString();

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Android Emulator")
                .setApp(appPath)
                .setNoReset(false);

        // inicia o driver apontando pro Appium Server local
        driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));


    }

    @Test
    public void deveRealizarLogin() {
        String email = "bod@example.com";
        String senha = "10203040";

        try {
            new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Don't Show Again\")")
            )).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("View menu"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("Login Menu Item"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginTV")));

        var campoUsuario = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET")));
        campoUsuario.click();
        campoUsuario.clear();
        campoUsuario.sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET"))).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET"))).sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET"))).clear();
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET"))).sendKeys(senha);


        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV")));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
