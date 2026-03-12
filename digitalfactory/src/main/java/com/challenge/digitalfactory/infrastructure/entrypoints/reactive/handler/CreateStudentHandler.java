package com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.usecase.StudentUseCase;
import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import com.challenge.digitalfactory.util.Constants;
import com.challenge.digitalfactory.util.mapper.StudentMapper;
import com.challenge.digitalfactory.util.validator.CreateStudentValidatorHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j
public class CreateStudentHandler {
    private final StudentUseCase studentUseCase;
    private final CreateStudentValidatorHandler requestValidator;

    public Mono<ServerResponse> saveStudent(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(CreateStudentRequest.class)
                .flatMap(requestValidator::validate)
                .flatMap(this::handleCreateStudent)
                .onErrorResume(IllegalArgumentException.class,
                        error -> buildErrorResponse(HttpStatus.BAD_REQUEST, error))
                .onErrorResume(RuntimeException.class,
                        error -> buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, error));
    }

    private Mono<ServerResponse> handleCreateStudent(CreateStudentRequest request) {
        return studentUseCase.createStudent(StudentMapper.MAPPER.toStudentData(request))
                .flatMap(this::buildResponse);
    }

    private Mono<ServerResponse> buildErrorResponse(HttpStatus status, Throwable error) {
        log.error(Constants.Logs.ERROR_OCCURRED, error.getMessage());
        return ServerResponse.status(status).bodyValue(error.getMessage());
    }

    private Mono<ServerResponse> buildResponse(Student student) {
        return ServerResponse.status(HttpStatus.CREATED)
                .bodyValue(StudentMapper.MAPPER.toStudentResponse(student));
    }
}
