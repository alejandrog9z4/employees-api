package com.example.employees.service;

import com.example.employees.exception.EmployeeBadRequestException;
import com.example.employees.exception.EmployeeCustomsExceptions;
import com.example.employees.mapper.EmployeeMapper;
import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.entity.Employee;
import com.example.employees.model.enums.Sex;
import com.example.employees.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImpTest {

    @Mock
    private EmployeeRepository employeeRepository;
    @Mock
    private EmployeeMapper mapper;
    @InjectMocks
    private EmployeeServiceImp service;

    @Test
    void findEmployeeById_shouldThrowBadRequestWhenIdInvalid() {
        assertThrows(EmployeeBadRequestException.class, () -> service.findEmployeeById(0));
    }

    @Test
    void findEmployeeById_shouldThrowNotFoundWhenEmployeeDoesNotExist() {
        when(employeeRepository.findByIdAndActiveTrue(10)).thenReturn(Optional.empty());
        assertThrows(EmployeeCustomsExceptions.class, () -> service.findEmployeeById(10));
    }

    @Test
    void findEmployeeById_shouldReturnEmployeeWhenFound() {
        Employee employee = Employee.builder().id(1).firstName("Juan").build();
        EmployeeResponseDto response = EmployeeResponseDto.builder().id(1).firstName("Juan").lastName("A").secondLastName("B").sex(Sex.MALE).birthDate(LocalDate.of(1990, 1, 1)).position("Dev").active(true).build();
        when(employeeRepository.findByIdAndActiveTrue(1)).thenReturn(Optional.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        EmployeeResponseDto result = service.findEmployeeById(1);

        assertEquals(1, result.getId());
    }

    @Test
    void findAll_shouldMapAllEmployees() {
        Employee e1 = Employee.builder().id(1).build();
        Employee e2 = Employee.builder().id(2).build();
        EmployeeResponseDto r1 = EmployeeResponseDto.builder().id(1).firstName("A").lastName("A").secondLastName("A").sex(Sex.MALE).birthDate(LocalDate.of(1991, 1, 1)).position("1").active(true).build();
        EmployeeResponseDto r2 = EmployeeResponseDto.builder().id(2).firstName("B").lastName("B").secondLastName("B").sex(Sex.FEMALE).birthDate(LocalDate.of(1992, 1, 1)).position("2").active(true).build();
        when(employeeRepository.findByActiveTrue()).thenReturn(List.of(e1, e2));
        when(mapper.toResponse(e1)).thenReturn(r1);
        when(mapper.toResponse(e2)).thenReturn(r2);

        List<EmployeeResponseDto> result = service.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void saveEmployees_shouldThrowBadRequestWhenPayloadEmpty() {
        assertThrows(EmployeeBadRequestException.class, () -> service.saveEmployees(List.of()));
    }

    @Test
    void saveEmployees_shouldPersistAndMap() {
        EmployeeRequestDto request = EmployeeRequestDto.builder()
                .firstName("A")
                .lastName("B")
                .secondLastName("C")
                .sex(Sex.OTHER)
                .birthDate(LocalDate.of(1999, 1, 1))
                .position("X")
                .age(30)
                .active(true)
                .build();
        Employee entity = Employee.builder().build();
        Employee saved = Employee.builder().id(5).build();
        EmployeeResponseDto response = EmployeeResponseDto.builder().id(5).firstName("A").lastName("B").secondLastName("C").sex(Sex.OTHER).birthDate(LocalDate.of(1999, 1, 1)).position("X").active(true).build();

        when(mapper.toEntity(request)).thenReturn(entity);
        when(employeeRepository.saveAll(List.of(entity))).thenReturn(List.of(saved));
        when(mapper.toResponse(saved)).thenReturn(response);

        List<EmployeeResponseDto> result = service.saveEmployees(List.of(request));

        assertEquals(1, result.size());
        assertEquals(5, result.get(0).getId());
    }

    @Test
    void updateEmployee_shouldThrowBadRequestWhenMissingId() {
        assertThrows(EmployeeBadRequestException.class, () -> service.updateEmployee(null, EmployeeRequestDto.builder().build()));
    }

    @Test
    void updateEmployee_shouldThrowNotFoundWhenNoEmployee() {
        when(employeeRepository.findByIdAndActiveTrue(2)).thenReturn(Optional.empty());
        assertThrows(EmployeeCustomsExceptions.class, () -> service.updateEmployee(2, EmployeeRequestDto.builder().build()));
    }

    @Test
    void updateEmployee_shouldUpdateWhenFound() {
        EmployeeRequestDto request = EmployeeRequestDto.builder()
                .firstName("A")
                .lastName("A")
                .secondLastName("A")
                .sex(Sex.OTHER)
                .birthDate(LocalDate.of(1990, 1, 1))
                .position("x")
                .age(20)
                .active(true)
                .build();
        Employee existing = Employee.builder().id(2).createdAt(LocalDateTime.of(2020, 1, 1, 1, 1)).build();
        Employee toSave = Employee.builder().build();
        Employee saved = Employee.builder().id(2).createdAt(LocalDateTime.of(2020, 1, 1, 1, 1)).build();
        EmployeeResponseDto response = EmployeeResponseDto.builder().id(2).firstName("A").lastName("A").secondLastName("A").sex(Sex.OTHER).birthDate(LocalDate.of(1990, 1, 1)).position("x").active(true).build();
        when(employeeRepository.findByIdAndActiveTrue(2)).thenReturn(Optional.of(existing));
        when(mapper.toEntity(request)).thenReturn(toSave);
        when(employeeRepository.save(toSave)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(response);

        EmployeeResponseDto result = service.updateEmployee(2, request);

        assertEquals(2, result.getId());
    }

    @Test
    void deleteEmployeeById_shouldThrowBadRequestWhenIdInvalid() {
        assertThrows(EmployeeBadRequestException.class, () -> service.deleteEmployeeById(null));
    }

    @Test
    void deleteEmployeeById_shouldThrowNotFoundWhenMissing() {
        when(employeeRepository.findByIdAndActiveTrue(3)).thenReturn(Optional.empty());
        assertThrows(EmployeeCustomsExceptions.class, () -> service.deleteEmployeeById(3));
    }

    @Test
    void deleteEmployeeById_shouldSoftDeleteWhenFound() {
        Employee employee = Employee.builder().id(3).build();
        when(employeeRepository.findByIdAndActiveTrue(3)).thenReturn(Optional.of(employee));

        service.deleteEmployeeById(3);

        assertEquals(false, employee.getActive());
        verify(employeeRepository).save(employee);
    }

    @Test
    void findEmployeeByName_shouldThrowBadRequestWhenBlank() {
        assertThrows(EmployeeBadRequestException.class, () -> service.findEmployeeByName(" "));
    }

    @Test
    void findEmployeeByName_shouldThrowNotFoundWhenNoMatches() {
        when(employeeRepository.findByFullNameContainingIgnoreCase("%nobody%")).thenReturn(List.of());
        assertThrows(EmployeeCustomsExceptions.class, () -> service.findEmployeeByName("nobody"));
    }

    @Test
    void findEmployeeByName_shouldReturnMatches() {
        Employee employee = Employee.builder().id(7).firstName("Juan").lastName("Perez").secondLastName("Quintero").active(true).build();
        EmployeeResponseDto response = EmployeeResponseDto.builder().id(7).firstName("Juan").lastName("P").secondLastName("Q").sex(Sex.MALE).birthDate(LocalDate.of(1990, 1, 1)).position("x").active(true).build();
        when(employeeRepository.findByFullNameContainingIgnoreCase("%juan%")).thenReturn(List.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        List<EmployeeResponseDto> result = service.findEmployeeByName("juan");

        assertEquals(1, result.size());
        assertEquals(7, result.get(0).getId());
    }

    @Test
    void findEmployeeByName_shouldSplitTermsAndMatchInOrder() {
        Employee employee = Employee.builder().id(8).firstName("Alejandro").middleName("Ivan").lastName("Agudino").secondLastName("Zamora").active(true).build();
        EmployeeResponseDto response = EmployeeResponseDto.builder().id(8).firstName("Alejandro").lastName("Agudino").secondLastName("Zamora").sex(Sex.MALE).birthDate(LocalDate.of(1990, 1, 1)).position("x").active(true).build();
        when(employeeRepository.findByFullNameContainingIgnoreCase("%alejandro%agudino%zamora%")).thenReturn(List.of(employee));
        when(mapper.toResponse(employee)).thenReturn(response);

        List<EmployeeResponseDto> result = service.findEmployeeByName("Alejandro Agudino Zamora");

        assertEquals(1, result.size());
        assertEquals(8, result.get(0).getId());
    }
}
