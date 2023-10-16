package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entitiesDtos.DataBeneficiariaDTO;
import bo.gob.bja.servicios.entitiesDtos.MedicoDTO;
import java.util.List;

public interface IPersonaService {
    
    public List<MedicoDTO> findMedicoByIdMunicipio(Long idDepartamento);

    public DataBeneficiariaDTO findDataBeneficiaria(String numeroDocumento);
}
