package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeCB;

public interface IPersonnelEmployeeCBService {
    
    public List<PersonnelEmployeeCB> findAll();

    public PersonnelEmployeeCB findById(Long id);

    public PersonnelEmployeeCB save(PersonnelEmployeeCB personnelEmployeeCB);

    public void delete(Long id);

    public List<PersonnelEmployeeCB> personasDisponiblesAsignacionCB();

    List<PersonnelEmployeeCB> personasHorarioAsignadoCB();
}
