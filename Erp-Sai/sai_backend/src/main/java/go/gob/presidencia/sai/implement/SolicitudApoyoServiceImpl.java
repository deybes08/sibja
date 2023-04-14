package go.gob.presidencia.sai.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import go.gob.presidencia.sai.dao.ISolicitudApoyoDao;
import go.gob.presidencia.sai.entities.SolicitudApoyo;
import go.gob.presidencia.sai.services.ISolicitudApoyoService;

@Service
public class SolicitudApoyoServiceImpl implements ISolicitudApoyoService{
    
    @Autowired
    private ISolicitudApoyoDao solicitudApoyoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<SolicitudApoyo> findAll(){
        return (List<SolicitudApoyo>) solicitudApoyoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public SolicitudApoyo findById(Long id) {
        return solicitudApoyoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public SolicitudApoyo save(SolicitudApoyo solicitudApoyo) {
        return solicitudApoyoDao.save(solicitudApoyo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        solicitudApoyoDao.deleteById(id);
    }
}
