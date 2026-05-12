package employee.managment.system.helper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The POJO represents roles associated to an OAuth2 authorized user.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Roles {

  @Id
  private Long roleId;

  @Column(length = 60)
  @NotNull(message = "The attribute 'name' not present in the 'roles' section.")
  private String roleName;

  @Column
  private String roleDesc;

  @JsonIgnore
  @OneToMany(mappedBy = "roles", fetch = FetchType.LAZY)
  private List<AccessType> accesss;

} // End of Roles.