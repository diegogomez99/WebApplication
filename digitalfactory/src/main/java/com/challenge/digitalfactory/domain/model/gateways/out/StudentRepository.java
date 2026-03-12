package com.challenge.digitalfactory.domain.model.gateways.out;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.model.StudentData;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface StudentRepository {
    Mono<Student> save(StudentData student);
    Flux<Student> getAll();
    Flux<Student> getByFirstName(String firstName);
    Flux<Student> getByActive(Boolean active);
}
