package luis.parqueadero.service;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.repository.VehiculoRepository;
import org.springframework.stereotype.Service;
import luis.parqueadero.model.Vehiculo;
import luis.parqueadero.model.User;

@Service
@RequiredArgsConstructor
public class VehiculoService {
    private final VehiculoRepository vehiculoRepository;

    public Vehiculo buscarOCrear(String placa, String modelo, User cliente) {
        return vehiculoRepository.findByPlaca(placa)
                .orElseGet(() -> {
                    Vehiculo nuevo = new Vehiculo();
                    nuevo.setPlaca(placa);
                    nuevo.setModelo(modelo);
                    nuevo.setCliente(cliente);
                    return vehiculoRepository.save(nuevo);
                });
    }
}
