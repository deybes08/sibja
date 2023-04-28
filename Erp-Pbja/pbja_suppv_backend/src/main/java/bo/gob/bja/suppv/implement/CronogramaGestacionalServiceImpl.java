package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.ICronogramaGestacionalDao;
import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.services.ICronogramaGestacionalService;

@Service
public class CronogramaGestacionalServiceImpl implements ICronogramaGestacionalService{
    
    @Autowired
    private ICronogramaGestacionalDao cronogramaGestacionalDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CronogramaGestacional> findAll(){
        return (List<CronogramaGestacional>) cronogramaGestacionalDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CronogramaGestacional findById(Long id) {
        return cronogramaGestacionalDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CronogramaGestacional save(CronogramaGestacional cronogramaGestacional) {
        return cronogramaGestacionalDao.save(cronogramaGestacional);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        cronogramaGestacionalDao.deleteById(id);
    }

    @Override
    public List<CronogramaGestacional> findRangoPaquete(Long id) {
        return cronogramaGestacionalDao.findRangoPaquete(id);
    }

    @Override
    public CronogramaGestacional findBySubsidioAndNroPaquete(Subsidio subsidio, Integer nroPaquete) {
        return cronogramaGestacionalDao.findBySubsidioAndNroPaquete(subsidio, nroPaquete);
    }
}
