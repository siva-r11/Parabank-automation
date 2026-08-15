package com.tekbank.hooks;

import com.tekbank.utils.DefectRecorder;
import com.tekbank.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.BeforeAll;

/**
 * Cucumber lifecycle hooks.
 *
 * <p>{@code @After} quits the browser per scenario. {@code @AfterAll} runs once
 * at the very end of the suite to serialize every collected defect into
 * {@code defect_report.json}, satisfying the "single consolidated file"
 * requirement.
 */
public class Hooks {

    @BeforeAll
    public static void beforeSuite() {
        System.out.println("[Hooks] Starting TekBank automation suite");
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        // Force fresh driver creation for the current thread.
        DriverFactory.getDriver();
    }

    @After
    public void afterScenario(Scenario scenario) {
        DriverFactory.quitDriver();
    }

    @AfterAll
    public static void afterSuite() {
        DefectRecorder.flushToFile();
        System.out.printf("[Hooks] Suite complete. Total defects recorded: %d%n",
                DefectRecorder.count());
    }
}
