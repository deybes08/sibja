package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IDepartamentoDao;
import bo.gob.bja.suppv.entities.Departamento;
import bo.gob.bja.suppv.services.IDepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService {
    
    @Autowired
    private IDepartamentoDao departamentoDao;
    
    @Override
    public Departamento findById(Long id) {
        return departamentoDao.findById(id).orElse(null);
    }
    
}
