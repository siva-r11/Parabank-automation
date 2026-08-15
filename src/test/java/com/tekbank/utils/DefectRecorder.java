package com.tekbank.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Central defect registry.
 *
 * <p>The key design idea: a failing validation is not a framework error — it
 * is <em>evidence</em>. So instead of hard-failing on the first mismatch, tests
 * call {@link #expectValidationBlocked} / {@link #expectValidationRejected}
 * which <b>record</b> a defect when the app misbehaves and let the scenario
 * continue. At the end of the run a hook flushes everything to
 * {@code defect_report.json}.
 *
 * <p>Collections are thread-safe so parallel execution stays correct.
 */
public final class DefectRecorder {

    private static final List<Defect> DEFECTS = new CopyOnWriteArrayList<>();
    private static final AtomicInteger COUNTER = new AtomicInteger(0);
    private static final String OUTPUT_FILE = "defect_report.json";

    private DefectRecorder() { }

    /**
     * Records a defect when the application FAILED to block invalid input.
     *
     * @param blocked   true if the app correctly showed an error / stayed on page
     * @param defect    fully-built defect describing the expectation gap
     * @return the {@code blocked} value, so callers can also branch on it
     */
    public static boolean expectValidationBlocked(boolean blocked, Defect defect) {
        if (!blocked) {
            register(defect);
        }
        return blocked;
    }

    /** Registers a defect unconditionally (for observed-but-wrong behavior). */
    public static void register(Defect defect) {
        if (defect.defect_id == null) {
            defect.defect_id = String.format("DEF-%03d", COUNTER.incrementAndGet());
        }
        DEFECTS.add(defect);
    }

    public static int count() {
        return DEFECTS.size();
    }

    /** Serializes all collected defects to defect_report.json in the workspace root. */
    public static void flushToFile() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        try {
            mapper.writeValue(new File(OUTPUT_FILE), DEFECTS);
            System.out.printf("[DefectRecorder] Wrote %d defects to %s%n",
                    DEFECTS.size(), OUTPUT_FILE);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to write defect_report.json", e);
        }
    }
}
