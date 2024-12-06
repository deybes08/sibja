package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoFourth.IPersonnelEmployeeFourthDao;
import bo.gob.bja.appReloj.entitiesFourth.PersonnelEmployeeFourth;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeFourthService;

@Service
public class PersonnelEmployeeFourthServiceImp implements IPersonnelEmployeeFourthService{
    
    @Autowired
    private IPersonnelEmployeeFourthDao personnelEmployeeFourthDao;

    @Override
    public List<PersonnelEmployeeFourth> listaPersonalSinValidar() {
        return personnelEmployeeFourthDao.listaPersonalSinValidar();
    }

    @Override
    public PersonnelEmployeeFourth save(PersonnelEmployeeFourth personnelEmployeeFourth) {
        return personnelEmployeeFourthDao.save(personnelEmployeeFourth);
    }

    @Override
    public List<PersonnelEmployeeFourth> findAll() {
        return personnelEmployeeFourthDao.findAll();
    }
}
