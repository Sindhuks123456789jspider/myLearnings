package employee.managment.system.helper;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



/**
 * The POJO represents authenticated user login request.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

  private String token;

  private RoleDetails roleDetails;
  
  private UserDetails userDetails;
} // End of LoginRequest.