package employee.managment.system.ServiceImplementation;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import employee.managment.system.Dto.EmployeeDto;
import employee.managment.system.Entity.Employee;

import employee.managment.system.Entity.Users;
import employee.managment.system.Exception.ResourceNotFoundException;
import employee.managment.system.Mapper.EmployeeMapper;
import employee.managment.system.Repository.EmployeeRepository;
import employee.managment.system.Repository.LoginRepository;
import employee.managment.system.Security.AES;
import employee.managment.system.Service.EmployeeService;
import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class EmployeeServiceImplementation implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private LoginRepository loginRepository;
	
	@Override
	public EmployeeDto createEmployee(EmployeeDto employeeDto) {
		Employee employee=EmployeeMapper.mapToEmployee(employeeDto);
		Employee saveEmployee=employeeRepository.save( employee);
		return EmployeeMapper.mapToEmployeeDto(saveEmployee);
	}

	
	@Override
	public EmployeeDto getEmployeeById(Long employeeId) throws ResourceNotFoundException {
	    Employee employee = employeeRepository.findById(employeeId)
	        .orElseThrow(() -> new ResourceNotFoundException("Employee does not exist with the given ID: " + employeeId));
	    
	    return EmployeeMapper.mapToEmployeeDto(employee);
	}


	public List<EmployeeDto> getAllEmployees() {
	List<Employee> employees=	employeeRepository.findAll();
	
		return employees.stream().map((employee)-> EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());
	}


	@Override
	public EmployeeDto updateEmployee(Long employeeid, EmployeeDto udated_data) {
	Employee employee=	employeeRepository.findById(employeeid).orElseThrow(()->new ResourceNotFoundException("Employee does not exist with the given ID: " +employeeid ));
	employee.setEmp_firstName(udated_data.getEmp_firstName());
	employee.setEmp_lastName(udated_data.getEmp_lastName());
	employee.setEmp_email(udated_data.getEmp_email());
	employee.setEmp_joiningDate(udated_data.getEmp_joiningDate());
	Employee employeeUpdated=employeeRepository.save(employee);
	
		return  EmployeeMapper.mapToEmployeeDto(employeeUpdated) ;
	}


	@Override
	public void deleteEmployee(Long employeeid) 
	{
		Employee employee=	employeeRepository.findById(employeeid).orElseThrow(()->new ResourceNotFoundException("Employee does not exist with the given ID: " +employeeid ));
		employeeRepository.deleteById(employeeid);
		
	
	}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	@Override
	public void signup(Users users)
	{
		Users Login=new Users();
		Login.setName(users.getName());
	    Login.setPassword(AES.encrypt(users.getPassword(),"abc"));
	    loginRepository.save(Login);
	    
	}


	@Override
	public List<Users> getallUser() {
		  List<Users> usersList=loginRepository.findAll();
		  return usersList;
		
	}
	
	public ResponseEntity<String>  validation(Users users) {
		     String usersName=users.getName();
		     String usersPassword=users.getPassword();
		     System.out.println(usersPassword);
		     Users usersdetails=loginRepository.findByNameAndPassword(usersName);
		     if(usersdetails!=null) {
		    	 String decriptedpassword=AES.decrypt(usersdetails.getPassword(),"abc");
		    	 if(decriptedpassword.equals(usersPassword)) {
		    	 return  ResponseEntity.ok("yes  you are allowed");
		            }
		         else {
		    	  return  ResponseEntity.ok("sorry usename and password doesnot matching");
		          }
		     }
		    	 else {
		    		 return  ResponseEntity.ok("sorry usename and password doesnot exist");
		    	 }
		    		 
		    	 }
		
		
	
	
	



}
