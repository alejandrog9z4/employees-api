package com.example.employees.mapper;

import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.entity.Employee;
import com.example.employees.model.enums.Sex;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EmployeeMapperTest {

    private final EmployeeMapper mapper = new EmployeeMapper();

    @Test
    void toEntity_shouldMapRequestToEntity() {
        EmployeeRequestDto request = EmployeeRequestDto.builder()
                .firstName("Juan")
                .middleName("Carlos")
                .lastName("Perez")
                .secondLastName("Lopez")
                .age(30)
                .sex(Sex.MALE)
                .birthDate(LocalDate.of(1996, 1, 1))
                .position("Dev")
                .active(true)
                .build();

        Employee result = mapper.toEntity(request);

        assertEquals("Juan", result.getFirstName());
        assertEquals("Carlos", result.getMiddleName());
        assertEquals("Perez", result.getLastName());
        assertEquals("Lopez", result.getSecondLastName());
        assertEquals(30, result.getAge());
        assertEquals(Sex.MALE, result.getSex());
        assertEquals(LocalDate.of(1996, 1, 1), result.getBirthDate());
        assertEquals("Dev", result.getPosition());
        assertEquals(true, result.getActive());
    }

    @Test
    void toResponse_shouldMapEntityToResponse() {
        Employee employee = Employee.builder()
                .id(2)
                .firstName("Ana")
                .middleName("Maria")
                .lastName("Diaz")
                .secondLastName("Ruiz")
                .age(25)
                .sex(Sex.FEMALE)
                .birthDate(LocalDate.of(2000, 2, 2))
                .position("QA")
                .createdAt(LocalDateTime.of(2024, 1, 1, 10, 0))
                .active(false)
                .build();

        EmployeeResponseDto result = mapper.toResponse(employee);

        assertEquals(2, result.getId());
        assertEquals("Ana", result.getFirstName());
        assertEquals("Maria", result.getMiddleName());
        assertEquals("Diaz", result.getLastName());
        assertEquals("Ruiz", result.getSecondLastName());
        assertEquals(25, result.getAge());
        assertEquals(Sex.FEMALE, result.getSex());
        assertEquals(LocalDate.of(2000, 2, 2), result.getBirthDate());
        assertEquals("QA", result.getPosition());
        assertEquals(LocalDateTime.of(2024, 1, 1, 10, 0), result.getCreatedAt());
        assertEquals(false, result.getActive());
    }
}
