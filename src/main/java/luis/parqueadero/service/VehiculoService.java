package luis.parqueadero.service;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.model.TipoVehiculo;
import luis.parqueadero.model.User;
import luis.parqueadero.model.Vehiculo;
import luis.parqueadero.repository.TipoVehiculoRepository; // Importante
import luis.parqueadero.repository.VehiculoRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final TipoVehiculoRepository tipoVehiculoRepository;

    /**
     * Busca un vehículo por placa o lo crea asociándolo a un tipo de la tabla independiente.
     */
    public Vehiculo buscarOCrearConTipo(String placa, String modelo, Long tipoId, User cliente) {
        return vehiculoRepository.findByPlaca(placa)
                .orElseGet(() -> {
                    Vehiculo nuevo = new Vehiculo();
                    nuevo.setPlaca(placa);
                    nuevo.setModelo(modelo);
                    nuevo.setCliente(cliente);

                    // Buscamos el tipo en la tabla independiente
                    if (tipoId != null) {
                        TipoVehiculo tipo = tipoVehiculoRepository.findById(tipoId)
                                .orElseThrow(() -> new RuntimeException("El tipo de vehículo no existe"));
                        nuevo.setTipoVehiculo(tipo);
                    }

                    return vehiculoRepository.save(nuevo);
                });
    }
}