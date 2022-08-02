package bo.gob.bja.pbjaGerencial.implement;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionPagosDTODao;
import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionPagosDTOMesDao;
import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionPagosMontosDTODao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTO;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosDTOMes;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosMontosDTO;
import bo.gob.bja.pbjaGerencial.services.IActivacionPagosDTOService;

@Service
public class ActivacionPagosDTOServiceImpl implements IActivacionPagosDTOService{
	
	@Autowired
    private IActivacionPagosDTODao activacionPagosDTODao;
	
	@Autowired
    private IActivacionPagosDTOMesDao activacionPagosDTOMesDao;
	
	@Autowired
    private IActivacionPagosMontosDTODao activacionPagosMontosDTODao;

    @Override
    @Transactional(readOnly = true)
	public List<ActivacionPagosDTO> listPagosSintesis(Date fechaInicio, Date fechaFin, String depto) {
		return (List<ActivacionPagosDTO>) activacionPagosDTODao.listPagosSintesis(fechaInicio, fechaFin, depto);
	}

    @Override
    @Transactional(readOnly = true)
	public List<ActivacionPagosDTO> listActivacionSintesis(Date fechaInicio, Date fechaFin) {
		return (List<ActivacionPagosDTO>) activacionPagosDTODao.listActivacionSintesis(fechaInicio, fechaFin);
	}

    @Override
    @Transactional(readOnly = true)
	public List<ActivacionPagosDTOMes> listActivacionMesSintesis(Date fechaInicio, Date fechaFin, String depto) {
		return (List<ActivacionPagosDTOMes>) activacionPagosDTOMesDao.listActivacionMesSintesis(fechaInicio, fechaFin, depto);
	}

    @Override
    @Transactional(readOnly = true)
	public List<ActivacionPagosMontosDTO> listActivacionPagosMontos(Date fechaInicio, Date fechaFin, String depto) {
		return (List<ActivacionPagosMontosDTO>) activacionPagosMontosDTODao.listActivacionPagosMontos(fechaInicio, fechaFin, depto); 
	}

}
