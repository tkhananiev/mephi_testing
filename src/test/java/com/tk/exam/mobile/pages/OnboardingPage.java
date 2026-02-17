package com.tk.exam.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Wikipedia may show onboarding on first launch.
 * This helper tries to skip it if present.
 */
public class OnboardingPage extends MobileBasePage {

    private final By skipButton = By.id("org.wikipedia:id/fragment_onboarding_skip_button");

    public OnboardingPage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void skipIfPresent() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(skipButton)).click();
        } catch (Exception ignored) {
            // already skipped / not shown
        }
    }
}
