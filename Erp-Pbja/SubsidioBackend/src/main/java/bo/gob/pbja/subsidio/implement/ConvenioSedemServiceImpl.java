package bo.gob.pbja.subsidio.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.pbja.subsidio.dao.IConvenioSedemDao;
import bo.gob.pbja.subsidio.entities.ConvenioSedem;
import bo.gob.pbja.subsidio.services.IConvenioSedemService;

@Service
public class ConvenioSedemServiceImpl implements IConvenioSedemService{
    
    @Autowired
    private IConvenioSedemDao convenioSedemDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ConvenioSedem> findAll(){
        return (List<ConvenioSedem>) convenioSedemDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ConvenioSedem findById(Long id) {
        return convenioSedemDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ConvenioSedem save(ConvenioSedem convenioSedem) {
        return convenioSedemDao.save(convenioSedem);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        convenioSedemDao.deleteById(id);
    }
}
