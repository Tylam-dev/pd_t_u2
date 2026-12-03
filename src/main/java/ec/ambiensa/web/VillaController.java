package ec.ambiensa.web;

import ec.ambiensa.model.Villa;
import ec.ambiensa.service.VillaService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/villas")
public class VillaController {
    private final VillaService service;
    public VillaController(VillaService service) { this.service = service; }

    // Listado con filtros, orden y paginacion
    @GetMapping
    public String listar(@RequestParam(defaultValue = "") String estado,
                         @RequestParam(defaultValue = "1000000") double max,
                         @RequestParam(defaultValue = "asc") String orden,
                         @RequestParam(defaultValue = "0") int pagina,
                         Model m) {
        Page<Villa> page = service.buscar(estado, max, orden.equals("asc"), pagina, 3);
        m.addAttribute("page", page);
        m.addAttribute("estado", estado); m.addAttribute("max", max); m.addAttribute("orden", orden);
        return "villas";
    }

    @GetMapping("/nueva")
    public String nueva(Model m) {
        m.addAttribute("villa", null);
        m.addAttribute("proyectos", service.proyectos()); m.addAttribute("tipos", service.tipos());
        return "villa-form";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model m) {
        m.addAttribute("villa", service.obtener(id));
        m.addAttribute("proyectos", service.proyectos()); m.addAttribute("tipos", service.tipos());
        return "villa-form";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam(required = false) Long id, @RequestParam String codigo,
                          @RequestParam double precio, @RequestParam String estado,
                          @RequestParam Long proyectoId, @RequestParam Long tipoId) {
        if (id == null) service.crear(codigo, precio, estado, proyectoId, tipoId);
        else service.actualizar(id, codigo, precio, estado, proyectoId, tipoId);
        return "redirect:/villas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) { service.eliminar(id); return "redirect:/villas"; }
}
