package com.challenge.digitalfactory.infrastructure.drivenadapters.mysql.student.repository.impl;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.model.StudentData;
import com.challenge.digitalfactory.domain.model.enums.EnumResponses;
import com.challenge.digitalfactory.domain.model.exception.GettingException;
import com.challenge.digitalfactory.domain.model.exception.SavingException;
import com.challenge.digitalfactory.domain.model.gateways.out.StudentRepository;
import com.challenge.digitalfactory.infrastructure.drivenadapters.mysql.student.repository.StudentMySqlAsyncRepository;
import com.challenge.digitalfactory.util.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class StudentRepositoryImpl implements StudentRepository {
    @Autowired
    private StudentMySqlAsyncRepository repository;

    @Override
    public Mono<Student> save(StudentData student) {
        return repository.save(StudentMapper.MAPPER.toEntity(student))
                .map(StudentMapper.MAPPER::toDomain)
                .onErrorMap(Exception.class, e -> new SavingException(
                        "Error Saving Students: " + (e.getMessage() == null ? EnumResponses.ERROR_001.getMessage() : e.getMessage()))
                );
    }

    @Override
    public Flux<Student> getAll() {
        return repository.findAll()
                .map(StudentMapper.MAPPER::toDomain)
                .onErrorMap(Exception.class, e -> new GettingException(
                        "Error Getting Students: " + (e.getMessage() == null ? EnumResponses.ERROR_002.getMessage() : e.getMessage()))
                );
    }

    @Override
    public Flux<Student> getByFirstName(String firstName) {
        return repository.findAllByFirstName(firstName)
                .map(StudentMapper.MAPPER::toDomain)
                .onErrorMap(Exception.class, e -> new GettingException(
                        "Error Getting Students: " + (e.getMessage() == null ? EnumResponses.ERROR_002.getMessage() : e.getMessage()))
                );
    }

    @Override
    public Flux<Student> getByActive(Boolean active) {
        return repository.findAllByActive(active)
                .map(StudentMapper.MAPPER::toDomain)
                .onErrorMap(Exception.class, e -> new GettingException(
                        "Error Getting Students: " + (e.getMessage() == null ? EnumResponses.ERROR_002.getMessage() : e.getMessage()))
                );
    }
}
