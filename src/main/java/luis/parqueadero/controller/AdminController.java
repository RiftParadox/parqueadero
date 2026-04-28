package luis.parqueadero.controller;

import lombok.RequiredArgsConstructor;
import luis.parqueadero.service.RegistroService;
import luis.parqueadero.service.UbicacionService;
import luis.parqueadero.service.TipoVehiculoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final RegistroService registroService;
    private final UbicacionService ubicacionService;
    private final TipoVehiculoService tipoService;

    // Visualizar toda la información (Requerimiento PDF)
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("registros", registroService.listarTodos());
        return "admin/dashboard";
    }

    // Formulario de entrada con los campos del PDF
    @GetMapping("/registro-entrada")
    public String formularioEntrada(Model model) {
        model.addAttribute("ubicaciones", ubicacionService.listarDisponibles());
        model.addAttribute("tipos", tipoService.listarTodos()); // Tabla independiente
        return "admin/entrada";
    }

    @PostMapping("/registro-entrada")
    public String procesarEntrada(@RequestParam String placa,
                                  @RequestParam String modelo,
                                  @RequestParam Long ubicacionId,
                                  @RequestParam Long tipoId) {
        try {
            // El servicio ya valida los 6 caracteres de la placa
            registroService.registrarEntrada(placa, modelo, ubicacionId, tipoId, null);
            return "redirect:/admin/dashboard";
        } catch (RuntimeException e) {
            return "redirect:/admin/registro-entrada?error=" + e.getMessage();
        }
    }

    // El Admin también puede registrar salidas (Modificar información)
    @PostMapping("/registro-salida/{id}")
    public String procesarSalida(@PathVariable Long id) {
        registroService.registrarSalida(id);
        return "redirect:/admin/dashboard";
    }
}