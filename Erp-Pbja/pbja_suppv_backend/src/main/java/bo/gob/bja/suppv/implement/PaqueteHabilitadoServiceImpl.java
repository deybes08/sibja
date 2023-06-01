package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.suppv.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;

@Service
public class PaqueteHabilitadoServiceImpl implements IPaqueteHabilitadoService {

    @Autowired
    private IPaqueteHabilitadoDao paqueteHabilitadoDao;

    @Override
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado) {
        return paqueteHabilitadoDao.save(paqueteHabilitado);
    }

    @Override
    public List<PaqueteHabilitado> findPaqueteHabilitadosBySubsidio(Long idSubsidio) {
        return paqueteHabilitadoDao.findPaqueteHabilitadosBySubsidio(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findPrimerPaqueteHabilitadoBySubsidio(Long idSubsidio) {
        return paqueteHabilitadoDao.findPrimerPaqueteHabilitadoBySubsidio(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findByid(Long id) {
        return paqueteHabilitadoDao.findById(id).orElse(null);
    }

    @Override
    public PaqueteHabilitado verificarPrimerPaquete(Long idSubsidio) {
        return paqueteHabilitadoDao.verificarPrimerPaquete(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findByIdPaqueteHabilitadoAndEstado(Long idPaquete, String estado) {
        return paqueteHabilitadoDao.findByIdPaqueteHabilitadoAndEstado(idPaquete, estado);
    }

}
