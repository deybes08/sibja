package bo.gob.bja.bancarizacion.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.daoSecondary.IControlesBeneficiarioDao;
import bo.gob.bja.bancarizacion.daoSecondary.IControlesObservadosDao;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiario;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesObservados;
import bo.gob.bja.bancarizacion.services.IEstadoBeneficiarioService;

@Service
public class EstadoBeneficiarioServiceImpl implements IEstadoBeneficiarioService{
	
	@Autowired
	private IControlesBeneficiarioDao controlesBeneficiarioDao;
	
	@Autowired
	private IControlesObservadosDao controlesObservadosDao;

	@Override
    @Transactional(readOnly = true)
	public Page<ControlesBeneficiario> findAllControlesActivadosUltimaActivacion(Pageable pageable, String busqueda) {
		System.out.println("---- Ci activado-----" + busqueda);
    	return controlesBeneficiarioDao.findAllControlesActivadosUltimaActivacion(pageable, busqueda);
	}

	@Override
    @Transactional(readOnly = true)
	public Page<ControlesBeneficiario> findAllControlesPagadosAbono(Pageable pageable, String busqueda) {
		System.out.println("---- Ci pagado-----" + busqueda);
    	return controlesBeneficiarioDao.findAllControlesPagadosAbono(pageable, busqueda);
	}

	@Override
    @Transactional(readOnly = true)
	public Page<ControlesObservados> findAllControlesObservadosAbono(Pageable pageable, String busqueda) {
		System.out.println("---- Ci obs-----" + busqueda);
    	return controlesObservadosDao.findAllControlesObservadosAbono(pageable, busqueda);
	}

}
