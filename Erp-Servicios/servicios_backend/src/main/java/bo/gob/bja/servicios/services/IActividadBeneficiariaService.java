package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entitiesDtos.ActividadBeneficiariaDTO;
import java.util.Date;
import java.util.List;


public interface IActividadBeneficiariaService {
    
    public List<ActividadBeneficiariaDTO> beneficiariasHabilitadasActividades(Long idDoctor,Long idMunicipio,Date fechaBrigada);
}
