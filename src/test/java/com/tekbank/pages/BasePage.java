package com.tekbank.pages;

import com.tekbank.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Parent of all page objects. Encapsulates the low-level Selenium calls so
 * page subclasses read as business actions, not driver mechanics.
 */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    /** Clears then types into a field once it is visible. */
    protected void type(By locator, String text) {
        WebElement el = WaitUtils.visible(driver, locator);
        el.clear();
        el.sendKeys(text);
    }

    /** Clicks an element once it is clickable. */
    protected void click(By locator) {
        WaitUtils.clickable(driver, locator).click();
    }

    /** Selects a dropdown option by visible text. */
    protected void selectByVisibleText(By locator, String text) {
        new Select(WaitUtils.visible(driver, locator)).selectByVisibleText(text);
    }

    /** Selects a dropdown option by index. */
    protected void selectByIndex(By locator, int index) {
        new Select(WaitUtils.visible(driver, locator)).selectByIndex(index);
    }

    /** Returns the visible-text of every option in a select element. */
    @SuppressWarnings("null")
    protected List<String> optionTexts(By locator) {
        return new Select(WaitUtils.visible(driver, locator))
                .getOptions().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    /** Reads trimmed text of an element, or empty string if absent. */
    protected String textOf(By locator) {
        List<WebElement> found = driver.findElements(locator);
        return found.isEmpty() ? "" : found.get(0).getText().trim();
    }

    /** True if any element matches — used to assert error messages appeared. */
    protected boolean exists(By locator) {
        return WaitUtils.isPresent(driver, locator);
    }

    /** Current browser URL — used to detect whether a submit navigated away. */
    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
