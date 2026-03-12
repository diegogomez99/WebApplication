package com.challenge.digitalfactory.infrastructure.entrypoints.dto.request;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record CreateStudentRequest(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String dateOfBirth
) {}
