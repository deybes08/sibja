package bo.gob.pbja.bancarizacion.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.pbja.bancarizacion.dao.IBeneficiarioDao;
import bo.gob.pbja.bancarizacion.entities.Beneficiario;
import bo.gob.pbja.bancarizacion.services.IBeneficiarioService;

@Service
public class BeneficiarioServiceImpl  implements IBeneficiarioService{
	
	@Autowired
	private IBeneficiarioDao beneficiarioDao;

    @Override
    @Transactional(readOnly = true)
	public List<Beneficiario> findAll() {
        return (List<Beneficiario>) beneficiarioDao.findAll();
	}

    @Override
    @Transactional
	public Beneficiario findById(Long id) {
        return beneficiarioDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public Beneficiario save(Beneficiario beneficiario) {
        return beneficiarioDao.save(beneficiario);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	beneficiarioDao.deleteById(id);		
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Beneficiario> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado, String departamento) {
    	return beneficiarioDao.findAllBeneficiarios(pageable,busqueda,verificado,departamento);
	}

	@Override
    @Transactional(readOnly = true)
	public Beneficiario findByIdAndCodigoUnico(Long id,Long codigoUnico) {
		return beneficiarioDao.findByIdAndCodigoUnico(id, codigoUnico);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Beneficiario> findAllBeneficiariosObservados(Pageable pageable, String busqueda) {
    	return beneficiarioDao.findAllBeneficiariosObservados(pageable, busqueda);
	}
}
