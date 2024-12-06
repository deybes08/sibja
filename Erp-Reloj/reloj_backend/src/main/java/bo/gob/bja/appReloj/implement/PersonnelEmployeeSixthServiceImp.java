package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoSixth.IPersonnelEmployeeSixthDao;
import bo.gob.bja.appReloj.entitiesSixth.PersonnelEmployeeSixth;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSixthService;

@Service
public class PersonnelEmployeeSixthServiceImp implements IPersonnelEmployeeSixthService{
    
    @Autowired
    private IPersonnelEmployeeSixthDao personnelEmployeeSixthDao;

    @Override
    public List<PersonnelEmployeeSixth> listaPersonalSinValidar() {
        return personnelEmployeeSixthDao.listaPersonalSinValidar();
    }

    @Override
    public PersonnelEmployeeSixth save(PersonnelEmployeeSixth personnelEmployeeSixth) {
        return personnelEmployeeSixthDao.save(personnelEmployeeSixth);
    }

    @Override
    public List<PersonnelEmployeeSixth> findAll() {
        return personnelEmployeeSixthDao.findAll();
    }
}
