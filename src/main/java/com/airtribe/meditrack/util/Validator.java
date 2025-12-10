package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public final class Validator {
    private Validator() {}

    public static boolean isNonEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static void validateAge(int age) {
        if (age <= 0 || age > 120) throw new InvalidDataException("invalid age");
    }

    public static void validateFee(double fee) {
        if (fee < 0) throw new InvalidDataException("invalid fee");
    }
}

