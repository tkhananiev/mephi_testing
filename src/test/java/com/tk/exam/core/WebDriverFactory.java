package com.tk.exam.core;

import com.tk.exam.utils.Config;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class WebDriverFactory {
    private WebDriverFactory() {}

    public static WebDriver create() {
        String browser = Config.getOptional("web.browser", "chrome").toLowerCase();
        boolean headless = Config.getBool("web.headless", false);
        int w = Config.getInt("web.windowWidth", 1400);
        int h = Config.getInt("web.windowHeight", 900);

        switch (browser) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions ff = new FirefoxOptions();
                if (headless) ff.addArguments("-headless");
                return new org.openqa.selenium.firefox.FirefoxDriver(ff);
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions ch = new ChromeOptions();
                ch.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                if (headless) ch.addArguments("--headless=new");
                ch.addArguments("--window-size=" + w + "," + h);
                return new org.openqa.selenium.chrome.ChromeDriver(ch);
        }
    }
}
