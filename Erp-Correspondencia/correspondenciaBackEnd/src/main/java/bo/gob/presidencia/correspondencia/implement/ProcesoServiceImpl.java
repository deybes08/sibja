package bo.gob.presidencia.correspondencia.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.correspondencia.dao.IProcesoDao;
import bo.gob.presidencia.correspondencia.entities.Proceso;
import bo.gob.presidencia.correspondencia.services.IProcesoService;

@Service
public class ProcesoServiceImpl implements IProcesoService {
    
    @Autowired
    private IProcesoDao procesoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Proceso> findAll(){
        return (List<Proceso>) procesoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Proceso findById(Long id) {
        return procesoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Proceso save(Proceso proceso) {
        return procesoDao.save(proceso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        procesoDao.deleteById(id);
    }

    @Override
    public Page<Proceso> buscarProceso(String proceso, Pageable pageable) {
        return procesoDao.buscarProceso(proceso, pageable);
    }
}
