package com.challenge.digitalfactory.infrastructure.entrypoints.reactive;

import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler.CreateStudentHandler;
import com.challenge.digitalfactory.infrastructure.entrypoints.reactive.handler.GetStudentHandler;
import com.challenge.digitalfactory.util.Constants;
import com.challenge.digitalfactory.util.validator.CreateStudentValidatorHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.server.ServerResponse;

import static reactor.core.publisher.Mono.when;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;

@WebFluxTest
@ContextConfiguration(classes = {RouterRest.class}) // Solo cargamos el Router
class StudentRouterTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private CreateStudentHandler createStudentHandler;

    @MockitoBean
    private GetStudentHandler getStudentHandler;

    // --- Tests para CreateStudentHandler ---

    @Test
    @DisplayName("Given a valid student, when POST /students, then return 201 Created")
    void testCreateStudentSuccess() {
        // Given
        CreateStudentRequest validRequest = CreateStudentRequest.builder()
                .firstName("Diego").lastName("Gomez")
                .email("diego@test.com").phoneNumber("3001234567")
                .dateOfBirth("1995-05-10").build();

        given(createStudentHandler.saveStudent(any()))
                .willReturn(ServerResponse.status(HttpStatus.CREATED).build());

        // When & Then
        webTestClient.post()
                .uri(Constants.Endpoints.STUDENTS)
                .bodyValue(validRequest)
                .exchange()
                .expectStatus().isCreated();
    }

    @Test
    @DisplayName("Given an invalid request, when POST /students, then return 400 Bad Request")
    void testCreateStudentValidationFailure() {
        // Given
        CreateStudentRequest invalidRequest = CreateStudentRequest.builder()
                .firstName("Diego").email("correo-invalido").build();

        // IMPORTANTE: Incluso si falla, el mock debe devolver un Mono (aunque sea de error)
        given(createStudentHandler.saveStudent(any()))
                .willReturn(ServerResponse.status(HttpStatus.BAD_REQUEST)
                        .bodyValue("Validation Error Simulated"));

        // When & Then
        webTestClient.post()
                .uri(Constants.Endpoints.STUDENTS)
                .bodyValue(invalidRequest)
                .exchange()
                .expectStatus().isBadRequest();
    }

    // --- Tests para GetStudentHandler ---

    @Test
    @DisplayName("Given active and name params, when GET /students, then return 200 OK")
    void testGetStudentsSuccess() {
        // Given
        given(getStudentHandler.getStudents(any()))
                .willReturn(ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue("[]")); // Simulamos lista vacía

        // When & Then
        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(Constants.Endpoints.STUDENTS)
                        .queryParam("active", "true")
                        .queryParam("name", "Diego")
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON);
    }

    @Test
    @DisplayName("Given no params, when GET /students, then return 200 OK")
    void testGetStudentsWithoutParams() {
        // Given
        given(getStudentHandler.getStudents(any()))
                .willReturn(ServerResponse.ok().build());

        // When & Then
        webTestClient.get()
                .uri(Constants.Endpoints.STUDENTS)
                .exchange()
                .expectStatus().isOk();
    }
}