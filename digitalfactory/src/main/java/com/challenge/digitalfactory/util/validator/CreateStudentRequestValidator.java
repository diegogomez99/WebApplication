package com.challenge.digitalfactory.util.validator;

import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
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
            errors.rejectValue("firstName", "firstName.empty", "firstName is required");
        }
    }

    private void validateLastName(String lastName, Errors errors) {
        if (isBlank(lastName)) {
            errors.reject("lastName.empty", "lastName is required");
        }
    }

    private void validateEmail(String email, Errors errors) {
        if (isBlank(email)) {
            errors.rejectValue("email", "email.empty", "email is required");
        } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            errors.rejectValue("email", "email.invalid", "email must be valid");
        }
    }

    private void validatePhoneNumber(String phoneNumber, Errors errors) {
        if (isBlank(phoneNumber)) {
            errors.rejectValue("phoneNumber", "phoneNumber.empty", "phoneNumber is required");
        } else if (!phoneNumber.matches("\\d+")) {
            errors.rejectValue("phoneNumber", "phoneNumber.invalid", "phoneNumber must contain only numbers");
        }
    }

    private void validateBirthDate(String birthDate, Errors errors) {
        if (isBlank(birthDate)) {
            errors.rejectValue("dateOfBirth", "dateOfBirth.empty", "dateOfBirth is required");
        } else {
            try {
                DateUtils.parseToStandardDate(birthDate);
            } catch (IllegalArgumentException e) {
                errors.rejectValue(
                        "dateOfBirth",
                        "dateOfBirth.invalid",
                        "dateOfBirth must be a valid date (supported formats: yyyy-MM-dd, dd-MM-yyyy, dd/MM/yyyy, yyyy/MM/dd)"
                );
            }
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
