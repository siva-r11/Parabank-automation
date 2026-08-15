package com.tekbank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/**
 * Page object for Open New Account (Module 2, US-08..US-10).
 * Assumes the user is already logged in (navigation handled by step defs).
 * VERIFY locators against the live DOM in Step 1.
 */
public class OpenAccountPage extends BasePage {

    private static final By ACCOUNT_TYPE   = By.id("type");
    private static final By SOURCE_ACCOUNT = By.id("fromAccountId");
    private static final By OPEN_BTN       = By.cssSelector("input[value='Open New Account'], button.openAccount");
    private static final By NEW_ACCOUNT_ID = By.id("newAccountId");
    private static final By ERROR_MSG      = By.cssSelector(".error, #openAccountResult .error");

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    public OpenAccountPage selectAccountType(String type) {
        selectByVisibleText(ACCOUNT_TYPE, type); // "CHECKING" or "SAVINGS"
        return this;
    }

    public OpenAccountPage selectSourceAccountByIndex(int index) {
        selectByIndex(SOURCE_ACCOUNT, index);
        return this;
    }

    /** Options in the dynamically loaded source-account dropdown. */
    public List<String> sourceAccountOptions() {
        return optionTexts(SOURCE_ACCOUNT);
    }

    public void openAccount() {
        click(OPEN_BTN);
    }

    public boolean isAccountOpened() {
        return exists(NEW_ACCOUNT_ID);
    }

    public String newAccountNumber() {
        return textOf(NEW_ACCOUNT_ID);
    }

    public boolean hasValidationError() {
        return exists(ERROR_MSG);
    }
}
