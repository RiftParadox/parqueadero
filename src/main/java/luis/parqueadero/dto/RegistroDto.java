package luis.parqueadero.dto;

import lombok.Value;

import java.io.Serializable;

/**
 * DTO for {@link luis.parqueadero.model.Registro}
 */
@Value
public class RegistroDto implements Serializable {
    private Long id;

    // Datos del Vehículo
    private String placa;
    private String modeloVehiculo;

    // Datos de Ubicación
    private String codigoUbicacion;

    // Tiempos
    private String fechaEntrada; // Mejor como String ya formateado (HH:mm dd/MM)
    private String fechaSalida;

    // Lógica de Negocio
    private Double costoTotal;
    private boolean estaActivo; // Para saber si el carro sigue dentro
}