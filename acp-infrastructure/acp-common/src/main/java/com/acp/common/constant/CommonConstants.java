package com.acp.common.constant;

/**
 * Common constants
 */
public class CommonConstants {

    /**
     * Success code
     */
    public static final Integer SUCCESS_CODE = 200;

    /**
     * Error code
     */
    public static final Integer ERROR_CODE = 500;

    /**
     * Default page size
     */
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * Max page size
     */
    public static final Integer MAX_PAGE_SIZE = 100;

    /**
     * UTF-8 encoding
     */
    public static final String UTF8 = "UTF-8";

    private CommonConstants() {
        throw new IllegalStateException("Constant class");
    }
}
