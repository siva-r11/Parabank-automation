package com.tekbank.pages;

import com.tekbank.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page object for the Registration form (Module 1, US-01..US-07).
 *
 * <p>IMPORTANT: The locators below use ParaBank/TekBank's conventional IDs.
 * VERIFY each against the live DOM during Step 1 of the assessment and adjust
 * here if the application differs. Every locator lives in one place so a fix
 * is a single edit.
 */
public class RegistrationPage extends BasePage {

    // --- Locators (VERIFY on live app) ------------------------------------
    private static final By FIRST_NAME  = By.id("customer.firstName");
    private static final By LAST_NAME   = By.id("customer.lastName");
    private static final By ADDRESS     = By.id("customer.address.street");
    private static final By CITY        = By.id("customer.address.city");
    private static final By STATE       = By.id("customer.address.state");
    private static final By ZIP         = By.id("customer.address.zipCode");
    private static final By PHONE       = By.id("customer.phoneNumber");
    private static final By SSN         = By.id("customer.ssn");
    private static final By USERNAME    = By.id("customer.username");
    private static final By PASSWORD    = By.id("customer.password");
    private static final By CONFIRM     = By.id("repeatedPassword");
    private static final By REGISTER_BTN = By.cssSelector("input[value='Register'], button[type='submit']");

    // Any element carrying a validation error message.
    private static final By ERROR_MSG   = By.cssSelector(".error, span.error, #rightPanel .error");
    // Success confirmation heading shown after a valid registration.
    private static final By SUCCESS_MSG = By.cssSelector("#rightPanel h1.title, .welcome");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    /** Navigates to the registration page. */
    public RegistrationPage open() {
        driver.get(Config.REGISTER_URL);
        return this;
    }

    /**
     * Fills all eleven fields. Pass {@code null} for any field to skip it,
     * which lets negative tests leave specific fields blank.
     */
    public RegistrationPage fillForm(String firstName, String lastName, String address,
                                     String city, String state, String zip, String phone,
                                     String ssn, String username, String password,
                                     String confirmPassword) {
        if (firstName != null) type(FIRST_NAME, firstName);
        if (lastName  != null) type(LAST_NAME, lastName);
        if (address   != null) type(ADDRESS, address);
        if (city      != null) type(CITY, city);
        if (state     != null) type(STATE, state);
        if (zip       != null) type(ZIP, zip);
        if (phone     != null) type(PHONE, phone);
        if (ssn       != null) type(SSN, ssn);
        if (username  != null) type(USERNAME, username);
        if (password  != null) type(PASSWORD, password);
        if (confirmPassword != null) type(CONFIRM, confirmPassword);
        return this;
    }

    public void submit() {
        click(REGISTER_BTN);
    }

    public boolean hasValidationError() {
        return exists(ERROR_MSG);
    }

    public boolean isRegistrationSuccessful() {
        return exists(SUCCESS_MSG);
    }

    public String errorText() {
        return textOf(ERROR_MSG);
    }
}
