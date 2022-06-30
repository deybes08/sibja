package bo.gob.bja.pbja.implement;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IPersonaBJADao;
import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;
import bo.gob.bja.pbja.services.IPersonaBJAService;

@Service
public class PersonaBJAServiceImpl implements IPersonaBJAService{
    
    @Autowired
	private IPersonaBJADao personaBJADao;

    @Override
    @Transactional(readOnly = true)
	public List<PersonaBJA> buscaPersonaBja(String documento, Date nacimiento) {
    	return personaBJADao.buscaPersonaBja(documento, nacimiento);
	}
}
