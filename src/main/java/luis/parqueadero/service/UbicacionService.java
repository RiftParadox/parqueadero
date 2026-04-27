package luis.parqueadero.service;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.dto.DTO;
import luis.parqueadero.model.Ubicacion;
import luis.parqueadero.repository.UbicacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UbicacionService {

    private final UbicacionRepository ubicacionRepository;

    // Para el Acomodador: Ver qué espacios puede asignar
    public List<DTO.Ubicacion> listarDisponibles() {
        return ubicacionRepository.findByOcupadaFalse().stream()
                .map(u -> new DTO.Ubicacion(u.getId(), u.getCodigo(), u.isOcupada()))
                .collect(Collectors.toList());
    }

    // Para el Admin: Ver el estado de todo el parqueadero
    public List<DTO.Ubicacion> listarTodas() {
        return ubicacionRepository.findAll().stream()
                .map(u -> new DTO.Ubicacion(u.getId(), u.getCodigo(), u.isOcupada()))
                .collect(Collectors.toList());
    }

    // Inicialización rápida (por si el profe te pide que el sistema empiece con datos)
    public void inicializarCeldas() {
        if (ubicacionRepository.count() == 0) {
            for (int i = 101; i <= 110; i++) {
                Ubicacion u = new Ubicacion();
                u.setCodigo("A-" + i);
                u.setOcupada(false);
                ubicacionRepository.save(u);
            }
        }
    }
}
