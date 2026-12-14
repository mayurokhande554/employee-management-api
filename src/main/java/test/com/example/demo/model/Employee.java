package test.com.example.demo.model;

import java.math.BigDecimal;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {
	
	
	 @Id
	 @GeneratedValue(
	        strategy = GenerationType.SEQUENCE,
	        generator = "employee_seq_gen"
	    )
	@SequenceGenerator(
	        name = "employee_seq_gen",
	        sequenceName = "EMPLOYEE_SEQ",
	        allocationSize = 1
	    )
	@Column(name = "EMP_ID")
	private Long empId;

	@Column(name = "EMP_NAME", nullable = false)
	private String empName;
	
	@Column(name = "EMAIL")
    private String email;

	@Column(name = "DEPARTMENT")
    private String department;
	
	@Column(name = "SALARY")
    private BigDecimal salary;
	
	public Employee() {}
	
	    public Long getEmpId() {
	        return empId;
	    }

	    public void setEmpId(Long empId) {
	        this.empId = empId;
	    }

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
