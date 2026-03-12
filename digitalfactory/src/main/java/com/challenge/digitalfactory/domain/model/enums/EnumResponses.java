package com.challenge.digitalfactory.domain.model.enums;

public enum EnumResponses {
    SUCCESS("SUCCESS", "successfully created"),
    ERROR_001("E001", "Error saving object"),
    ERROR_002("E002", "Error getting object")
    ;

    private String code;
    private String message;

    EnumResponses(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
