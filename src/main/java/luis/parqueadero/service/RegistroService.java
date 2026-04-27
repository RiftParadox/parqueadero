package luis.parqueadero.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import luis.parqueadero.dto.DTO;
import luis.parqueadero.model.Vehiculo;
import luis.parqueadero.model.User;
import luis.parqueadero.model.Ubicacion;
import luis.parqueadero.model.Registro;
import luis.parqueadero.repository.RegistroRepository;
import luis.parqueadero.repository.UbicacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


@Service
@RequiredArgsConstructor
public class RegistroService {
    private final RegistroRepository registroRepository;
    private final UbicacionRepository ubicacionRepository;
    private final VehiculoService vehiculoService;

    // ENTRADA
    @Transactional
    public void registrarEntrada(String placa, String modelo, Long ubicacionId, User cliente) {
        // 1. Buscar o crear el vehículo
        Vehiculo v = vehiculoService.buscarOCrear(placa, modelo, cliente);

        // 2. Buscar y ocupar la ubicación
        Ubicacion u = ubicacionRepository.findById(ubicacionId)
                .orElseThrow(() -> new RuntimeException("Ubicación no encontrada"));

        if (u.isOcupada()) throw new RuntimeException("La celda ya está ocupada");

        u.setOcupada(true);
        ubicacionRepository.save(u);

        // 3. Crear el registro
        Registro registro = new Registro();
        registro.setVehiculo(v);
        registro.setUbicacion(u);
        registro.setFechaEntrada(LocalDateTime.now());

        registroRepository.save(registro);
    }

    // SALIDA
    @Transactional
    public void registrarSalida(Long registroId) {
        Registro reg = registroRepository.findById(registroId)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        // 1. Liberar la ubicación
        Ubicacion u = reg.getUbicacion();
        u.setOcupada(false);
        ubicacionRepository.save(u);

        // 2. Establecer fecha de salida y calcular costo (ej: 5000 por hora)
        reg.setFechaSalida(LocalDateTime.now());

        long horas = java.time.Duration.between(reg.getFechaEntrada(), reg.getFechaSalida()).toHours();
        if (horas == 0) horas = 1; // Cobrar al menos la primera hora

        reg.setCostoTotal(horas * 5000.0);

        registroRepository.save(reg);
    }

    // Método para convertir a DTO.RegistroParqueo (usando tu clase DTO)
    public DTO.RegistroParqueo mappedToDTO(Registro reg) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        return new DTO.RegistroParqueo(
                reg.getId(),
                reg.getVehiculo().getPlaca(),
                reg.getVehiculo().getModelo(),
                reg.getVehiculo().getCliente().getUsername(),
                reg.getUbicacion().getCodigo(),
                reg.getFechaEntrada().format(fmt),
                reg.getFechaSalida() != null ? reg.getFechaSalida().format(fmt) : "En curso",
                reg.getCostoTotal() != null ? reg.getCostoTotal() : 0.0,
                reg.getFechaSalida() == null
        );
    }
}
