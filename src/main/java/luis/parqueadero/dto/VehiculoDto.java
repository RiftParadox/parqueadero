package luis.parqueadero.dto;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link luis.parqueadero.model.Vehiculo}
 */
@Value
public class VehiculoDto implements Serializable {
    Long id;
    String placa;
    String modelo;
    String marca;
    String tipoVehiculo;
    String nombrePropietario;
}