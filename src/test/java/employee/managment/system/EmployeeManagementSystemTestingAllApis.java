package employee.managment.system;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import employee.managment.system.Dto.EmployeeDto;
import employee.managment.system.Exception.ResourceNotFoundException;
import employee.managment.system.Repository.EmployeeRepository;
import employee.managment.system.Service.EmployeeService;

@SpringBootTest
public class EmployeeManagementSystemTestingAllApis {
	
	 EmployeeDto employeeDto;

	@Autowired
	  private EmployeeService employeeService;
	  
	@Autowired
	  private EmployeeRepository employeeRepository;
	  
	  @BeforeEach
	  public void beforeeachinit() {
		  employeeDto=new EmployeeDto();    
	  }
	  
	  @AfterEach
	  public void aftereach() {
		  System.out.println("cleaning");
		  
	  }
	  
	  
	  @Test
	  public void getalltesting() {
		  List<EmployeeDto> list=employeeService.getAllEmployees();
		  list.forEach(emp->{System.out.println(emp);});
		  assertThat(list).size().isGreaterThan(0);
		  //working	  
	  }	

	  //testing getbyid api
		@Test
		public void getbyIdTesting() {
			Optional<EmployeeDto> emp = Optional.ofNullable(employeeService.getEmployeeById(18L));
			assertTrue(emp.isPresent());
			if (emp.isPresent()) {
				System.out.println(emp);
			} else {
				System.out.println("record not present");
			}
		}
		
		@Test
		public void createEmployeeTesting() {
			employeeDto.setEmp_firstName("Raghavendra");
			employeeDto.setEmp_lastName("kumar");
			employeeDto.setEmp_email("raghavendra12@gmail.com");
			employeeDto.setEmp_joiningDate(Date.valueOf("2024-09-19"));
			    //The method Date.valueOf("2024-09-19") works by converting a String in the format yyyy-MM-dd into a java.sql.Date object. 
			//or
			//employeeDto.setEmp_joiningDate(Date.valueOf(LocalDate.of(2024, 9, 19)));
			// works by combining LocalDate and Date.valueOf to set a java.sql.Date value for the emp_joiningDate.
			EmployeeDto addemployee = employeeService.createEmployee(employeeDto);
			
			// testing that  record added or not 
			Optional<EmployeeDto> emp = Optional.ofNullable(employeeService.getEmployeeById( addemployee.getId()));
			assertTrue(emp.isPresent());
			if (emp.isPresent()) {
				System.out.println(emp);
			} else {
				System.out.println("record not present");
			}
			
			//yes its working 	
		}
		
		@Test
		public void updateEmployeeTesting() {
			//EmployeeDto employeeDto = new EmployeeDto();
			employeeDto.setEmp_firstName("Raaam");
			EmployeeDto updatedEmployee = employeeService.updateEmployee(22L, employeeDto);
			assertNotEquals("Raghavendra", updatedEmployee.getEmp_firstName(), "First name should have been updated");
			// Optional: Additional assertions or feedback for clarity
			assertEquals("Raaam", updatedEmployee.getEmp_firstName(), "First name should match the updated value");
			System.out.println("Update function is working correctly");
			
			
			//assertThrows(ResourceNotFoundException.class, ()->employeeService.updateEmployee(30L, employeeDto), "id not exist");
			//If no exception is thrown, assertThrows considers it a failure
			
		}

		@Test
		public void deleteEmployeeTesting() {
			Optional<EmployeeDto> emp=Optional.empty();
			try {
			emp = Optional.ofNullable(employeeService.getEmployeeById(21l));
			}catch(ResourceNotFoundException e) {
				System.out.println(e.getMessage());
				
			}

		    // Checking  if employee is present before proceeding
		    if (emp.isPresent()) {
		        employeeService.deleteEmployee(emp.get().getId());
		        System.out.println("Delete function is working");
		        
		        // Verify the employee no longer exists
		        assertFalse(employeeRepository.existsById(emp.get().getId()), "Employee should have been deleted");
		    } else {
		        System.out.println("Record not present");
		    }
		}
		@Test
		@Disabled
		@DisplayName("tesingasserthows method")
		public void getbyIdTestingUsingAsserThrow() {
			// Arrange: Set up the repository to return empty for ID 18L
		   // when(employeeRepository.findById(1L)).thenReturn(Optional.empty());
			assertThrows(ResourceNotFoundException.class, ()->employeeService.getEmployeeById(1L), "id not exist");
			
		}
		

}
