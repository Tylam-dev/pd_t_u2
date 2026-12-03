package ec.ambiensa.web;

import ec.ambiensa.model.Villa;
import ec.ambiensa.service.VillaService;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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
    public String guardar(@RequestParam(required = false) Long id, @RequestParam(required = false) Long version,
                          @RequestParam String codigo, @RequestParam double precio, @RequestParam String estado,
                          @RequestParam Long proyectoId, @RequestParam Long tipoId, RedirectAttributes ra) {
        try {
            if (id == null) service.crear(codigo, precio, estado, proyectoId, tipoId);
            else service.actualizar(id, version, codigo, precio, estado, proyectoId, tipoId);
            ra.addFlashAttribute("mensaje", "Villa guardada correctamente.");
        } catch (ObjectOptimisticLockingFailureException e) {   // otro usuario la modifico antes (@Version)
            ra.addFlashAttribute("error", "Conflicto: otro usuario modifico esta villa. Se cancelo el cambio; vuelve a abrirla y editala.");
        } catch (DataAccessException e) {            // por ejemplo, codigo repetido (UNIQUE)
            ra.addFlashAttribute("error", "No se pudo guardar: el codigo de villa ya existe o falta un dato.");
        }
        return "redirect:/villas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        try { service.eliminar(id); ra.addFlashAttribute("mensaje", "Villa eliminada."); }
        catch (DataAccessException e) {              // clave foranea: la villa tiene reservas
            ra.addFlashAttribute("error", "No se puede eliminar: la villa tiene reservas asociadas.");
        }
        return "redirect:/villas";
    }
}
