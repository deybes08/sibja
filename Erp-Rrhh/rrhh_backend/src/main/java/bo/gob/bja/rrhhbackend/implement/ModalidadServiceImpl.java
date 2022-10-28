package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IModalidadDao;
import bo.gob.bja.rrhhbackend.entities.Modalidad;
import bo.gob.bja.rrhhbackend.services.IModalidadService;

@Service
public class ModalidadServiceImpl implements IModalidadService{
    
    @Autowired
    private IModalidadDao modalidadDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Modalidad> findAll(){
        return (List<Modalidad>) modalidadDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Modalidad findById(Long id) {
        return modalidadDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Modalidad save(Modalidad modalidad) {
        return modalidadDao.save(modalidad);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        modalidadDao.deleteById(id);
    }

    @Override
    public Page<Modalidad> findByDescripcion(String descripcion, Pageable pageable) {
        return modalidadDao.findByDescripcion(descripcion, pageable);
    }

    @Override
    public List<Modalidad> findByEstadoTrue() {
        return modalidadDao.findByEstadoTrue();
    }
}
