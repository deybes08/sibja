package go.gob.presidencia.sai.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import go.gob.presidencia.sai.dao.ITelefonoDao;
import go.gob.presidencia.sai.entities.Telefono;
import go.gob.presidencia.sai.services.ITelefonoService;

@Service
public class TelefonoServiceImpl implements ITelefonoService{
    
    @Autowired
    private ITelefonoDao telefonoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Telefono> findAll(){
        return (List<Telefono>) telefonoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Telefono findById(Long id) {
        return telefonoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Telefono save(Telefono telefono) {
        return telefonoDao.save(telefono);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        telefonoDao.deleteById(id);
    }
}
