package com.challenge.digitalfactory.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DateUtils {

    private static final List<DateTimeFormatter> FORMATTERS = List.of(
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy"),
            DateTimeFormatter.ofPattern("yyyy/MM/dd")
    );

    public static LocalDate parseToStandardDate(String inputDate) {

        for (DateTimeFormatter formatter : FORMATTERS) {
            try {
                return LocalDate.parse(inputDate, formatter);
            } catch (Exception ignored) {
            }
        }

        throw new IllegalArgumentException(Constants.Logs.UNSUPORTED_FORMAT_DATA + inputDate);
    }
}
