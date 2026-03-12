package com.challenge.digitalfactory.domain.model.gateways.in;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.model.StudentData;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentGateway {
    Mono<Student> createStudent(StudentData data);

    Flux<Student> getStudents(Boolean active, String name);

    Flux<Student> getAllStudents();

    Flux<Student> getStudentsByFirstName(String firstName);

    Flux<Student> getStudentsByActiveStatus(Boolean active);
}
