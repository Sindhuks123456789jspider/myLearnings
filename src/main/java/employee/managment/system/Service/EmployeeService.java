package employee.managment.system.Service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import employee.managment.system.Dto.EmployeeDto;

import employee.managment.system.Entity.Users;
import employee.managment.system.Exception.ResourceNotFoundException;

public interface EmployeeService
{
	EmployeeDto createEmployee(EmployeeDto employeeDto);
	EmployeeDto getEmployeeById(Long employeeId) throws ResourceNotFoundException;
	List<EmployeeDto> getAllEmployees();
	EmployeeDto updateEmployee(Long employeeid,EmployeeDto udated_data);
	void deleteEmployee(Long employeeid);
	
	
	//loggin  stuffs
	void signup(Users  users);
	List<Users> getallUser();
	public ResponseEntity<String>  validation(Users users);
	
	
	 
	
	
	

}
