package luis.parqueadero.dto;

import java.util.List;

public class DTO {

    public record User(Long id, String username, List<Role> roles) {}

    public record Role(Long id, String name) {}

    public record Ubicacion(Long id, String codigo, boolean ocupada) {}

    public record RegistroParqueo(
            Long id,
            String placa,
            String modeloVehiculo,
            String clienteNombre,
            String codigoUbicacion,
            String fechaEntrada,
            String fechaSalida,
            Double costoTotal,
            boolean activo
    ) {}
}
