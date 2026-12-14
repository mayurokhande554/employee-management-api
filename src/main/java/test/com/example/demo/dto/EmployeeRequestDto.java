package test.com.example.demo.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmployeeRequestDto {
	
	@NotBlank(message="Employee Name is Required")
	@Email(message = "Please Enter a valid mail")
	private String empName;
	
	 @NotBlank(message = "Email is required")
	 @Email(message = "Please enter a valid email")
	 private String email;
	
	@NotBlank(message = "Department is required")
    private String department;
	
	@NotNull(message = "Salary is required")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "Salary must be greater than zero")
    private BigDecimal salary;

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	 public String getEmail() {
	        return email;
	 }

	    public void setEmail(String email) {
	        this.email = email;
	 }
	    
	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public BigDecimal getSalary() {
		return salary;
	}

	public void setSalary(BigDecimal salary) {
		this.salary = salary;
	}
	
	
	

}
