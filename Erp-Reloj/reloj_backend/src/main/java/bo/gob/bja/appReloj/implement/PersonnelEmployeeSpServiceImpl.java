package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.appReloj.daoSecondary.IPersonnelEmployeeSpDao;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSpService;

@Service
public class PersonnelEmployeeSpServiceImpl implements IPersonnelEmployeeSpService{
    
    @Autowired
    private IPersonnelEmployeeSpDao personnelEmployeeSpDao;

    @Override
    @Transactional(readOnly = true)
    public List<PersonnelEmployeeSp> findAll() {
        return (List<PersonnelEmployeeSp>) personnelEmployeeSpDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonnelEmployeeSp findById(Long id) {
        return personnelEmployeeSpDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonnelEmployeeSp save(PersonnelEmployeeSp personnelEmployeeSp) {
        return personnelEmployeeSpDao.save(personnelEmployeeSp);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personnelEmployeeSpDao.deleteById(id);
    }

    @Override
    public List<PersonnelEmployeeSp> personasDisponiblesAsignacionSp() {
        return personnelEmployeeSpDao.personasDisponiblesAsignacionSp();
    }

    @Override
    public List<PersonnelEmployeeSp> personasHorarioAsignadoSp() {
        return personnelEmployeeSpDao.personasHorarioAsignadoSp();
    }
}
