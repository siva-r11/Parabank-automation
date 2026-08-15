package com.tekbank.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Thin wrapper over {@link WebDriverWait} so tests never sprinkle raw
 * {@code Thread.sleep} calls. Every wait here is condition-based (explicit),
 * which is the reliable alternative to fixed sleeps.
 */
public final class WaitUtils {

    private WaitUtils() { }

    private static WebDriverWait wait(WebDriver driver) {
        return new WebDriverWait(driver, Duration.ofSeconds(Config.DEFAULT_TIMEOUT_SECONDS));
    }

    /** Waits until the element is visible, then returns it. */
    public static WebElement visible(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until the element is clickable, then returns it. */
    public static WebElement clickable(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.elementToBeClickable(locator));
    }

    /** Waits until at least one matching element is present in the DOM. */
    public static List<WebElement> presenceOfAll(WebDriver driver, By locator) {
        return wait(driver).until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    /** Non-throwing check for element presence — useful when asserting absence. */
    public static boolean isPresent(WebDriver driver, By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}
