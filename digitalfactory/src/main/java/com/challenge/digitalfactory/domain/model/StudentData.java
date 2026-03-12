package com.challenge.digitalfactory.domain.model;

import lombok.Builder;

import java.time.LocalDate;

@Builder(toBuilder = true)
public record StudentData(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate dateOfBirth
) {}
