package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IPersonnelEmployeeScPDao;
import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;
import bo.gob.bja.appReloj.services.IPersonnelEmployeeScPService;

@Service
public class PersonnelEmployeeScPServiceImpl implements IPersonnelEmployeeScPService{
    
    @Autowired
    private IPersonnelEmployeeScPDao personnelEmployeeScpDao;

    @Override
    @Transactional(readOnly = true)
    public List<PersonnelEmployeeScP> findAll() {
        return (List<PersonnelEmployeeScP>) personnelEmployeeScpDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PersonnelEmployeeScP findById(Long id) {
        return personnelEmployeeScpDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PersonnelEmployeeScP save(PersonnelEmployeeScP personnelEmployeeScP) {
        return personnelEmployeeScpDao.save(personnelEmployeeScP);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        personnelEmployeeScpDao.deleteById(id);
    }

    @Override
    public List<PersonnelEmployeeScP> personasDisponiblesAsignacionScPs() {
        return personnelEmployeeScpDao.personasDisponiblesAsignacionScPs();
    }

    @Override
    public List<PersonnelEmployeeScP> personasHorarioAsignadoScP() {
        return personnelEmployeeScpDao.personasHorarioAsignadoScP();
    }
}
