package com.tekbank.utils;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Immutable defect record. Field order mirrors the assessment requirement:
 * every defect must state what was entered, what happened, and what was
 * expected.
 */
@JsonPropertyOrder({
        "defect_id", "module", "user_story_id", "severity", "title",
        "input_entered", "actual_behavior", "expected_behavior",
        "test_case_id", "timestamp"
})
public class Defect {

    public String defect_id;
    public String module;
    public String user_story_id;
    public String severity;
    public String title;
    public String input_entered;
    public String actual_behavior;
    public String expected_behavior;
    public String test_case_id;
    public String timestamp;

    // Jackson needs a no-arg constructor for serialization.
    public Defect() { }

    private Defect(Builder b) {
        this.defect_id = b.defectId;
        this.module = b.module;
        this.user_story_id = b.userStoryId;
        this.severity = b.severity;
        this.title = b.title;
        this.input_entered = b.inputEntered;
        this.actual_behavior = b.actualBehavior;
        this.expected_behavior = b.expectedBehavior;
        this.test_case_id = b.testCaseId;
        this.timestamp = b.timestamp;
    }

    /** Fluent builder keeps call sites readable at the assertion boundary. */
    public static class Builder {
        private String defectId;
        private String module;
        private String userStoryId;
        private String severity = "High";
        private String title;
        private String inputEntered;
        private String actualBehavior;
        private String expectedBehavior;
        private String testCaseId;
        private String timestamp = java.time.Instant.now().toString();

        public Builder id(String v) { this.defectId = v; return this; }
        public Builder module(String v) { this.module = v; return this; }
        public Builder userStory(String v) { this.userStoryId = v; return this; }
        public Builder severity(String v) { this.severity = v; return this; }
        public Builder title(String v) { this.title = v; return this; }
        public Builder input(String v) { this.inputEntered = v; return this; }
        public Builder actual(String v) { this.actualBehavior = v; return this; }
        public Builder expected(String v) { this.expectedBehavior = v; return this; }
        public Builder testCase(String v) { this.testCaseId = v; return this; }

        public Defect build() { return new Defect(this); }
    }
}
