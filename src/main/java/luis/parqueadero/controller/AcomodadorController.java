package luis.parqueadero.controller;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.service.RegistroService;
import luis.parqueadero.service.UbicacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/acomodador")
@RequiredArgsConstructor
public class AcomodadorController {

    private final RegistroService registroService;
    private final UbicacionService ubicacionService;

    @GetMapping("/gestion")
    public String visualizar(Model model) {
        // Solo ve los vehículos que están actualmente en el parqueadero
        model.addAttribute("activos", registroService.listarActivos());
        model.addAttribute("libres", ubicacionService.listarDisponibles());
        return "acomodador/index";
    }

    // Actualización de ubicación (Requerimiento PDF)
    @PostMapping("/mover-vehiculo")
    public String actualizarUbicacion(@RequestParam Long registroId,
                                      @RequestParam Long nuevaUbicacionId) {
        registroService.cambiarUbicacion(registroId, nuevaUbicacionId);
        return "redirect:/acomodador/gestion";
    }
}