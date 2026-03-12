package com.challenge.digitalfactory.application.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "com.challenge.digitalfactory.domain.usecase",
               useDefaultFilters = false,
               includeFilters = @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$"))
public class UseCasesConfig {
}
