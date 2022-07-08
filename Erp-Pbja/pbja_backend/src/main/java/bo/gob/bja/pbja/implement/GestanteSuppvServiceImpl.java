package bo.gob.bja.pbja.implement;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IGestanteSuppvDao;
import bo.gob.bja.pbja.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.pbja.services.IGestanteSuppvService;

@Service
public class GestanteSuppvServiceImpl implements IGestanteSuppvService{
    
    @Autowired
	private IGestanteSuppvDao gestanteSuppvDao;

    @Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaGestanteSuppv(documento, nacimiento);
	}

    @Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaGestanteSuppvDos(String documentoDos, Date nacimientoDos) {
    	return gestanteSuppvDao.buscaGestanteSuppvDos(documentoDos, nacimientoDos);
	}
}
