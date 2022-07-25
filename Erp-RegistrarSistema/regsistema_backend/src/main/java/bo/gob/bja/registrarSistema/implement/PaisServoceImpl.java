package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IPaisDao;
import bo.gob.bja.registrarSistema.entities.Pais;
import bo.gob.bja.registrarSistema.services.IPaisService;

@Service
public class PaisServoceImpl implements IPaisService{
    
    @Autowired
    private IPaisDao paisDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Pais> findAll(){
        return (List<Pais>) paisDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Pais findById(Long id) {
        return paisDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Pais save(Pais pais) {
        return paisDao.save(pais);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paisDao.deleteById(id);
    }

    @Override
    public Page<Pais> findByDescripcion(String descripcion, Pageable pageable) {
        return paisDao.findByDescripcion(descripcion, pageable);
    }

    @Override
    public List<Pais> findByEstadoTrue() {
        return paisDao.findByEstadoTrue();
    }
}
