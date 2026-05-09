package com.example.employees.controller;

import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.enums.Sex;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.employees.service.IEmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeControllerTest {

    @Mock
    private IEmployeeService employeeService;
    @Mock
    private ObjectMapper objectMapper;
    @InjectMocks
    private EmployeeController controller;

    @Test
    void findAllEmployees_shouldReturn200() {
        when(employeeService.findAll()).thenReturn(List.of(buildResponse(1)));

        var response = controller.findAllEmployees();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void findEmployeeById_shouldReturn200() {
        when(employeeService.findEmployeeById(1)).thenReturn(buildResponse(1));

        var response = controller.findEmployeeById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getId());
    }

    @Test
    void findEmployeeByName_shouldReturn200() {
        when(employeeService.findEmployeeByName("juan")).thenReturn(List.of(buildResponse(2)));

        var response = controller.findEmployeeByName("juan");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().get(0).getId());
    }

    @Test
    void saveEmployee_shouldReturnCreatedData() throws Exception {
        EmployeeRequestDto request = buildRequest();
        JsonNode payload = new ObjectMapper().readTree("{\"firstName\":\"Juan\"}");
        when(objectMapper.treeToValue(payload, EmployeeRequestDto.class)).thenReturn(request);
        when(employeeService.saveEmployees(any())).thenReturn(List.of(buildResponse(3)));

        var response = controller.saveEmployee(payload);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals(3, response.getBody().get(0).getId());
    }

    @Test
    void updateEmployee_shouldReturn200() {
        EmployeeRequestDto request = buildRequest();
        when(employeeService.updateEmployee(4, request)).thenReturn(buildResponse(4));

        var response = controller.updateEmployee(4, request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(4, response.getBody().getId());
    }

    @Test
    void deleteEmployeeById_shouldCallService() {
        doNothing().when(employeeService).deleteEmployeeById(5);

        controller.deleteEmployeeById(5);
    }

    private EmployeeRequestDto buildRequest() {
        return EmployeeRequestDto.builder()
                .firstName("Juan")
                .middleName("Carlos")
                .lastName("Perez")
                .secondLastName("Lopez")
                .age(30)
                .sex(Sex.MALE)
                .birthDate(LocalDate.of(1995, 1, 1))
                .position("Dev")
                .active(true)
                .build();
    }

    private EmployeeResponseDto buildResponse(int id) {
        return EmployeeResponseDto.builder()
                .id(id)
                .firstName("Juan")
                .middleName("Carlos")
                .lastName("Perez")
                .secondLastName("Lopez")
                .age(30)
                .sex(Sex.MALE)
                .birthDate(LocalDate.of(1995, 1, 1))
                .position("Dev")
                .createdAt(LocalDateTime.of(2024, 1, 1, 10, 0))
                .active(true)
                .build();
    }
}
