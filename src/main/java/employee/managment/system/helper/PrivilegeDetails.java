package employee.managment.system.helper;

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
public class PrivilegeDetails {

  private Long privilegeId;

  private String privilegeName;

  private int access;

} // End of PrivilegeDetails.