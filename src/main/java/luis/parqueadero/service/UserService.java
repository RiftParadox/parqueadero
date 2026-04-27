package luis.parqueadero.service;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import luis.parqueadero.dto.DTO; // Importamos la clase contenedora
import luis.parqueadero.model.Role;
import luis.parqueadero.model.User;
import luis.parqueadero.repository.RoleRepository;
import luis.parqueadero.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));
    }

    public void registrarUsuario(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            // Asegúrate que en tu RoleRepository el método sea findByRole o findByName según tu modelo
            Role clienteRole = roleRepository.findByRole("ROLE_CLIENTE")
                    .orElseThrow(() -> new RuntimeException("Error: ROLE_CLIENTE no existe."));
            user.setRoles(Collections.singletonList(clienteRole));
        }
        userRepository.save(user);
    }


    public DTO.User convertToDTO(User user) {
        List<DTO.Role> roleDTOs = user.getRoles().stream()
                .map(role -> new DTO.Role(
                        role.getId(),
                        role.getRole()
                ))
                .collect(Collectors.toList());

        return new DTO.User(
                user.getId(),
                user.getUsername(),
                roleDTOs
        );
    }
}