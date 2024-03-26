package bo.gob.bja.bancarizacion.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.dao.IBeneficiarioSeguimientoDao;
import bo.gob.bja.bancarizacion.entities.BeneficiarioSeguimiento;
import bo.gob.bja.bancarizacion.services.IBeneficiarioSeguimientoService;

@Service
public class BeneficiarioSeguimientoServiceImpl implements IBeneficiarioSeguimientoService {
    
    @Autowired
    private IBeneficiarioSeguimientoDao beneficiarioSeguimientoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<BeneficiarioSeguimiento> findAll(){
        return (List<BeneficiarioSeguimiento>) beneficiarioSeguimientoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public BeneficiarioSeguimiento findById(Long id) {
        return beneficiarioSeguimientoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public BeneficiarioSeguimiento save(BeneficiarioSeguimiento beneficiarioSeguimiento) {
        return beneficiarioSeguimientoDao.save(beneficiarioSeguimiento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        beneficiarioSeguimientoDao.deleteById(id);
    }
}
