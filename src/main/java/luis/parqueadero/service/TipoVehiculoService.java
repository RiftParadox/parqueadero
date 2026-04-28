package luis.parqueadero.service;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.model.TipoVehiculo;
import luis.parqueadero.repository.TipoVehiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TipoVehiculoService {

    private final TipoVehiculoRepository tipoVehiculoRepository;

    public List<TipoVehiculo> listarTodos() {
        return tipoVehiculoRepository.findAll();
    }

    // Método de utilidad para el DataInitializer
    public void crearSiNoExiste(String nombre) {
        if (tipoVehiculoRepository.findByNombre(nombre).isEmpty()) {
            TipoVehiculo tipo = new TipoVehiculo();
            tipo.setNombre(nombre);
            tipoVehiculoRepository.save(tipo);
        }
    }
}
