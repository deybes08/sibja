package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IAdendaDao;
import bo.gob.bja.rrhhbackend.entities.Adenda;
import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.services.IAdendaService;

@Service
public class AdendaServiceImpl implements IAdendaService {
    
    @Autowired
    private IAdendaDao adendaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Adenda> findAll(){
        return (List<Adenda>) adendaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Adenda findById(Long id) {
        return adendaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Adenda save(Adenda adenda) {
        return adendaDao.save(adenda);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        adendaDao.deleteById(id);
    }

    @Override
    public Adenda findByEstadoTrue() {
        return adendaDao.findByEstadoTrue();
    }

    @Override
    public List<Adenda> findByContrato(Contrato contrato) {
        return adendaDao.findByContrato(contrato);
    }

    @Override
    public List<Adenda> findByContratoAndEstadoTrue(Contrato contrato) {
        return adendaDao.findByContratoAndEstadoTrue(contrato);
    }
}
