package luis.parqueadero.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import luis.parqueadero.dto.DTO;
import luis.parqueadero.model.*;
import luis.parqueadero.repository.RegistroRepository;
import luis.parqueadero.repository.UbicacionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RegistroService {
    private final RegistroRepository registroRepository;
    private final UbicacionRepository ubicacionRepository;
    private final VehiculoService vehiculoService;

    // ENTRADA (Ajustado: Validación de 6 caracteres y Tipo de Vehículo)
    @Transactional
    public void registrarEntrada(String placa, String modelo, Long ubicacionId, Long tipoId, User cliente) {
        // 1. Validación de requerimiento: Placa max 6 caracteres
        if (placa == null || placa.length() > 6) {
            throw new RuntimeException("La placa no debe superar los 6 caracteres.");
        }

        // 2. Buscar o crear el vehículo (Ahora pasando el Tipo de Vehículo)
        Vehiculo v = vehiculoService.buscarOCrearConTipo(placa, modelo, tipoId, cliente);

        // 3. Ocupar ubicación
        Ubicacion u = ubicacionRepository.findById(ubicacionId)
                .orElseThrow(() -> new RuntimeException("Ubicación no encontrada"));

        if (u.isOcupada()) throw new RuntimeException("La celda ya está ocupada");

        u.setOcupada(true);
        ubicacionRepository.save(u);

        // 4. Crear registro
        Registro registro = new Registro();
        registro.setVehiculo(v);
        registro.setUbicacion(u);
        registro.setFechaEntrada(LocalDateTime.now());

        registroRepository.save(registro);
    }

    // REQUERIMIENTO ACOMODADOR: Actualizar ubicación
    @Transactional
    public void cambiarUbicacion(Long registroId, Long nuevaUbicacionId) {
        Registro reg = registroRepository.findById(registroId)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        Ubicacion viejaUbicacion = reg.getUbicacion();
        Ubicacion nuevaUbicacion = ubicacionRepository.findById(nuevaUbicacionId)
                .orElseThrow(() -> new RuntimeException("Nueva ubicación no encontrada"));

        if (nuevaUbicacion.isOcupada()) throw new RuntimeException("La nueva celda está ocupada");

        // Liberar la anterior y ocupar la nueva
        viejaUbicacion.setOcupada(false);
        nuevaUbicacion.setOcupada(true);

        reg.setUbicacion(nuevaUbicacion);

        ubicacionRepository.save(viejaUbicacion);
        ubicacionRepository.save(nuevaUbicacion);
        registroRepository.save(reg);
    }

    // LISTADOS
    public List<DTO.RegistroParqueo> listarTodos() {
        return registroRepository.findAll().stream()
                .map(this::mappedToDTO)
                .collect(Collectors.toList());
    }

    public List<DTO.RegistroParqueo> listarPorCliente(String username) {
        return registroRepository.findByVehiculoClienteUsername(username).stream()
                .map(this::mappedToDTO)
                .collect(Collectors.toList());
    }

    public List<DTO.RegistroParqueo> listarActivos() {
        return registroRepository.findByFechaSalidaIsNull().stream()
                .map(this::mappedToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void registrarSalida(Long registroId) {
        Registro reg = registroRepository.findById(registroId)
                .orElseThrow(() -> new RuntimeException("Registro no encontrado"));

        Ubicacion u = reg.getUbicacion();
        u.setOcupada(false);
        ubicacionRepository.save(u);

        reg.setFechaSalida(LocalDateTime.now());
        long horas = java.time.Duration.between(reg.getFechaEntrada(), reg.getFechaSalida()).toHours();
        if (horas == 0) horas = 1;

        reg.setCostoTotal(horas * 5000.0);
        registroRepository.save(reg);
    }

    public DTO.RegistroParqueo mappedToDTO(Registro reg) {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return new DTO.RegistroParqueo(
                reg.getId(),
                reg.getVehiculo().getPlaca(),
                reg.getVehiculo().getModelo(),
                reg.getVehiculo().getCliente() != null ? reg.getVehiculo().getCliente().getUsername() : "Anónimo",
                reg.getUbicacion().getCodigo(),
                reg.getFechaEntrada().format(fmt),
                reg.getFechaSalida() != null ? reg.getFechaSalida().format(fmt) : "En curso",
                reg.getCostoTotal() != null ? reg.getCostoTotal() : 0.0,
                reg.getFechaSalida() == null
        );
    }
}