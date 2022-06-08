package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IRequisitoDao;
import bo.gob.bja.rrhhbackend.entities.Requisito;
import bo.gob.bja.rrhhbackend.services.IRequisitoService;

@Service
public class RequisitoServiceImpl implements IRequisitoService {
    
    @Autowired
    private IRequisitoDao requisitoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Requisito> findAll(){
        return (List<Requisito>) requisitoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Requisito findById(Long id) {
        return requisitoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Requisito save(Requisito requisito) {
        return requisitoDao.save(requisito);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        requisitoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Requisito> findByEstadoTrue(){
        return (List<Requisito>) requisitoDao.findByEstadoTrue();
    }

    @Override
    public Page<Requisito> findByDescripcion(String descripcion, Pageable pageable) {
        return requisitoDao.findByDescripcion(descripcion, pageable);
    }

    @Override
    public List<Requisito> findByGestionSinAsignar(Long idGestion) {
        return requisitoDao.findByGestionSinAsignar(idGestion);
    }
}
