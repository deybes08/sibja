package bo.gob.bja.migrador.implement;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.migrador.daoSecondary.IGestanteSuppvDao;
import bo.gob.bja.migrador.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.migrador.services.IGestanteSuppvService;

@Service
public class GestanteSuppvServiceImpl implements IGestanteSuppvService{
    
    @Autowired
	private IGestanteSuppvDao gestanteSuppvDao;

	@Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaGestanteBja(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaDatosPersonaGestanteBja(documento, nacimiento);
	}

	@Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaGestanteBjaPic(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaDatosPersonaGestanteBjaPic(documento, nacimiento);
	}

	@Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaTitularGestantePic(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaDatosPersonaTitularGestantePic(documento, nacimiento);
	}

	@Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaElegible(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaDatosPersonaElegible(documento, nacimiento);
	}

    @Override
    @Transactional(readOnly = true)
	public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento) {
    	return gestanteSuppvDao.buscaGestanteSuppv(documento, nacimiento);
	}
}
