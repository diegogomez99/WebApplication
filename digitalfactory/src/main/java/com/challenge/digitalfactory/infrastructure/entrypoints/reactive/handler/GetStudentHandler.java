package com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.usecase.StudentUseCase;
import com.challenge.digitalfactory.infrastructure.entrypoints.dto.response.StudentResponse;
import com.challenge.digitalfactory.util.Constants;
import com.challenge.digitalfactory.util.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class GetStudentHandler {

    private final StudentUseCase studentUseCase;

    public Mono<ServerResponse> getStudents(ServerRequest request) {
        Boolean active = request.queryParam("active")
                .map(Boolean::valueOf)
                .orElse(null);
        String name = request.queryParam("name")
                .orElse(null);

        Flux<StudentResponse> responseFlux = studentUseCase.getStudents(active, name)
                .map(StudentMapper.MAPPER::toStudentResponse);

        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(responseFlux, StudentResponse.class)
                .onErrorResume(RuntimeException.class,
                        error -> buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, error));
    }

    private Mono<ServerResponse> buildErrorResponse(HttpStatus status, Throwable error) {
        log.error(Constants.Logs.ERROR_OCCURRED, error.getMessage());
        return ServerResponse.status(status).bodyValue(error.getMessage());
    }
}