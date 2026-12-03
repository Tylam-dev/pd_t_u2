package ec.ambiensa.service;

import ec.ambiensa.model.*;
import ec.ambiensa.repo.*;
import jakarta.persistence.EntityManager;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/** CRUD de Villa. Cada metodo de escritura corre en una transaccion (@Transactional). */
@Service
public class VillaService {
    private final VillaRepository villas;
    private final EntityManager em;

    public VillaService(VillaRepository villas, EntityManager em) { this.villas = villas; this.em = em; }

    // READ (con filtrado, ordenamiento y paginacion)
    @Transactional(readOnly = true)
    public Page<Villa> buscar(String estado, double max, boolean asc, int pagina, int tamano) {
        Pageable pg = PageRequest.of(pagina, tamano);
        return asc ? villas.buscarPaginado(estado, max, pg) : villas.buscarPaginadoDesc(estado, max, pg);
    }

    @Transactional(readOnly = true)
    public Villa obtener(Long id) { return villas.findById(id).orElseThrow(); }

    // CREATE
    @Transactional
    public Villa crear(String codigo, double precio, String estado, Long proyectoId, Long tipoId) {
        Villa v = new Villa(codigo, precio, estado,
                em.getReference(Proyecto.class, proyectoId), em.getReference(TipoVilla.class, tipoId));
        return villas.save(v);                       // persist -> INSERT
    }

    // UPDATE: la entidad esta "managed"; Hibernate detecta el cambio y genera el UPDATE al confirmar
    @Transactional
    public void actualizar(Long id, Long versionForm, String codigo, double precio, String estado, Long proyectoId, Long tipoId) {
        Villa v = villas.findById(id).orElseThrow();
        // Control optimista: si la villa cambio desde que se abrio el formulario, la version ya no coincide
        if (versionForm != null && !versionForm.equals(v.getVersion()))
            throw new ObjectOptimisticLockingFailureException(Villa.class, id);
        v.setCodigo(codigo); v.setPrecio(precio); v.setEstado(estado);
        v.setProyecto(em.getReference(Proyecto.class, proyectoId));
        v.setTipo(em.getReference(TipoVilla.class, tipoId));
    }

    // DELETE
    @Transactional
    public void eliminar(Long id) { villas.deleteById(id); }   // remove -> DELETE

    @Transactional(readOnly = true)
    public List<Proyecto> proyectos() { return em.createQuery("SELECT p FROM Proyecto p ORDER BY p.nombre", Proyecto.class).getResultList(); }

    @Transactional(readOnly = true)
    public List<TipoVilla> tipos() { return em.createQuery("SELECT t FROM TipoVilla t ORDER BY t.nombre", TipoVilla.class).getResultList(); }
}
