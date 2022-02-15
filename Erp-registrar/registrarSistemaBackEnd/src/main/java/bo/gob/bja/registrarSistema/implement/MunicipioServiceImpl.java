package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IMunicipioDao;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.services.IMunicipioService;

@Service
public class MunicipioServiceImpl implements IMunicipioService{
    
    @Autowired
    private IMunicipioDao municipioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Municipio> findAll(){
        return (List<Municipio>) municipioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Municipio findById(Long id) {
        return municipioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Municipio save(Municipio municipio) {
        return municipioDao.save(municipio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        municipioDao.deleteById(id);
    }
}
