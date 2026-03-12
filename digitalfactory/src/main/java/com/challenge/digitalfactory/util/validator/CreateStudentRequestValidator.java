package com.challenge.digitalfactory.util.validator;

import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import com.challenge.digitalfactory.util.Constants;
import com.challenge.digitalfactory.util.DateUtils;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class CreateStudentRequestValidator implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return CreateStudentRequest.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {

        CreateStudentRequest request = (CreateStudentRequest) target;

        validateFirstName(request.firstName(), errors);
        validateLastName(request.lastName(), errors);
        validateEmail(request.email(), errors);
        validatePhoneNumber(request.phoneNumber(), errors);
        validateBirthDate(request.dateOfBirth(), errors);
    }

    private void validateFirstName(String firstName, Errors errors) {
        if (isBlank(firstName)) {
            errors.rejectValue(Constants.Logs.FIELD_FIRST_NAME,
                    Constants.Logs.FIELD_FIRST_NAME + Constants.Logs.CODE_EMPTY,
                    Constants.Logs.FIELD_FIRST_NAME + Constants.Logs.MSG_REQUIRED);
        }
    }

    private void validateLastName(String lastName, Errors errors) {
        if (isBlank(lastName)) {
            errors.rejectValue(Constants.Logs.FIELD_LAST_NAME,
                    Constants.Logs.FIELD_LAST_NAME + Constants.Logs.CODE_EMPTY,
                    Constants.Logs.FIELD_LAST_NAME + Constants.Logs.MSG_REQUIRED);
        }
    }

    private void validateEmail(String email, Errors errors) {
        if (isBlank(email)) {
            errors.rejectValue(Constants.Logs.FIELD_EMAIL,
                    Constants.Logs.FIELD_EMAIL + Constants.Logs.CODE_EMPTY,
                    Constants.Logs.FIELD_EMAIL + Constants.Logs.MSG_REQUIRED);
        } else if (!email.matches(Constants.Logs.EMAIL_REGEX)) {
            errors.rejectValue(Constants.Logs.FIELD_EMAIL,
                    Constants.Logs.FIELD_EMAIL + Constants.Logs.CODE_INVALID,
                    Constants.Logs.MSG_EMAIL_INVALID);
        }
    }

    private void validatePhoneNumber(String phoneNumber, Errors errors) {
        if (isBlank(phoneNumber)) {
            errors.rejectValue(Constants.Logs.FIELD_PHONE,
                    Constants.Logs.FIELD_PHONE + Constants.Logs.CODE_EMPTY,
                    Constants.Logs.FIELD_PHONE + Constants.Logs.MSG_REQUIRED);
        } else if (!phoneNumber.matches(Constants.Logs.ONLY_NUMBERS_REGEX)) {
            errors.rejectValue(Constants.Logs.FIELD_PHONE,
                    Constants.Logs.FIELD_PHONE + Constants.Logs.CODE_INVALID,
                    Constants.Logs.MSG_PHONE_INVALID);
        }
    }

    private void validateBirthDate(String birthDate, Errors errors) {
        if (isBlank(birthDate)) {
            errors.rejectValue(Constants.Logs.FIELD_BIRTH_DATE,
                    Constants.Logs.FIELD_BIRTH_DATE + Constants.Logs.CODE_EMPTY,
                    Constants.Logs.FIELD_BIRTH_DATE + Constants.Logs.MSG_REQUIRED);
        } else {
            try {
                DateUtils.parseToStandardDate(birthDate);
            } catch (IllegalArgumentException e) {
                errors.rejectValue(
                        Constants.Logs.FIELD_BIRTH_DATE,
                        Constants.Logs.FIELD_BIRTH_DATE + Constants.Logs.CODE_INVALID,
                        Constants.Logs.MSG_DATE_INVALID
                );
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
