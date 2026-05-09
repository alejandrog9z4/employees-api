package com.example.employees.service;

import com.example.employees.exception.EmployeeBadRequestException;
import com.example.employees.exception.EmployeeCustomsExceptions;
import com.example.employees.mapper.EmployeeMapper;
import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.model.entity.Employee;
import com.example.employees.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeServiceImp implements IEmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper mapper;

    @Override
    @Transactional(readOnly=true)
    public EmployeeResponseDto findEmployeeById(Integer id) {
        if (id == null || id <= 0) {
            throw new EmployeeBadRequestException("Employee id must be a positive number");
        }

        Employee employee = employeeRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EmployeeCustomsExceptions(id));
        log.info("Employee found by id={}", id);
        return mapper.toResponse(employee);
    }

    @Override
    @Transactional(readOnly=true)
    public List<EmployeeResponseDto> findAll() {
        log.info("Fetching all employees");
        return employeeRepository.findByActiveTrue()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<EmployeeResponseDto> saveEmployees(List<EmployeeRequestDto> employees) {
        if (employees == null || employees.isEmpty()) {
            throw new EmployeeBadRequestException("Employees payload cannot be empty");
        }

        List<Employee> employeesData = employees.stream().map(mapper::toEntity).toList();
        log.info("Creating {} employee record(s)", employeesData.size());
        return employeeRepository.saveAll(employeesData)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponseDto updateEmployee(Integer id, EmployeeRequestDto employeeUpdated) {
        if (id == null || id <= 0) {
            throw new EmployeeBadRequestException("Employee id is required to update an employee");
        }

        if (employeeUpdated == null) {
            throw new EmployeeBadRequestException("Employee payload is required");
        }

        Employee existing = employeeRepository.findByIdAndActiveTrue(id).orElseThrow(() -> new EmployeeCustomsExceptions(id));
        Employee updated = mapper.toEntity(employeeUpdated);
        updated.setId(existing.getId());
        updated.setCreatedAt(existing.getCreatedAt());
        Employee saved = employeeRepository.save(updated);
        log.info("Employee updated id={}", id);
        return mapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteEmployeeById(Integer id) {
        if (id == null || id <= 0) {
            throw new EmployeeBadRequestException("Employee id must be a positive number");
        }

        Employee employee = employeeRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() -> new EmployeeCustomsExceptions(id));
        employee.setActive(false);
        employeeRepository.save(employee);
        log.info("Employee soft-deleted id={} (active=false)", id);
    }

    @Override
    @Transactional(readOnly=true)
    public List<EmployeeResponseDto> findEmployeeByName(String name) {
        if (name == null || name.isBlank()) {
            throw new EmployeeBadRequestException("Employee name cannot be empty");
        }

        String normalizedName = decodeAndNormalize(name);
        String searchPattern = buildSearchPattern(normalizedName);
        log.info(searchPattern);
        List<EmployeeResponseDto> result = employeeRepository
                .findByFullNameContainingIgnoreCase('%'+searchPattern+'%')
                .stream()
                .map(mapper::toResponse)
                .toList();

        if (result.isEmpty()) {
            throw new EmployeeCustomsExceptions("Employee not found with name: " + normalizedName);
        }

        log.info("Employee search by name='{}' found {} record(s)", normalizedName, result.size());
        return result;
    }

    private String decodeAndNormalize(String rawName) {
        String decoded;
        try {
            decoded = URLDecoder.decode(rawName, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException ex) {
            decoded = rawName;
        }
        return decoded.toLowerCase(Locale.ROOT).trim().replaceAll("\\s+", " ");
    }

    private String buildSearchPattern(String normalizedName) {
        List<String> tokens = Arrays.stream(normalizedName.split("\\s+"))
                .filter(token -> !token.isBlank())
                .toList();
        return String.join("%", tokens);
    }
}
