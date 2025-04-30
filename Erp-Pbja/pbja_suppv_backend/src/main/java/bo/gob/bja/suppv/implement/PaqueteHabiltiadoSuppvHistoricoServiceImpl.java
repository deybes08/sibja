package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IPaqueteHabiltiadoSuppvHistoricoDao;
import bo.gob.bja.suppv.entities.PaqueteHabiltiadoSuppvHistorico;
import bo.gob.bja.suppv.services.IPaqueteHabiltiadoSuppvHistoricoService;

@Service
public class PaqueteHabiltiadoSuppvHistoricoServiceImpl implements IPaqueteHabiltiadoSuppvHistoricoService {
    
    @Autowired
    private IPaqueteHabiltiadoSuppvHistoricoDao paqueteHabiltiadoSuppvHistoricoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteHabiltiadoSuppvHistorico> findAll(){
        return (List<PaqueteHabiltiadoSuppvHistorico>) paqueteHabiltiadoSuppvHistoricoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PaqueteHabiltiadoSuppvHistorico findById(Long id) {
        return paqueteHabiltiadoSuppvHistoricoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PaqueteHabiltiadoSuppvHistorico save(PaqueteHabiltiadoSuppvHistorico personaSuppvHistorico) {
        return paqueteHabiltiadoSuppvHistoricoDao.save(personaSuppvHistorico);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteHabiltiadoSuppvHistoricoDao.deleteById(id);
    }

    @Override
    public List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByPersonaPostgres(Long id) {
        return paqueteHabiltiadoSuppvHistoricoDao.findPaquetesByPersonaPostgres(id);
    }

    @Override
    public List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByUsuario(String usuario) {
        return paqueteHabiltiadoSuppvHistoricoDao.findPaquetesByUsuario(usuario);
    }
}
