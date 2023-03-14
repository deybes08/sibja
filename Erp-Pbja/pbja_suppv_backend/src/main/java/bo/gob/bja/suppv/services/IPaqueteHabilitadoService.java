package bo.gob.bja.suppv.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.suppv.dto.BeneficiarioHabilitado;
import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoService {

    public List<PaqueteHabilitado> findAll();

    public PaqueteHabilitado findById(Long id);

    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado);

    public void delete(Long id);

    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);

    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario);

    public List<BeneficiarioHabilitado> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);
}
