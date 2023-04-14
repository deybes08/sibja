package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IBeneficiarioCondicionDao;
import bo.gob.bja.suppv22.entities.BeneficiarioCondicion;
import bo.gob.bja.suppv22.services.IBeneficiarioCondicionService;

@Service
public class BeneficiarioCondicionServiceImpl implements IBeneficiarioCondicionService{
    
    @Autowired
    private IBeneficiarioCondicionDao beneficiarioCondicionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<BeneficiarioCondicion> findAll(){
        return (List<BeneficiarioCondicion>) beneficiarioCondicionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public BeneficiarioCondicion findById(Long id) {
        return beneficiarioCondicionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public BeneficiarioCondicion save(BeneficiarioCondicion beneficiarioCondicion) {
        return beneficiarioCondicionDao.save(beneficiarioCondicion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        beneficiarioCondicionDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public BeneficiarioCondicion devBeneficiarioCondicionIdpersona(Long idpersona, String tipo){
        return beneficiarioCondicionDao.devBeneficiarioCondicionIdpersona(idpersona, tipo);
    }
}
