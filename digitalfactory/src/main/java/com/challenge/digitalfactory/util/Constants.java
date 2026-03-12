package com.challenge.digitalfactory.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constants {

    @UtilityClass
    public static class Endpoints {
        public static final String STUDENTS = "/students";
    }

    @UtilityClass
    public static class Logs {
        public static final String ERROR_OCCURRED = "Error occurred: {}";
        public static final String UNSUPORTED_FORMAT_DATA = "Unsupported date format: ";

        // Regex
        public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        public static final String ONLY_NUMBERS_REGEX = "\\d+";

        // Field Names
        public static final String FIELD_FIRST_NAME = "firstName";
        public static final String FIELD_LAST_NAME = "lastName";
        public static final String FIELD_EMAIL = "email";
        public static final String FIELD_PHONE = "phoneNumber";
        public static final String FIELD_BIRTH_DATE = "dateOfBirth";

        // Error Codes
        public static final String CODE_EMPTY = ".empty";
        public static final String CODE_INVALID = ".invalid";

        // Default Messages
        public static final String MSG_REQUIRED = " is required";
        public static final String MSG_EMAIL_INVALID = "email must be valid";
        public static final String MSG_PHONE_INVALID = "phoneNumber must contain only numbers";
        public static final String MSG_DATE_INVALID = "dateOfBirth must be a valid date (supported formats: yyyy-MM-dd, dd-MM-yyyy, dd/MM/yyyy, yyyy/MM/dd)";
    }

    @UtilityClass
    public static class Default {
        public static final String STUDENTS = "/students";
    }
}
