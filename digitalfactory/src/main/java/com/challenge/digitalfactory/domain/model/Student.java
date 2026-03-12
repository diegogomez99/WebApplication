package com.challenge.digitalfactory.domain.model;

import lombok.Builder;

import java.time.LocalDate;

@Builder(toBuilder = true)
public record Student(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Boolean active,
        LocalDate dateOfBirth
) {}
