package employee.managment.system.Exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class UserExceptionHandler
{
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public  Map<String, String> handleResourceNotFoundException(ResourceNotFoundException ex)
	{
		Map<String,String> errormap=new HashMap<>();
		errormap.put("errormessage", ex.getMessage());
		return errormap;
		
	}
	

}
//
//@ResponseStatus(code = HttpStatus.INTERNAL_SERVER_ERROR)
//@ExceptionHandler(UserNotFoundException.class)
//public Map<String, String> handleUserNotFoundException(UserNotFoundException ex)
//{
//	Map<String,String> errorMap= new HashMap<>();
//	errorMap.put("erorMessage",ex.getMessage() );
//	return errorMap;
//	
//}