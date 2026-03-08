package com.ecommerce.framework.utils;

import java.util.regex.Pattern;

/**
 * Utility for masking sensitive information such as passwords and tokens in log messages.
 */

public class DataMasker {

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("(\"password\"\\s*:\\s*\")([^\"\\\\]{1,})(\")", Pattern.CASE_INSENSITIVE);

    private static final Pattern TOKEN_PATTERN =
            Pattern.compile("(\"token\"\\s*:\\s*\")([^\"\\\\]{1,})(\")", Pattern.CASE_INSENSITIVE);

    private DataMasker() {
    }

    public static String maskSensitive(String payload) {
        if (payload == null) {
            return null;
        }

        String masked = PASSWORD_PATTERN.matcher(payload).replaceAll("$1***$3");
        masked = TOKEN_PATTERN.matcher(masked).replaceAll("$1***$3");
        return masked;
    }

}
