package ec.ambiensa.web;

import ec.ambiensa.repo.ProyectoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/proyectos")
public class ProyectoController {
    private final ProyectoRepository repo;
    public ProyectoController(ProyectoRepository repo) { this.repo = repo; }

    @GetMapping
    public String listar(@RequestParam(defaultValue = "") String ciudad, Model m) {
        m.addAttribute("filas", repo.resumen(ciudad));
        m.addAttribute("ciudades", repo.ciudades());
        m.addAttribute("ciudad", ciudad);
        return "proyectos";
    }
}
