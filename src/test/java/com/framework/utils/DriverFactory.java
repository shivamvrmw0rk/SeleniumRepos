package com.framework.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import java.net.URL;

public class DriverFactory {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void initDriver() {
        try {
            String useDocker = System.getProperty("useDocker", "false");
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");

            if (useDocker.equalsIgnoreCase("true")) {
                // Docker Grid URL
                driver.set(new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options));
            } else {
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver(options));
            }
        } catch (Exception e) {
            throw new RuntimeException("Driver init failed: " + e.getMessage());
        }
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}