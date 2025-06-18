package bo.gob.bja.suppv.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entitiesDtos.DetallePaqueteDTO;
import bo.gob.bja.suppv.entitiesDtos.PackageToActivateDTO;

public interface IPaqueteHabilitadoService {

    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado);

    public List<PaqueteHabilitado> findPaqueteHabilitadosBySubsidio(Long idSubsidio);

    public PaqueteHabilitado findPrimerPaqueteHabilitadoBySubsidio(Long idSubsidio);

    public PaqueteHabilitado findByid(Long id);

    public PaqueteHabilitado verificarPrimerPaquete(Long idSubsidio);

    public PaqueteHabilitado findByIdPaqueteHabilitadoAndEstado(Long idPaquete, String estado);

    public List<PackageToActivateDTO> getAllPackageToActive(LocalDate fechaInicial, LocalDate fechaFinal);

    public PaqueteHabilitado getFechaUltimoPaquete(Long idSubsidio);

    public List<DetallePaqueteDTO> getDetallePaquetesHabilitados(Long idSubsidio);

    public List<PaqueteHabilitado> verificarPaqueteHabilitado(Long idSubsidio, Integer nroPaquete);

    public List<PackageToActivateDTO> paquetesHabilitadoNoVigentes(String usuarioCreacion,Integer param);
}
