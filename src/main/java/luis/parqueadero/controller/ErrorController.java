package luis.parqueadero.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {

    @GetMapping("/403")
    public String accesoDenegado() {
        // Esta es la "vista informativa personalizada indicando la restricción"
        return "errores/403";
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // Tu formulario personalizado
    }
}