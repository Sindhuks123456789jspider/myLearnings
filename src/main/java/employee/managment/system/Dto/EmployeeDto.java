package employee.managment.system.Dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class EmployeeDto {

	private long id;
	private String emp_firstName;
	private String emp_lastName;
	private String emp_email;
	private Date emp_joiningDate;
}
