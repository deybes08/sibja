package bo.gob.bja.pbja.implement;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.pbja.dao.ISubsidioDao;
import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;
import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.services.ISubsidioService;

@Service
public class SubsidioServiceImpl implements ISubsidioService{
    
    @Autowired
    private ISubsidioDao subsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Subsidio> findAll(){
        return (List<Subsidio>) subsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Subsidio findById(Long id) {
        return subsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Subsidio save(Subsidio subsidio) {
        return subsidioDao.save(subsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        subsidioDao.deleteById(id);
    }

    @Override
    public List<CorresponsabilidadMadre> findByCorresponsabilidadMadre(CorresponsabilidadMadre corresponsabilidadMadre) {
        return subsidioDao.findByCorresponsabilidadMadre(corresponsabilidadMadre);
    }
}
