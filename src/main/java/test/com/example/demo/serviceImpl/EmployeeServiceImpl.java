package test.com.example.demo.serviceImpl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import test.com.example.demo.dto.EmployeeRequestDto;
import test.com.example.demo.dto.EmployeeResponseDto;
import test.com.example.demo.exception.DuplicateResourceException;
import test.com.example.demo.exception.ResourceNotFoundException;
import test.com.example.demo.model.Employee;
import test.com.example.demo.repository.EmployeeRepository;
import test.com.example.demo.service.EmployeeService;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Entity to Response DTO
    private EmployeeResponseDto mapToResponse(Employee employee) {
        return new EmployeeResponseDto(
                employee.getEmpId(),
                employee.getEmpName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary()
        );
    }

    // Request DTO to Entity
    private Employee mapToEntity(EmployeeRequestDto request) {
        Employee employee = new Employee();

        employee.setEmpName(request.getEmpName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        return employee;
    }

    private Employee getEmployeeOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Employee not found with ID: " + id
                    ));
    }

    @Override
    public EmployeeResponseDto createEmployee(
            EmployeeRequestDto request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists: " + request.getEmail()
            );
        }

        Employee employee = mapToEntity(request);

        Employee savedEmployee = repository.save(employee);

        return mapToResponse(savedEmployee);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDto> getAllEmployees() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponseDto getEmployeeById(Long id) {

        Employee employee = getEmployeeOrThrow(id);

        return mapToResponse(employee);
    }

    @Override
    public EmployeeResponseDto updateEmployee(
            Long id, EmployeeRequestDto request) {

        Employee employee = getEmployeeOrThrow(id);

        if (!employee.getEmail().equalsIgnoreCase(request.getEmail())
                && repository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists: " + request.getEmail()
            );
        }

        employee.setEmpName(request.getEmpName());
        employee.setEmail(request.getEmail());
        employee.setDepartment(request.getDepartment());
        employee.setSalary(request.getSalary());

        Employee updatedEmployee = repository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeOrThrow(id);

        repository.delete(employee);
    }
}
