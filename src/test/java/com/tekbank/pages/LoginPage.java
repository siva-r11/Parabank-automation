package com.tekbank.pages;

import com.tekbank.utils.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Minimal login page object used to reach the post-login modules
 * (Open Account, Fund Transfer). VERIFY locators on the live app.
 */
public class LoginPage extends BasePage {

    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By LOGIN_BTN = By.cssSelector("input[value='Log In'], button.login");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.BASE_URL + "/index.htm");
        return this;
    }

    /** Logs in with the supplied credentials (create these during Step 1). */
    public void login(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BTN);
    }
}
