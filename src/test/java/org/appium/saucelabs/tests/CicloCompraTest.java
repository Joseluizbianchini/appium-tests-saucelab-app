package org.appium.saucelabs.tests;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.nio.file.Paths;
import java.time.Duration;

import static org.junit.Assert.assertEquals;

public class CicloCompraTest {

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

        driver = new AndroidDriver(URI.create("http://127.0.0.1:4723/").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));


    }

    @Test
    public void deveCompletarCicloDeCompraComDoisItens() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(15)).until(ExpectedConditions.elementToBeClickable(
                    AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Don't Show Again\")")
            )).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
        }

        // Clica no primeiro item da listagem
        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//androidx.recyclerview.widget.RecyclerView" +
                "[@content-desc=\"Displays all products of catalog\"]/android.view.ViewGroup[1]/android" +
                ".widget.ImageView[@content-desc=\"Product Image\"]"
        ))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/productTV' and @text='Sauce Labs Backpack']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/priceTV' and @text='$ 29.99']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Black color")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Blue color")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Gray color")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Green color")));

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Gray color"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartBt"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartTV")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='1']")));

        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartTV")).click();

        WebElement qtd = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/noTV")
        ));
        assertEquals("1", qtd.getText());

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.accessibilityId("Increase item quantity"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='2']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='Sauce Labs Backpack']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='2 Items']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='$ 59.98']")));

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[@text='Proceed To Checkout']"))).click();

        // Login
        String email = "bod@example.com";
        String senha = "10203040";

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("View menu"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("Login Menu Item"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginTV")));

        WebElement nameET = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET")));
        nameET.click();
        nameET.clear();
        nameET.sendKeys(email);

        WebElement passwordET = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/passwordET")));
        passwordET.click();
        passwordET.clear();
        passwordET.sendKeys(senha);

        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/loginBtn")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/productTV")));

        driver.findElement(AppiumBy.id("com.saucelabs.mydemoapp.android:id/cartTV")).click();

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[@text='Proceed To Checkout']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.xpath("//*[@text='Checkout']")));

        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[@text='To Payment']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.accessibilityId("Indicates error")));

        wait.until(ExpectedConditions.visibilityOf(driver.findElements(AppiumBy.accessibilityId("Indicates error")).get(1)));
        wait.until(ExpectedConditions.visibilityOf(driver.findElements(AppiumBy.accessibilityId("Indicates error")).get(2)));

        wait.until(ExpectedConditions.visibilityOf(driver.findElements(AppiumBy.accessibilityId("Indicates error")).get(3)));
        wait.until(ExpectedConditions.visibilityOf(driver.findElements(AppiumBy.accessibilityId("Indicates error")).get(4)));

        WebElement fullName = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/fullNameET")));
        fullName.click();
        fullName.clear();
        fullName.sendKeys("Teste Teste");

        WebElement address1 = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/address1ET")));
        address1.click();
        address1.clear();
        address1.sendKeys("Av. Teste, 12345");

        WebElement city = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/cityET")));
        city.click();
        city.clear();
        city.sendKeys("Cidade");

        WebElement zip = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/zipET")));
        zip.click();
        zip.clear();
        zip.sendKeys("12345678");

        WebElement country = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/countryET")));
        country.click();
        country.clear();
        country.sendKeys("Brazil");

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Enter a payment method']")));

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameErrorIV")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/cardNumberErrorIV")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/expirationDateIV")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/securityCodeIV")));

        WebElement nameRL = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/nameET")));
        nameRL.click();
        nameRL.clear();
        nameRL.sendKeys("Teste Teste");

        WebElement cardNumber = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/cardNumberET")));
        cardNumber.click();
        cardNumber.clear();
        cardNumber.sendKeys("1112111311141115");

        WebElement expiration = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/expirationDateET")));
        expiration.click();
        expiration.clear();
        expiration.sendKeys("04/30");

        WebElement securityCode = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/securityCodeET")));
        securityCode.click();
        securityCode.clear();
        securityCode.sendKeys("111");

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Checkout']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Review your order']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Sauce Labs Backpack']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='$ 29.99']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Deliver Address']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Teste Teste']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Av. Teste, 12345']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Cidade, ']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Brazil, 12345678']")));

        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))"
                        + ".scrollIntoView(new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/twitterIV\"))"
        ));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Teste Teste']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='1112111311141115']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Exp: 04/30']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Billing address is the same as shipping address']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='DHL Standard Delivery']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='$5.99']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Estimated to arrive within 3 weeks.']")));

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/paymentBtn"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Checkout Complete']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Thank you for your order']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Your new swag is on its way']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Your order has been dispatched and will arrive as fast as the pony gallops!']")));

        wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.saucelabs.mydemoapp.android:id/shoopingBt"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//*[@text='Products']")));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
