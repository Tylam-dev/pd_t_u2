package ec.ambiensa.repo;

import ec.ambiensa.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

    /** Resumen por proyecto: total de villas, disponibles y precio promedio. Filtro opcional por ciudad. */
    @Query("SELECT p.id, p.nombre, p.ciudad, COUNT(v), " +
           "COALESCE(SUM(CASE WHEN v.estado = 'DISPONIBLE' THEN 1 ELSE 0 END), 0), " +
           "COALESCE(AVG(v.precio), 0) " +
           "FROM Proyecto p LEFT JOIN p.villas v " +
           "WHERE (:ciudad = '' OR p.ciudad = :ciudad) " +
           "GROUP BY p.id, p.nombre, p.ciudad ORDER BY p.nombre")
    List<Object[]> resumen(@Param("ciudad") String ciudad);

    @Query("SELECT DISTINCT p.ciudad FROM Proyecto p ORDER BY p.ciudad")
    List<String> ciudades();
}
