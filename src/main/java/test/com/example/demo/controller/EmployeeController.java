package test.com.example.demo.controller;

import jakarta.validation.Valid;
import test.com.example.demo.dto.EmployeeRequestDto;
import test.com.example.demo.dto.EmployeeResponseDto;
import test.com.example.demo.response.ApiResponse;
import test.com.example.demo.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDto>>
            createEmployee(@Valid @RequestBody EmployeeRequestDto request) {

        EmployeeResponseDto response =
                employeeService.createEmployee(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Employee created successfully",
                        response
                ));
    }

    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDto>>>
            getAllEmployees() {

        List<EmployeeResponseDto> employees =
                employeeService.getAllEmployees();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Employees fetched successfully",
                        employees
                )
        );
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>>
            getEmployeeById(@PathVariable Long id) {

        EmployeeResponseDto response =
                employeeService.getEmployeeById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Employee fetched successfully",
                        response
                )
        );
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDto>>
            updateEmployee(
                    @PathVariable Long id,
                    @Valid @RequestBody EmployeeRequestDto request) {

        EmployeeResponseDto response =
                employeeService.updateEmployee(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Employee updated successfully",
                        response
                )
        );
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>
            deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Employee deleted successfully",
                        null
                )
        );
    }
}
