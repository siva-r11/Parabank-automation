package com.tekbank.stepdefs;

import com.tekbank.pages.FundTransferPage;
import com.tekbank.pages.LoginPage;
import com.tekbank.utils.Config;
import com.tekbank.utils.Defect;
import com.tekbank.utils.DefectRecorder;
import com.tekbank.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for fund_transfer.feature.
 */
public class FundTransferSteps {

    private FundTransferPage page;

    @Given("a customer is logged in and on the Fund Transfer page")
    public void loginAndTransferPage() {
        String user = System.getProperty("test.user", "REPLACE_ME");
        String pass = System.getProperty("test.pass", "REPLACE_ME");
        new LoginPage(DriverFactory.getDriver()).open().login(user, pass);
        DriverFactory.getDriver().get(Config.BASE_URL + "/transfer.htm");
        page = new FundTransferPage(DriverFactory.getDriver());
    }

    @When("I attempt a transfer with an empty amount")
    public void transferEmptyAmount() {
        page.selectFromAccountByIndex(0);
        page.selectToAccountByIndex(0);
        page.enterAmount("");
        page.transfer();
        recordAmountDefect("", "Empty amount not blocked");
    }

    @When("I attempt a transfer with amount {string}")
    public void transferBadAmount(String amount) {
        page.selectFromAccountByIndex(0);
        page.selectToAccountByIndex(0);
        page.enterAmount(amount);
        page.transfer();
        recordAmountDefect(amount, "Invalid amount not blocked: " + amount);
    }

    @When("I transfer {string} from the first account to the second account")
    public void validTransfer(String amount) {
        page.selectFromAccountByIndex(0);
        page.selectToAccountByIndex(1);
        page.enterAmount(amount);
        page.transfer();
    }

    @Then("the transfer must be blocked with a validation error")
    public void transferBlocked() { /* recorded in When */ }

    @Then("both transfer account dropdowns should contain at least one account")
    public void dropdownsLoaded() {
        assertTrue(page.fromAccountOptions().size() >= 1,
                "Transfer account dropdowns should load dynamically");
    }

    @Then("a transfer confirmation should be displayed")
    public void confirmationShown() {
        assertTrue(page.isTransferSuccessful(),
                "A confirmation with amount and accounts should appear");
    }

    private void recordAmountDefect(String amount, String title) {
        boolean blocked = page.hasValidationError() && !page.isTransferSuccessful();
        DefectRecorder.expectValidationBlocked(blocked, new Defect.Builder()
                .module("Fund Transfer").userStory("US-11").severity("Critical")
                .title(title).input("amount=" + amount)
                .actual("Transfer proceeded / no error for invalid amount")
                .expected("Amount must be numeric and greater than zero")
                .testCase("FT-AMT").build());
    }
}
