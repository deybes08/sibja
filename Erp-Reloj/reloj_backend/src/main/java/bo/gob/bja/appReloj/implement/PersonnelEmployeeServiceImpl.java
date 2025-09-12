package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IPersonnelEmployeeDao;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployee;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeSecondaryService;

@Service
public class PersonnelEmployeeServiceImpl implements IPersonnelEmployeeSecondaryService{
    
    @Autowired
    private IPersonnelEmployeeDao personnelEmployeeDao;

    @Override
    @Transactional(readOnly = true)
    public List<PersonnelEmployee> findAll() {
        return (List<PersonnelEmployee>) personnelEmployeeDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonnelEmployee findById(Long id) {
        return personnelEmployeeDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonnelEmployee save(PersonnelEmployee personnelEmployee) {
        return personnelEmployeeDao.save(personnelEmployee);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personnelEmployeeDao.deleteById(id);
    }

    @Override
    public List<PersonnelEmployee> personasDisponiblesAsignacion() {
        return personnelEmployeeDao.personasDisponiblesAsignacion();
    }

    @Override
    public List<PersonnelEmployee> personasHorarioAsignado() {
        return personnelEmployeeDao.personasHorarioAsignado();
    }
}
