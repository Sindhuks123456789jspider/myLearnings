package employee.managment.system.helper;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The POJO represents "Privilege Names" entity of OAuth2 server, which contains
 * Predefined Privilege Names.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Privileges {

  @Id
  private Long privilegeId;

  @Size(max = 40)
  private String privilegeName;

  @JsonIgnore
  @OneToMany(mappedBy = "privileges", fetch = FetchType.LAZY)
  private List<AccessType> accesss;

} // End of Privileges.