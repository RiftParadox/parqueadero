package luis.parqueadero.config;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.model.Role;
import luis.parqueadero.model.User;
import luis.parqueadero.repository.RoleRepository;
import luis.parqueadero.repository.UserRepository;
import luis.parqueadero.service.TipoVehiculoService;
import luis.parqueadero.service.UbicacionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final UbicacionService ubicacionService;
    private final TipoVehiculoService tipoVehiculoService;
    private final BCryptPasswordEncoder encoder;

    @Override
    public void run(String... args) throws Exception {

        // 1. Inicializar Roles (Indispensable para el SecurityConfig)
        if (roleRepository.count() == 0) {
            roleRepository.save(new Role(null, "ROLE_ADMIN"));
            roleRepository.save(new Role(null, "ROLE_ACOMODADOR"));
            roleRepository.save(new Role(null, "ROLE_CLIENTE"));
        }

        // 2. Inicializar Tipos de Vehículo (La "tabla independiente" del PDF)
        tipoVehiculoService.crearSiNoExiste("AUTOMOVIL");
        tipoVehiculoService.crearSiNoExiste("MOTOCICLETA");
        tipoVehiculoService.crearSiNoExiste("CAMIONETA");

        // 3. Inicializar Ubicaciones (Para tener celdas que ocupar)
        ubicacionService.inicializarCeldas();

        // 4. Crear Usuarios de prueba para los 3 roles
        crearUsuarioSiNoExiste("admin", "admin123", "ROLE_ADMIN");
        crearUsuarioSiNoExiste("paco", "paco123", "ROLE_ACOMODADOR");
        crearUsuarioSiNoExiste("luis", "luis123", "ROLE_CLIENTE");

        System.out.println(">> Base de datos inicializada correctamente para el parcial.");
    }

    private void crearUsuarioSiNoExiste(String username, String password, String roleName) {
        if (userRepository.findByUsername(username).isEmpty()) {
            User user = new User();
            user.setUsername(username);
            user.setPassword(encoder.encode(password));

            Role role = roleRepository.findByRole(roleName)
                    .orElseThrow(() -> new RuntimeException("Error: El rol " + roleName + " no existe."));

            user.setRoles(List.of(role));
            userRepository.save(user);
        }
    }
}