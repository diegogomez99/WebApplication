package com.challenge.digitalfactory.util;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MultiFormatDateValidator implements ConstraintValidator<MultiFormatDate, String> {

    private static final List<DateTimeFormatter> FORMATTERS = List.of(
            DateTimeFormatter.ofPattern("yyyy-MM-dd"),
            DateTimeFormatter.ofPattern("dd-MM-yyyy"),
            DateTimeFormatter.ofPattern("dd/MM/yyyy"),
            DateTimeFormatter.ofPattern("yyyy/MM/dd")
    );

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {

        if (value == null || value.isBlank()) {
            return false;
        }

        return FORMATTERS.stream().anyMatch(formatter -> {
            try {
                LocalDate.parse(value, formatter);
                return true;
            } catch (Exception e) {
                return false;
            }
        });
    }
}
