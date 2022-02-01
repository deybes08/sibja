package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.IArchivadoDao;
import bo.gob.presidencia.correspondencia.entities.Archivado;
import bo.gob.presidencia.correspondencia.services.IArchivadoService;

@Service
public class ArchivadoServiceImpl implements IArchivadoService{
    
    @Autowired
    private IArchivadoDao archivadoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Archivado> findAll(){
        return (List<Archivado>) archivadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Archivado findById(Long id) {
        return archivadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Archivado save(Archivado archivado) {
        return archivadoDao.save(archivado);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        archivadoDao.deleteById(id);
    }
}
