package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoThird.IPersonnelEmployeeThirdDao;
import bo.gob.bja.appReloj.entitiesThird.PersonnelEmployeeThird;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeThirdService;

@Service
public class PersonnelEmployeeThirdServiceImp implements IPersonnelEmployeeThirdService{
    
    @Autowired
    private IPersonnelEmployeeThirdDao personnelEmployeeThirdDao;

    @Override
    public List<PersonnelEmployeeThird> listaPersonalSinValidar() {
        return personnelEmployeeThirdDao.listaPersonalSinValidar();
    }

    @Override
    public PersonnelEmployeeThird save(PersonnelEmployeeThird personnelEmployeeThird) {
        return personnelEmployeeThirdDao.save(personnelEmployeeThird);
    }

    @Override
    public List<PersonnelEmployeeThird> findAll() {
        return personnelEmployeeThirdDao.findAll();
    }
}
