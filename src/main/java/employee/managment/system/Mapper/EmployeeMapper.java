package employee.managment.system.Mapper;

import employee.managment.system.Dto.EmployeeDto;
import employee.managment.system.Entity.Employee;

public class EmployeeMapper {

	public static EmployeeDto mapToEmployeeDto(Employee employee)
	{
		return new  EmployeeDto(employee.getEmp_id(),employee.getEmp_firstName(),employee.getEmp_lastName(),employee.getEmp_email(),employee.getEmp_joiningDate());
	}
	public static Employee mapToEmployee( EmployeeDto  employeeDto)
	{
		return new Employee(employeeDto.getId(),employeeDto.getEmp_firstName(),employeeDto.getEmp_lastName(),employeeDto.getEmp_email(),employeeDto.getEmp_joiningDate());
	}
	
	
}
