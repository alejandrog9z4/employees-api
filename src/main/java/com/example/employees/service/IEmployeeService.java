package com.example.employees.service;

import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.entity.Employee;

import java.util.List;

public interface IEmployeeService {

    EmployeeResponseDto findEmployeeById(Integer id);
    List<EmployeeResponseDto> findAll();
    List<EmployeeResponseDto> saveEmployees(List<EmployeeRequestDto> employees);
    EmployeeResponseDto updateEmployee(Integer id, EmployeeRequestDto employeeUpdated);
    void deleteEmployeeById(Integer id);
    List<EmployeeResponseDto> findEmployeeByName(String name);
}
