package com.challenge.digitalfactory.util.validator;

import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class CreateStudentValidatorHandler {

    private final Validator validator = new CreateStudentRequestValidator();

    public Mono<CreateStudentRequest> validate(CreateStudentRequest request) {
        Errors errors = new BeanPropertyBindingResult(request, CreateStudentRequest.class.getName());

        validator.validate(request, errors);

        if (errors.hasErrors()) {
            return Mono.error(new IllegalArgumentException(errors.getAllErrors().toString()));
        }

        return Mono.just(request);
    }
}
