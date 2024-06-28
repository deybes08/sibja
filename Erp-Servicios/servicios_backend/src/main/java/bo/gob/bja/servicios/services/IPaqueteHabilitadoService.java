package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entitiesDtos.PaqueteHabilitadosDTO;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public interface IPaqueteHabilitadoService {

    public PaqueteHabilitado findById(Long id);

    public List<PaqueteHabilitadosDTO> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);

    public List<PaqueteHabilitadosDTO> allPaquetesHabilitados(String nroDocumento, Date fechaNacimiento);
    
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado);
    
    public PaqueteHabilitado verificarPaqueteEntregado(Long id);
    
    public List<PaqueteHabilitadosDTO> paqueteHabilitadoBrigada(Long idActividad);
    
    public List<PaqueteHabilitado> verificarBrigada(Long idPaquete);

    public List<PaqueteHabilitado> verificarBrigadaActualParaEntrega(LocalDate fechaEntrega, Long idPaquete);
}
