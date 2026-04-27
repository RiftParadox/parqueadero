package luis.parqueadero.repository;

import luis.parqueadero.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro, Long> {
    // Para el Cliente: Ver sus propios registros
    List<Registro> findByVehiculoClienteUsername(String username);

    // Para el Acomodador: Ver quiénes no han salido
    List<Registro> findByFechaSalidaIsNull();
}