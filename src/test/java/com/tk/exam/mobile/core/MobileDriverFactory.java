package com.tk.exam.mobile.core;

import com.tk.exam.utils.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class MobileDriverFactory {
    private MobileDriverFactory() {}

    public static AndroidDriver createAndroid() {
        Config.loadOnce();

        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", Config.getOptional("mobile.platformName", "Android"));
        caps.setCapability("platformVersion", Config.getOptional("mobile.platformVersion", "14"));
        caps.setCapability("deviceName", Config.getOptional("mobile.deviceName", "Android Emulator"));
        caps.setCapability("automationName", Config.getOptional("mobile.automationName", "UiAutomator2"));

        caps.setCapability("appPackage", Config.get("mobile.appPackage"));
        caps.setCapability("appActivity", Config.get("mobile.appActivity"));

        caps.setCapability("noReset", Config.getBool("mobile.noReset", true));
        caps.setCapability("newCommandTimeout", Config.getInt("mobile.newCommandTimeoutSeconds", 120));

        URL serverUrl = toUrl(Config.getOptional("mobile.serverUrl", "http://127.0.0.1:4723"));
        AndroidDriver driver = new AndroidDriver(serverUrl, caps);
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(0)); // explicit waits only
        return driver;
    }

    private static URL toUrl(String raw) {
        try {
            return new URL(raw);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Bad Appium server URL: " + raw, e);
        }
    }
}
