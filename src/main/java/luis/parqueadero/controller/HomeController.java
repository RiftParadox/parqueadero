package luis.parqueadero.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/home")
    public String home(jakarta.servlet.http.HttpServletRequest request) {
        if (request.isUserInRole("ROLE_ADMIN")) return "redirect:/admin/dashboard";
        if (request.isUserInRole("ROLE_ACOMODADOR")) return "redirect:/acomodador/gestion";
        return "redirect:/cliente/historial";
    }
}