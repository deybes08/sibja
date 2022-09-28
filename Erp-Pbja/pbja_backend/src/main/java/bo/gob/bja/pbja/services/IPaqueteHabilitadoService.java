package bo.gob.bja.pbja.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.pbja.dto.BeneficiarioHabilitado;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoService {

    public List<PaqueteHabilitado> findAll();

    public PaqueteHabilitado findById(Long id);

    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado);

    public void delete(Long id);
    
    // public List<Paquete> findByPaquete(Paquete paquete);

    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);

    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario);

    public List<BeneficiarioHabilitado> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);
}
