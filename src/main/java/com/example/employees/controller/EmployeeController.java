package com.example.employees.controller;

import com.example.employees.exception.ErrorResponse;
import com.example.employees.exception.EmployeeBadRequestException;
import com.example.employees.model.dto.EmployeeRequestDto;
import com.example.employees.model.dto.EmployeeResponseDto;
import com.example.employees.service.IEmployeeService;
import com.example.employees.utils.Constants;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

@RestController()
@RequestMapping(Constants.BASE_PATH)
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Employee", description = "Employee management API")
public class EmployeeController {

    private final IEmployeeService employeeService;
    private final ObjectMapper objectMapper;

    @Operation(summary = "Get all employees")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_200, description = Constants.DESC_LIST_ALL, content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = EmployeeResponseDto.class)))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping()
    public ResponseEntity<List<EmployeeResponseDto>> findAllEmployees() {
        List<EmployeeResponseDto> employees = employeeService.findAll();
        log.info("GET /employees -> {} result(s)", employees.size());
        return ResponseEntity.ok().body(employees);
    }

    @Operation(summary = "Get employee by id")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_200, description = Constants.DESC_FIND_BY_ID, content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeResponseDto.class))),
                    @ApiResponse(responseCode = Constants.HTTP_400, description = Constants.DESC_BAD_REQUEST, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_404, description = Constants.DESC_NOT_FOUND, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping(Constants.ID_PATH)
    public ResponseEntity<EmployeeResponseDto> findEmployeeById(@PathVariable Integer id){
        EmployeeResponseDto employee = employeeService.findEmployeeById(id);
        log.info("GET /employees/{} -> found", id);
        return ResponseEntity.ok().body(employee);
    }

    @Operation(summary = "Search employees by full name")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_200, description = Constants.DESC_LIST_ALL, content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = EmployeeResponseDto.class)))),
                    @ApiResponse(responseCode = Constants.HTTP_400, description = Constants.DESC_BAD_REQUEST, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_404, description = Constants.DESC_NOT_FOUND, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @GetMapping("/search")
    public ResponseEntity<List<EmployeeResponseDto>> findEmployeeByName(@RequestParam String name){
        List<EmployeeResponseDto> employees = employeeService.findEmployeeByName(name);
        log.info("GET /employees/search?name={} -> {} result(s)", name, employees.size());
        return ResponseEntity.ok(employees);
    }

    @Operation(summary = "Create employees")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_201, description = Constants.DESC_CREATE, content = @Content(mediaType = "application/json", array = @ArraySchema(schema = @Schema(implementation = EmployeeResponseDto.class)))),
                    @ApiResponse(responseCode = Constants.HTTP_400, description = Constants.DESC_BAD_REQUEST, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @PostMapping()
    public ResponseEntity<List<EmployeeResponseDto>> saveEmployee(@RequestBody JsonNode payload) {
        List<EmployeeRequestDto> employees;
        try {
            if (payload.isArray()) {
                employees = objectMapper.readerForListOf(EmployeeRequestDto.class).readValue(payload);
            } else {
                employees = List.of(objectMapper.treeToValue(payload, EmployeeRequestDto.class));
            }
        } catch (IOException ex) {
            throw new EmployeeBadRequestException("Invalid employee payload");
        }

        List<EmployeeResponseDto> created = employeeService.saveEmployees(employees);
        log.info("POST /employees -> created {} record(s)", created.size());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @Operation(summary = "Update employee by id")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_200, description = Constants.DESC_UPDATE, content = @Content(mediaType = "application/json", schema = @Schema(implementation = EmployeeResponseDto.class))),
                    @ApiResponse(responseCode = Constants.HTTP_400, description = Constants.DESC_BAD_REQUEST, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_404, description = Constants.DESC_NOT_FOUND, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @PutMapping(Constants.ID_PATH)
    public ResponseEntity<EmployeeResponseDto> updateEmployee(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeRequestDto requestDto) {
        EmployeeResponseDto updatedEmployee = employeeService.updateEmployee(id, requestDto);
        log.info("PUT /employees/{} -> updated", id);
        return ResponseEntity.ok(updatedEmployee);
    }

    @Operation(summary = "Delete employee by id")
    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = Constants.HTTP_204, description = Constants.DESC_DELETE),
                    @ApiResponse(responseCode = Constants.HTTP_400, description = Constants.DESC_BAD_REQUEST, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_404, description = Constants.DESC_NOT_FOUND, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class))),
                    @ApiResponse(responseCode = Constants.HTTP_500, description = Constants.DESC_INTERNAL_ERROR, content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
            }
    )
    @DeleteMapping(Constants.ID_PATH)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployeeById(@PathVariable Integer id){
        employeeService.deleteEmployeeById(id);
    }

}
