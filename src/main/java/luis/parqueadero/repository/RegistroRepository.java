package luis.parqueadero.repository;

import luis.parqueadero.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro, Long> {
    // ADMIN: Ver todos los vehiculos que están actualmente en el parqueadero
    List<Registro> findByFechaSalidaIsNull();

    // CLIENTE: Ver su historial de ingresos y salidas
    List<Registro> findByVehiculoClienteUsername(String username);

    // ACOMODADOR: Ver registros activos para cambiarles la ubicación
    // (Filtra por fechaSalida null para no mover carros que ya se fueron)
    List<Registro> findByFechaSalidaIsNullAndUbicacionIsNotNull();

    // ADMIN: Reporte de ingresos entre fechas (opcional para el parcial)
    List<Registro> findByFechaEntradaBetween(LocalDateTime inicio, LocalDateTime fin);
}