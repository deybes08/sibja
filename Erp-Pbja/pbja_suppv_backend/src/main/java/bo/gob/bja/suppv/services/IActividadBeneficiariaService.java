package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import java.util.List;

public interface IActividadBeneficiariaService {

    public List<ActividadBeneficiaria> findByIdActividad(Integer idActividad);
}
