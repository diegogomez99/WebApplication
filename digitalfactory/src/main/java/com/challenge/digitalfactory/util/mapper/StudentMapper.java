package com.challenge.digitalfactory.util.mapper;

import com.challenge.digitalfactory.domain.model.Student;
import com.challenge.digitalfactory.domain.model.StudentData;
import com.challenge.digitalfactory.infrastructure.drivenadapters.mysql.student.StudentEntity;
import com.challenge.digitalfactory.infrastructure.entrypoints.dto.request.CreateStudentRequest;
import com.challenge.digitalfactory.infrastructure.entrypoints.dto.response.StudentResponse;
import com.challenge.digitalfactory.util.DateUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.Period;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentMapper MAPPER = Mappers.getMapper(StudentMapper.class);

    @Mapping(source = "dateOfBirth", target = "dateOfBirth", qualifiedByName = "parseBirthDate")
    StudentData toStudentData(CreateStudentRequest request);

    @Mapping(source = "dateOfBirth", target = "age", qualifiedByName = "calculateAge")
    StudentResponse toStudentResponse(Student student);

    @Mapping(target = "active", expression = "java(true)")
    StudentEntity toEntity(StudentData data);

    Student toDomain(StudentEntity entity);

    @Named("parseBirthDate")
    default LocalDate parseBirthDate(String birthDate) {
        return DateUtils.parseToStandardDate(birthDate);
    }

    @Named("calculateAge")
    default String calculateAge(LocalDate birthDate) {
        return String.valueOf(
                Period.between(birthDate, LocalDate.now()).getYears()
        );
    }
}
