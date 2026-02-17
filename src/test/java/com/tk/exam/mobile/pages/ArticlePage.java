package com.tk.exam.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ArticlePage extends MobileBasePage {

    private final By title = By.id("org.wikipedia:id/view_page_title_text");
    private final By viewPager = By.id("org.wikipedia:id/view_pager");

    public ArticlePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public String titleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().trim();
    }

    /** Basic swipe up using W3C actions. */
    public void swipeUp() {
        WebElement area = wait.until(ExpectedConditions.visibilityOfElementLocated(viewPager));
        int left = area.getLocation().getX();
        int top = area.getLocation().getY();
        int width = area.getSize().getWidth();
        int height = area.getSize().getHeight();

        int startX = left + width / 2;
        int startY = top + (int)(height * 0.75);
        int endY   = top + (int)(height * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(400), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }
}
