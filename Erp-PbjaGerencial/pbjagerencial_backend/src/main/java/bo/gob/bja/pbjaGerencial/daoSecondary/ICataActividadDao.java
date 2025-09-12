package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.CataActividad;

public interface ICataActividadDao extends JpaRepository<CataActividad, Long> {

    @Query(value = "select * \n"
            + "from CataActividad ca \n"
            + "where ca.EstadoRegistro <> 2", nativeQuery = true)
    List<CataActividad> listActividadActivos();
}
