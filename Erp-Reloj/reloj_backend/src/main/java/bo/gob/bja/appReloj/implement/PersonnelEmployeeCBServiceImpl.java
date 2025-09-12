package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IPersonnelEmployeeCBDao;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeCB;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeCBService;

@Service
public class PersonnelEmployeeCBServiceImpl implements IPersonnelEmployeeCBService{
    
    @Autowired
    private IPersonnelEmployeeCBDao personnelEmployeeCBDao;

    @Override
    @Transactional(readOnly = true)
    public List<PersonnelEmployeeCB> findAll() {
        return (List<PersonnelEmployeeCB>) personnelEmployeeCBDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonnelEmployeeCB findById(Long id) {
        return personnelEmployeeCBDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonnelEmployeeCB save(PersonnelEmployeeCB personnelEmployeeCB) {
        return personnelEmployeeCBDao.save(personnelEmployeeCB);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personnelEmployeeCBDao.deleteById(id);
    }

    @Override
    public List<PersonnelEmployeeCB> personasDisponiblesAsignacionCB() {
        return personnelEmployeeCBDao.personasDisponiblesAsignacionCB();
    }

    @Override
    public List<PersonnelEmployeeCB> personasHorarioAsignadoCB() {
        return personnelEmployeeCBDao.personasHorarioAsignadoCB();
    }
}
