package com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler;

import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import com.challenge.digitalfactory.util.validator.CreateStudentValidatorHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

class CreateStudentValidatorHandlerTest {

    private final CreateStudentValidatorHandler validatorHandler = new CreateStudentValidatorHandler();

    @Test
    @DisplayName("Should return Mono with request when validation passes")
    void validateSuccess() {
        CreateStudentRequest request = CreateStudentRequest.builder()
                .firstName("Diego")
                .lastName("Gomez")
                .email("diego@example.com")
                .phoneNumber("123456789")
                .dateOfBirth("2000-01-01")
                .build();

        StepVerifier.create(validatorHandler.validate(request))
                .expectNext(request)
                .verifyComplete();
    }

    @Test
    @DisplayName("Should return Mono error when validation fails (empty fields)")
    void validateFailure() {
        CreateStudentRequest request = CreateStudentRequest.builder().build(); // Todo vacío

        StepVerifier.create(validatorHandler.validate(request))
                .expectError(IllegalArgumentException.class)
                .verify();
    }
}