package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.dao.IBeneficiarioDao;
import bo.gob.bja.buzon.entities.Beneficiario;
import bo.gob.bja.buzon.services.IBeneficiarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BeneficarioServiceImpl implements IBeneficiarioService {

    @Autowired
    private IBeneficiarioDao beneficarioDao;

    @Override
    @Transactional(readOnly = true)
    public Page<Beneficiario> findAll(Pageable page) {
        return (Page<Beneficiario>) beneficarioDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public Beneficiario findById(Long id) {
        return beneficarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Beneficiario save(Beneficiario entidadbancaria) {
        return beneficarioDao.save(entidadbancaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        beneficarioDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Beneficiario findByDocumentoIdentidad(String documentoIdentidad) {
        return beneficarioDao.findByDocumentoIdentidad(documentoIdentidad);
    }

}
