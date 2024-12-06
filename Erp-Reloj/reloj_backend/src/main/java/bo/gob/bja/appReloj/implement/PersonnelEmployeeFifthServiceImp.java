package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoFifth.IPersonnelEmployeeFifthDao;
import bo.gob.bja.appReloj.entitiesFifth.PersonnelEmployeeFifth;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeFifthService;

@Service
public class PersonnelEmployeeFifthServiceImp implements IPersonnelEmployeeFifthService{
    
    @Autowired
    private IPersonnelEmployeeFifthDao personnelEmployeeFifthDao;

    @Override
    public List<PersonnelEmployeeFifth> listaPersonalSinValidar() {
        return personnelEmployeeFifthDao.listaPersonalSinValidar();
    }

    @Override
    public PersonnelEmployeeFifth save(PersonnelEmployeeFifth personnelEmployeeFifth) {
        return personnelEmployeeFifthDao.save(personnelEmployeeFifth);
    }

    @Override
    public List<PersonnelEmployeeFifth> findAll() {
        return personnelEmployeeFifthDao.findAll();
    }
}
