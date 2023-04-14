package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IDetalleCausaDao;
import bo.gob.bja.suppv22.entities.Causa;
import bo.gob.bja.suppv22.entities.DetalleCausa;
import bo.gob.bja.suppv22.services.IDetalleCausaService;


@Service
public class DetalleCausaServiceImpl implements IDetalleCausaService{
    
    @Autowired
    private IDetalleCausaDao detalleCausaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetalleCausa> findAll(){
        return (List<DetalleCausa>) detalleCausaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleCausa findById(Long id) {
        return detalleCausaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleCausa save(DetalleCausa detalleCausa) {
        return detalleCausaDao.save(detalleCausa);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleCausaDao.deleteById(id);
    }

    @Override
    public List<DetalleCausa> findByCausa(Causa causa) {
        return detalleCausaDao.findByCausa(causa);
    }

    @Override
    public DetalleCausa devDetalleCausaPorSubsidio(Long idSubsidio) {
        return detalleCausaDao.devDetalleCausaPorSubsidio(idSubsidio);
    }
}
