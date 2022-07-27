package bo.gob.bja.pbja.implement;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.pbja.dao.IBeneficiarioDao;
import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.services.IBeneficiarioService;

@Service
public class BeneficiarioServiceImpl  implements IBeneficiarioService{
	
	@Autowired
	private IBeneficiarioDao beneficiarioDao;

    @Override
    public Beneficiario save(Beneficiario beneficario) {
        return beneficiarioDao.save(beneficario);
    }

    @Override
    public List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimeinto) {
        return beneficiarioDao.findByDocumentoAndFechaNacimiento(nroDocumento, fechaNacimeinto);
    }
}
