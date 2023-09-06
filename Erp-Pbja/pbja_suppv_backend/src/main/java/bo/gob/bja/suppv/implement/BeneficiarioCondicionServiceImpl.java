package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IBeneficiarioCondicionDao;
import bo.gob.bja.suppv.entities.BeneficiarioCondicion;
import bo.gob.bja.suppv.services.IBeneficiarioCondicionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BeneficiarioCondicionServiceImpl implements IBeneficiarioCondicionService{
    
    @Autowired
    private IBeneficiarioCondicionDao beneficiarioCondicionDao;
    
    @Override
    @Transactional
    public BeneficiarioCondicion save(BeneficiarioCondicion beneficarioCondicion) {
        return beneficiarioCondicionDao.save(beneficarioCondicion);
    }

    @Override
    public BeneficiarioCondicion findBeneficiarioCondicionActive(Long idPersona) {
        return beneficiarioCondicionDao.findBeneficiarioCondicionActive(idPersona);
    }
    
}
