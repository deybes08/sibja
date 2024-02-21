package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import java.util.List;

public interface IActividadBeneficiariaService {

    public List<ActividadBeneficiaria> findByActividadIdActividad(Long idActividad);

    public ActividadBeneficiaria save(ActividadBeneficiaria actividadBeneficiaria);
    
    public void delete(Long id);

    public ActividadBeneficiaria findByPersonaIdpersonaAndActividadIdActividad(Long idpersona, Long idActividad);
}
