package employee.managment.system.Controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;


import employee.managment.system.Dto.EmployeeDto;
import employee.managment.system.Entity.Users;
import employee.managment.system.Exception.ResourceNotFoundException;
import employee.managment.system.Service.EmployeeService;
import employee.managment.system.helper.AuthorizationHelper;



@CrossOrigin("http://localhost:3000")
@RequestMapping("/api/employees")// this is base url for all apis
@RestController
public class EmployeeController {
	
	private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);

	@Autowired
	private EmployeeService employeeService ;
	
	@Autowired
	  private AuthorizationHelper authorizationHelper;
	
//build add employee rest api
	@PostMapping("/add")
	public ResponseEntity<?> createEmployee(@RequestBody  EmployeeDto employeeDto,@RequestHeader("Authorization") final String jwtHeader)
	{
		try {
		      if (authorizationHelper.validateToken(jwtHeader) == null) {
//		        final Response failureResponse = Response.builder()
//		            .status(401)
//		            .message(RestConstants.INVALID_TOKEN).build();
		        return ResponseEntity.ok("Token Validation Failed");
		      }
		      EmployeeDto saveEmployee=	employeeService.createEmployee(employeeDto);
		      return new  ResponseEntity<>(saveEmployee,HttpStatus.CREATED);
		    } catch (Exception e) {
		      log.error("Error in get event type {}", e.getMessage());
		      return ResponseEntity.ok("Error in Token Validation");
		    }
  
		
	}
	
	//buid getemployeebyid rst api
	@GetMapping("/getbyid/{id}")
	public ResponseEntity<?> getEmployeeByIdRestapi(@PathVariable("id")  Long employeeid,@RequestHeader("Authorization") final String jwtHeader) throws ResourceNotFoundException
	{
		try {
		      if (authorizationHelper.validateToken(jwtHeader) == null) {
//		        final Response failureResponse = Response.builder()
//		            .status(401)
//		            .message(RestConstants.INVALID_TOKEN).build();
		        return ResponseEntity.ok("Token Validation Failed");
		      }
		      EmployeeDto	employeeDto=employeeService.getEmployeeById(employeeid);
				return ResponseEntity.ok(employeeDto);  
		    } catch (Exception e) {
		      log.error("Error in get event type {}", e.getMessage());
		      return ResponseEntity.ok("Error in Token Validation");
		    }
		
	
	}
	
	//build  get all employee rest api
	
	@GetMapping("/getall")
	public ResponseEntity<?> getAllEmployeesRestapi( @RequestHeader("Authorization") final String jwtHeader) 
	{
		try {
		      if (authorizationHelper.validateToken(jwtHeader) == null) {
//		        final Response failureResponse = Response.builder()
//		            .status(401)
//		            .message(RestConstants.INVALID_TOKEN).build();
		        return ResponseEntity.ok("Token Validation Failed");
		      }
		      List<EmployeeDto> employees = employeeService.getAllEmployees();       
		        return ResponseEntity.ok(employees);
		    } catch (Exception e) {
		      log.error("Error in get event type {}", e.getMessage());
		      return ResponseEntity.ok("Error in Token Validation");
		    }

	   
	        
	}

	// build update employee restapi
	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateEmployeeRestapi(@PathVariable("id") Long empid,
			@RequestBody EmployeeDto updated_data, @RequestHeader("Authorization") final String jwtHeader) {
		try {
			if (authorizationHelper.validateToken(jwtHeader) == null) {
//		        final Response failureResponse = Response.builder()
//		            .status(401)
//		            .message(RestConstants.INVALID_TOKEN).build();
				return ResponseEntity.ok("Token Validation Failed");
			}
			EmployeeDto employeeDto = employeeService.updateEmployee(empid, updated_data);
			return ResponseEntity.ok(employeeDto);
		} catch (Exception e) {
			log.error("Error in get event type {}", e.getMessage());
			return ResponseEntity.ok("Error in Token Validation");
		}

	}
	
	
	
   //build delete employee
	@DeleteMapping("/delete/{id}")
	 public ResponseEntity<String> deleteEmployeeRespapi( @PathVariable("id") Long employeeid,@RequestHeader("Authorization") final String jwtHeader)
	 {
		 try {
		      if (authorizationHelper.validateToken(jwtHeader) == null) {
//		        final Response failureResponse = Response.builder()
//		            .status(401)
//		            .message(RestConstants.INVALID_TOKEN).build();
		        return ResponseEntity.ok("Token Validation Failed");
		      }
		      employeeService.deleteEmployee(employeeid);
				 return  ResponseEntity.ok("employee deleted succesfullyyyyyyyyy");
				// System.out.println();
		    } catch (Exception e) {
		      log.error("Error in get event type {}", e.getMessage());
		      return ResponseEntity.ok("Error in Token Validation");
		    }
		  }
	 @GetMapping("/checkToken")
	  public String checkToken(
	      @RequestHeader("Authorization") final String jwtHeader) {
	    try {
	      if (authorizationHelper.validateToken(jwtHeader) == null) {
//	        final Response failureResponse = Response.builder()
//	            .status(401)
//	            .message(RestConstants.INVALID_TOKEN).build();
	        return "Token Validation Failed";
	      }
	      return "Success in token Validation";
	    } catch (Exception e) {
	      log.error("Error in get event type {}", e.getMessage());
	      return "Error in Token Validation";
	    }
	  }
		
		
		
		 
	 
	
	/////////////////////////////////////////////////////////////login stuffs////////////////
//	@PostMapping("/signup")
//	public ResponseEntity<String> signupuser( @RequestBody Users  users)
//	{
//		employeeService.signup(users);
//		return ResponseEntity.ok("user registerd succesfully");
//		
//	}
//	
//	@GetMapping("/getalluser")
//	public ResponseEntity<List<Users>> getallUsers() {
//		List<Users> userslist = employeeService.getallUser();
//		return ResponseEntity.ok(userslist);
//
//	}
//	
//	  @PostMapping("/users")
//       public ResponseEntity<String> logincredentials(@RequestBody Users users, @RequestHeader("Authorization") final String jwtHeader){
//		  try {
//		      if (authorizationHelper.validateToken(jwtHeader) == null) {
////		        final Response failureResponse = Response.builder()
////		            .status(401)
////		            .message(RestConstants.INVALID_TOKEN).build();
//		        return ResponseEntity.ok("Token Validation Failed");
//		      }
//		      //this get executed when my token validate successfully
//		      ResponseEntity<String>  result =employeeService.validation(users); 
//	    	   return ResponseEntity.ok(result.getBody());
//		      
//		    } catch (Exception e) {
//		      log.error("Error in get event type {}", e.getMessage());
//		      return  ResponseEntity.ok("Error in Token Validation");
//		    }
//		  
//    	     
//       }
	  
	  

	 
	
	

}
