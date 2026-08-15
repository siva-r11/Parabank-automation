package com.tekbank.stepdefs;

import com.tekbank.pages.LoginPage;
import com.tekbank.pages.OpenAccountPage;
import com.tekbank.utils.Config;
import com.tekbank.utils.Defect;
import com.tekbank.utils.DefectRecorder;
import com.tekbank.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for open_account.feature.
 * Requires valid credentials — set TEST_USER / TEST_PASS via system properties
 * (-Dtest.user=... -Dtest.pass=...) or edit the fallbacks after Step 1.
 */
public class OpenAccountSteps {

    private OpenAccountPage page;

    @Given("a customer is logged in and on the Open New Account page")
    public void loginAndOpenAccountPage() {
        String user = System.getProperty("test.user", "REPLACE_ME");
        String pass = System.getProperty("test.pass", "REPLACE_ME");
        new LoginPage(DriverFactory.getDriver()).open().login(user, pass);
        DriverFactory.getDriver().get(Config.BASE_URL + "/openaccount.htm");
        page = new OpenAccountPage(DriverFactory.getDriver());
    }

    @When("I attempt to open an account without choosing an account type")
    public void openWithoutType() {
        page.openAccount();
        DefectRecorder.expectValidationBlocked(page.hasValidationError(),
                new Defect.Builder().module("Open Account").userStory("US-08")
                        .severity("High").title("Account type not enforced")
                        .input("account type = none").testCase("OA-TYPE")
                        .actual("Account opened without a type selected")
                        .expected("Missing account type must be blocked").build());
    }

    @When("I attempt to open an account without choosing a source account")
    public void openWithoutSource() {
        page.selectAccountType("CHECKING");
        page.openAccount();
        DefectRecorder.expectValidationBlocked(page.hasValidationError(),
                new Defect.Builder().module("Open Account").userStory("US-09")
                        .severity("High").title("Source account not enforced")
                        .input("source account = none").testCase("OA-SRC")
                        .actual("Account opened without a source account")
                        .expected("Missing source account must be blocked").build());
    }

    @When("I open a {string} account from the first source account")
    public void openValidAccount(String type) {
        page.selectAccountType(type);
        page.selectSourceAccountByIndex(0);
        page.openAccount();
    }

    @Then("the open-account action must be blocked with a validation error")
    public void openBlocked() { /* recorded in When */ }

    @Then("the source account dropdown should contain at least one account")
    public void sourceDropdownLoaded() {
        assertTrue(page.sourceAccountOptions().size() >= 1,
                "Source account dropdown should load existing accounts");
    }

    @Then("a new account number should be displayed")
    public void newAccountShown() {
        assertTrue(page.isAccountOpened(),
                "A new account number should confirm the account opening");
    }
}
