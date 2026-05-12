package employee.managment.system.helper;

import java.util.List;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The POJO represents user profile response.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleDetails {

  private Long roleId;

  @NotNull(message = "The attribute 'roleName' not present in the request.")
  private String roleName;

  //@NotNull(message = "The attribute 'roleDesc' not present in the request.")
  private String roleDesc;

  private List<PrivilegeDetails> privilegesDetails;
  
  private List<AccessType> access;

} // End of RoleDetails.