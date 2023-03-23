package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IAsignacionRedsaludCentrosaludDao extends JpaRepository<AsignacionRedsaludCentrosalud, Long> {
    
    List<AsignacionRedsaludCentrosalud> findByCentroSaludOrderByEstadoDesc(CentroSalud centroSalud);

    AsignacionRedsaludCentrosalud findByCentroSaludAndEstadoTrue(CentroSalud centroSalud);

    List<AsignacionRedsaludCentrosalud> findByRedSaludAndEstadoTrue(RedSalud redSalud);
}
