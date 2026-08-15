package com.tekbank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

/**
 * Page object for Fund Transfer (Module 3, US-11..US-13).
 * VERIFY locators against the live DOM in Step 1.
 */
public class FundTransferPage extends BasePage {

    private static final By AMOUNT       = By.id("amount");
    private static final By FROM_ACCOUNT = By.id("fromAccountId");
    private static final By TO_ACCOUNT   = By.id("toAccountId");
    private static final By TRANSFER_BTN = By.cssSelector("input[value='Transfer'], button.transfer");
    private static final By RESULT       = By.cssSelector("#transferResult, #showResult");
    private static final By ERROR_MSG    = By.cssSelector(".error, #transferResult .error");

    public FundTransferPage(WebDriver driver) {
        super(driver);
    }

    public FundTransferPage enterAmount(String amount) {
        type(AMOUNT, amount);
        return this;
    }

    public FundTransferPage selectFromAccountByIndex(int index) {
        selectByIndex(FROM_ACCOUNT, index);
        return this;
    }

    public FundTransferPage selectToAccountByIndex(int index) {
        selectByIndex(TO_ACCOUNT, index);
        return this;
    }

    public List<String> fromAccountOptions() {
        return optionTexts(FROM_ACCOUNT);
    }

    public void transfer() {
        click(TRANSFER_BTN);
    }

    public boolean isTransferSuccessful() {
        return exists(RESULT);
    }

    public boolean hasValidationError() {
        return exists(ERROR_MSG);
    }

    public String resultText() {
        return textOf(RESULT);
    }
}
