package employee.managment.system.Entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity

public class Employee
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long emp_id;
	@Column(name="first_name")
	private  String emp_firstName;
	@Column(name="last_name")
	private String emp_lastName;
	@Column(name="email")
	private String emp_email;
	@Column(name="emp_joining_date")
	private Date emp_joiningDate;
	
	

}
