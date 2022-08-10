package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;
import bo.gob.bja.pbja.services.IPaqueteHabilitadoService;

@Service
public class PaqueteHabilitadoServiceImpl implements IPaqueteHabilitadoService{
    
    @Autowired
    private IPaqueteHabilitadoDao paqueteHabilitadoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteHabilitado> findAll(){
        return (List<PaqueteHabilitado>) paqueteHabilitadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PaqueteHabilitado findById(Long id) {
        return paqueteHabilitadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado) {
        return paqueteHabilitadoDao.save(paqueteHabilitado);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteHabilitadoDao.deleteById(id);
    }

    @Override
    public List<Paquete> findByPaquete(Paquete paquete) {
        return paqueteHabilitadoDao.findByPaquete(paquete);
    }

    @Override
    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio) {
        return paqueteHabilitadoDao.findByControlSubsidio(controlSubsidio);
    }

    @Override
    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario) {
        return paqueteHabilitadoDao.devPaqueteHabilitado(idBeneficiario);
    }
    
}
