package com.example.employees.mapper;

import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {
    public Employee toEntity(EmployeeRequestDto employeeRequest){
        return Employee.builder()
                .firstName(employeeRequest.getFirstName())
                .middleName(employeeRequest.getMiddleName())
                .lastName(employeeRequest.getLastName())
                .secondLastName(employeeRequest.getSecondLastName())
                .age(employeeRequest.getAge())
                .sex(employeeRequest.getSex())
                .position(employeeRequest.getPosition())
                .birthDate(employeeRequest.getBirthDate())
                .active(employeeRequest.getActive())
                .build();
    }

    public EmployeeResponseDto toResponse(Employee employee){
        return EmployeeResponseDto.builder()
                .firstName(employee.getFirstName())
                .middleName(employee.getMiddleName())
                .lastName(employee.getLastName())
                .secondLastName(employee.getSecondLastName())
                .age(employee.getAge())
                .active(employee.getActive())
                .position(employee.getPosition())
                .id(employee.getId())
                .createdAt(employee.getCreatedAt())
                .birthDate(employee.getBirthDate())
                .sex(employee.getSex())
                .build();
    }
}
