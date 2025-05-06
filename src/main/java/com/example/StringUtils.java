package com.example;

public class StringUtils {
    public static String concatWithSpace(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Arguments must be non-null");
        }
        return a + " " + b;
    }
}