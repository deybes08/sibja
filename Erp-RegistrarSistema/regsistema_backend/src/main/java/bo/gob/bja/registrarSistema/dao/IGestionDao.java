package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Gestion;

public interface IGestionDao extends JpaRepository<Gestion, Long> {

    Gestion findByEstado(String estado);

    @Query(value = "select * \n"
            + "from nucleo.gestion g \n"
            + "order by g.id_gestion desc", nativeQuery = true)
    List<Gestion> listGestionOrderByDesc();
}
