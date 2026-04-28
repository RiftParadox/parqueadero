package luis.parqueadero.controller;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.service.RegistroService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final RegistroService registroService;

    @GetMapping("/historial")
    public String visualizar(Model model, Principal principal) {
        // Solo ve sus propios registros
        model.addAttribute("misRegistros", registroService.listarPorCliente(principal.getName()));
        return "cliente/historial";
    }
}