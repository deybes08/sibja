package bo.gob.bja.appeo.implement;

import bo.gob.bja.appeo.dao.IPuestosDao;
import bo.gob.bja.appeo.entities.Puestos;
import bo.gob.bja.appeo.services.IPuestosService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PuestosServiceImpl implements IPuestosService{
    
    @Autowired
    private IPuestosDao puestoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Puestos> findByAll(){
        return (List<Puestos>) puestoDao.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Puestos findById(Long id) {
        return puestoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Puestos save(Puestos puestos) {
        return puestoDao.save(puestos);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Puestos> findByEstadoRegistro() {
        return puestoDao.findByEstadoRegistro(true);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Puestos> findPuestos(String descripcion, Pageable pageable) {
        return puestoDao.findPuestos(descripcion, pageable);
    }

    @Override
    public List<Puestos> findPuestosByEscalaSalarial(Long idEscalaSalarial) {
        return puestoDao.findPuestosByEscalaSalarial(idEscalaSalarial);
    }
    
    
}
