package com.challenge.digitalfactory.domain.usecase;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.model.StudentData;
import com.challenge.digitalfactory.domain.model.gateways.in.StudentGateway;
import com.challenge.digitalfactory.domain.model.gateways.out.StudentRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class StudentUseCase implements StudentGateway {
    private final StudentRepository repository;

    @Override
    public Mono<Student> createStudent(StudentData data) {
        return repository.save(data);
    }

    @Override
    public Flux<Student> getStudents(Boolean active, String name) {
        if (active != null) {
            return repository.getByActive(active);
        }

        if (name != null) {
            return repository.getByFirstName(name);
        }

        return repository.getAll();
    }

    @Override
    public Flux<Student> getAllStudents() {
        return repository.getAll();
    }

    @Override
    public Flux<Student> getStudentsByFirstName(String firstName) {
        return repository.getByFirstName(firstName);
    }

    @Override
    public Flux<Student> getStudentsByActiveStatus(Boolean active) {
        return repository.getByActive(active);
    }
}
