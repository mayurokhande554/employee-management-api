package test.com.example.demo.service;

import java.util.List;

import test.com.example.demo.dto.EmployeeRequestDto;
import test.com.example.demo.dto.EmployeeResponseDto;

public interface EmployeeService {

	 EmployeeResponseDto createEmployee(EmployeeRequestDto request);

	    List<EmployeeResponseDto> getAllEmployees();

	    EmployeeResponseDto getEmployeeById(Long id);

	    EmployeeResponseDto updateEmployee(
	            Long id, EmployeeRequestDto request);

	    void deleteEmployee(Long id);
}
