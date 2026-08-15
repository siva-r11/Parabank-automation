package com.tekbank.utils;

/**
 * Central place for environment constants. Kept as a class (not a properties
 * file) for simplicity; promote to a .properties loader if multiple
 * environments are ever needed.
 */
public final class Config {

    private Config() { }

    /** Base application URL under test. */
    public static final String BASE_URL = "http://webapps.tekstac.com:9090/tekbank";

    /** Registration form entry point. */
    public static final String REGISTER_URL = BASE_URL + "/register.htm";

    /** Default explicit-wait timeout in seconds. */
    public static final int DEFAULT_TIMEOUT_SECONDS = 15;
}
