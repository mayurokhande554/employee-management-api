package test.com.example.demo.dto;

import java.math.BigDecimal;

public class EmployeeResponseDto {

	 private Long empId;
	 private String empName;
	 private String email;
	 private String department;
	 private BigDecimal salary;
	 
	 public EmployeeResponseDto(
	            Long empId,
	            String empName,
	            String email,
	            String department,
	            BigDecimal salary) {

	        this.empId = empId;
	        this.empName = empName;
	        this.email = email;
	        this.department = department;
	        this.salary = salary;
	    }
	 
	    public Long getEmpId() {
	        return empId;
	    }

	    public String getEmpName() {
	        return empName;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    public BigDecimal getSalary() {
	        return salary;
	    }

}
