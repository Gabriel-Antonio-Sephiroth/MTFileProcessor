package com.mtprocessor.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtils {
    public static String getCurrentDateTime() {
        return LocalDateTime.now().format(Constants.DATE_TIME_FORMATTER);
    }

    public static String getCurrentDateTime(DateTimeFormatter formatter) {
        return LocalDateTime.now().format(formatter);
    }
}