package com.challenge.digitalfactory.infrastructure.entrypoints.dto.response;

import lombok.Builder;
import lombok.extern.jackson.Jacksonized;

@Jacksonized
@Builder(toBuilder = true)
public record StudentResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String age
) {}
