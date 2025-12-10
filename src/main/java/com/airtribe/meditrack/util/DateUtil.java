package com.airtribe.meditrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateUtil {
    public static final DateTimeFormatter DEFAULT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private DateUtil() {}

    public static LocalDateTime parse(String s) {
        return LocalDateTime.parse(s, DEFAULT);
    }

    public static String format(LocalDateTime dt) {
        return dt.format(DEFAULT);
    }
}

