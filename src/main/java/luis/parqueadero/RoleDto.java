package luis.parqueadero;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link luis.parqueadero.model.Role}
 */
@Value
public class RoleDto implements Serializable {
    Long id;
    String role;
}