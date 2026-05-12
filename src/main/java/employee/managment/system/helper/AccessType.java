package employee.managment.system.helper;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AccessType Entity class.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessType {

  @ManyToOne
  @MapsId("privilegeId")
  @JoinColumn(name = "privilege_id")
  private Privileges privileges;

  @ManyToOne
  @MapsId("roleId")
  @JoinColumn(name = "role_id")
  private Roles roles;

  private int access;

} // End of AccessType.
