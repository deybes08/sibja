package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IPersonnelEmployeeTODao;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeTOService;

@Service
public class PersonnelEmployeeTOServiceImpl implements IPersonnelEmployeeTOService{
    
    @Autowired
    private IPersonnelEmployeeTODao personnelEmployeeTODao;

    @Override
    @Transactional(readOnly = true)
    public List<PersonnelEmployeeTO> findAll() {
        return (List<PersonnelEmployeeTO>) personnelEmployeeTODao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonnelEmployeeTO findById(Long id) {
        return personnelEmployeeTODao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonnelEmployeeTO save(PersonnelEmployeeTO personnelEmployeeTO) {
        return personnelEmployeeTODao.save(personnelEmployeeTO);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personnelEmployeeTODao.deleteById(id);
    }

    @Override
    public List<PersonnelEmployeeTO> personasDisponiblesAsignacionTO() {
        return personnelEmployeeTODao.personasDisponiblesAsignacionTO();
    }

    @Override
    public List<PersonnelEmployeeTO> personasHorarioAsignadoTO() {
        return personnelEmployeeTODao.personasHorarioAsignadoTO();
    }
}
