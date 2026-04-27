package luis.parqueadero.dto;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link luis.parqueadero.model.Ubicacion}
 */
@Value
public class UbicacionDto implements Serializable {
    Long id;
    String codigo;
    boolean ocupada;
}