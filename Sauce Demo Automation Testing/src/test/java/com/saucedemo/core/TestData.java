package com.saucedemo.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Shared constants, so nobody types "Test" / "User" / "12345" in five different places. */
public class TestData {

    public static final String VALID_FIRST_NAME = "Test";
    public static final String VALID_LAST_NAME = "User";
    public static final String VALID_POSTAL_CODE = "12345";

    public static final String STANDARD_USER = "standard_user";
    public static final String LOCKED_OUT_USER = "locked_out_user";
    public static final String PROBLEM_USER = "problem_user";
    public static final String PERFORMANCE_GLITCH_USER = "performance_glitch_user";
    public static final String ERROR_USER = "error_user";
    public static final String VISUAL_USER = "visual_user";

    private static final Pattern UNICODE_ESCAPE = Pattern.compile("\\\\u([0-9a-fA-F]{4})");

    private TestData() {
    }

    /**
     * Turns text like "backslash-u-2-0-0-B" written in an Examples table into the real character,
     * so invisible characters (zero-width space, RTL override...) survive copy and paste.
     */
    public static String decodeUnicode(String text) {
        Matcher matcher = UNICODE_ESCAPE.matcher(text);
        StringBuilder result = new StringBuilder();
        while (matcher.find()) {
            char ch = (char) Integer.parseInt(matcher.group(1), 16);
            matcher.appendReplacement(result, Matcher.quoteReplacement(String.valueOf(ch)));
        }
        matcher.appendTail(result);
        return result.toString();
    }
}
