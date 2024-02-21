package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IActividadBeneficiariaDao extends JpaRepository<ActividadBeneficiaria, Long> {
    
    List<ActividadBeneficiaria> findByActividadIdActividad(Long idActividad);

    ActividadBeneficiaria findByPersonaIdpersonaAndActividadIdActividad(Long idpersona, Long idActividad);
}
