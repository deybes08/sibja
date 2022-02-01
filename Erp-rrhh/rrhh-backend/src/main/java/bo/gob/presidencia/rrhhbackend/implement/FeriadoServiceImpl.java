package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.IFeriadoDao;
import bo.gob.presidencia.rrhhbackend.entities.Feriado;
import bo.gob.presidencia.rrhhbackend.services.IFeriadoService;

@Service
public class FeriadoServiceImpl implements IFeriadoService{
    
    @Autowired
    private IFeriadoDao feriadoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Feriado> findAll(){
        return (List<Feriado>) feriadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Feriado findById(Long id) {
        return feriadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Feriado save(Feriado feriado) {
        return feriadoDao.save(feriado);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        feriadoDao.deleteById(id);
    }
}
