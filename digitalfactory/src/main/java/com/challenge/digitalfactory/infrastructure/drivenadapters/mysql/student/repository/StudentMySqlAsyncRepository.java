package com.challenge.digitalfactory.infrastructure.drivenadapters.mysql.student.repository;

import com.challenge.digitalfactory.infrastructure.drivenadapters.mysql.student.StudentEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface StudentMySqlAsyncRepository extends R2dbcRepository<StudentEntity, Long> {
    Flux<StudentEntity> findAllByFirstName(String name);
    Flux<StudentEntity> findAllByActive(Boolean active);
}
