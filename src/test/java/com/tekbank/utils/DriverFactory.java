package com.tekbank.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Thread-safe WebDriver factory.
 *
 * <p>Using a {@link ThreadLocal} keeps one browser per test thread, so the
 * framework stays correct if Cucumber scenarios are later parallelised.
 * The headless flag is driven by the {@code headless} system property so the
 * same suite runs both locally (visible browser) and in CI (headless).
 */
public final class DriverFactory {

    // One driver instance per executing thread — prevents cross-test interference.
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
        // Utility class: no instances.
    }

    /** Lazily creates and returns the driver for the current thread. */
    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            DRIVER.set(createChromeDriver());
        }
        return DRIVER.get();
    }

    private static WebDriver createChromeDriver() {
        // WebDriverManager downloads the ChromeDriver that matches the installed Chrome.
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        // Read headless from -Dheadless=true (defaults to visible for local debugging).
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        // A single global implicit wait is an anti-pattern when mixed with explicit
        // waits, so we keep it at zero and rely on explicit waits in WaitUtils.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().window().maximize();
        return driver;
    }

    /** Quits the browser and clears the thread-local reference. */
    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
