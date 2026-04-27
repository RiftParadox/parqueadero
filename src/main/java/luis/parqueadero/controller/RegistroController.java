package luis.parqueadero.controller;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.model.Role;
import luis.parqueadero.repository.RoleRepository;
import luis.parqueadero.service.UserService;
import luis.parqueadero.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;


    @Controller
    @RequiredArgsConstructor
    public class RegistroController {

        private final UserService usuarioService;
        private final RoleRepository roleRepository;

        @GetMapping("/registro")
        public String mostrarFormularioRegistro() {
            return "registro";
        }

        @PostMapping("/registro")
        public String registrarUsuario(@ModelAttribute User user) {

            Role userRole = roleRepository.findByRole("ROLE_USER")
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado"));


            user.setRoles(List.of(userRole));

            usuarioService.registrarUsuario(user);
            return "redirect:/login";
        }
    }

