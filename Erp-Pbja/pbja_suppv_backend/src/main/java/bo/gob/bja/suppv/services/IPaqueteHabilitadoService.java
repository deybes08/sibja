package bo.gob.bja.suppv.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadosDTO;

public interface IPaqueteHabilitadoService {

    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado);

    public List<PaqueteHabilitado> findPaqueteHabilitadosBySubsidio(Long idSubsidio);
    
    public PaqueteHabilitado findPrimerPaqueteHabilitadoBySubsidio(Long idSubsidio);
    
    public PaqueteHabilitado findByid(Long id);
    
    public PaqueteHabilitado verificarPrimerPaquete(Long idSubsidio);

    public List<PaqueteHabilitadosDTO> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);
}
