package com.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StringUtilsTest {

    @Test
    public void testConcatWithSpace_normalStrings_success() {
        String a = "Hello";
        String b = "World";

        String result = StringUtils.concatWithSpace(a, b);

        Assertions.assertEquals("Hello World", result);
    }

    @Test
    public void testConcatWithSpace_emptyString_success() {
        String a = "";
        String b = "Test";

        String result = StringUtils.concatWithSpace(a, b);

        Assertions.assertEquals(" Test", result);
    }

    @Test
    public void testConcatWithSpace_null_throwsException() {
        String a = null;
        String b = "Data";

        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> StringUtils.concatWithSpace(a, b),
                "Ожидали IllegalArgumentException при null-аргументе"
        );
    }
}