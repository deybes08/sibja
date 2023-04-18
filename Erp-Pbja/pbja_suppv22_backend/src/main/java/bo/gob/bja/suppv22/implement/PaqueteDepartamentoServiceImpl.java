package bo.gob.bja.suppv22.implement;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.suppv22.entities.Paquete;
import bo.gob.bja.suppv22.dao.IPaqueteDepartamentoDao;
import bo.gob.bja.suppv22.entities.PaqueteDepartamento;
import bo.gob.bja.suppv22.services.IPaqueteDepartamentoService;

@Service
public class PaqueteDepartamentoServiceImpl implements IPaqueteDepartamentoService{
    
    @Autowired
    private IPaqueteDepartamentoDao paqueteDepartamentoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteDepartamento> findAll(){
        return (List<PaqueteDepartamento>) paqueteDepartamentoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PaqueteDepartamento findById(Long id) {
        return paqueteDepartamentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PaqueteDepartamento save(PaqueteDepartamento paqueteDepartamento) {
        return paqueteDepartamentoDao.save(paqueteDepartamento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteDepartamentoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PaqueteDepartamento> findPaqueteDepartamentos(String descripcion,Pageable pageable) {
        return paqueteDepartamentoDao.findPaqueteDepartamentos(descripcion,pageable);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteDepartamento> findByPaquete(Paquete paquete) {
        return paqueteDepartamentoDao.findByPaquete(paquete);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaqueteDepartamento> findByDepartamentoIdDepartamento(Long idDepartamento) {
        return paqueteDepartamentoDao.findByDepartamentoIdDepartamento(idDepartamento);
    }

    
}