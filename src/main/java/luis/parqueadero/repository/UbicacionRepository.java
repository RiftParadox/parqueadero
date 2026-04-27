package luis.parqueadero.repository;

import luis.parqueadero.model.Ubicacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UbicacionRepository extends JpaRepository<Ubicacion, Long> {
    // Listar solo los espacios que no están ocupados
    List<Ubicacion> findByOcupadaFalse();

    // Buscar una celda específica por su código (Ej: "A-101")
    Optional<Ubicacion> findByCodigo(String codigo);
}