package luis.parqueadero.dto;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link luis.parqueadero.model.User}
 */
@Value
public class UserDto implements Serializable {
    Long id;
    String username;
    String password;
}