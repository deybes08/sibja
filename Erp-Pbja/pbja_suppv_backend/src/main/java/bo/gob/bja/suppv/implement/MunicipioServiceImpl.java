package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IMunicipioDao;
import bo.gob.bja.suppv.entities.Municipio;
import bo.gob.bja.suppv.services.IMunicipioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MunicipioServiceImpl implements IMunicipioService {
    
    @Autowired
    private IMunicipioDao municipioDao;
    
    @Override
    public Municipio findById(Long id) {
        return municipioDao.findById(id).orElse(null);
    }
    
}
