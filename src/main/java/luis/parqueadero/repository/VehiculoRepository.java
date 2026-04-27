package luis.parqueadero.repository;

import luis.parqueadero.model.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    List<Vehiculo> findByClienteUsername(String username);

    Optional<Vehiculo> findByPlaca(String placa);
}