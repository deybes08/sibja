package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;

public interface IPersonnelEmployeeScPService {

    public List<PersonnelEmployeeScP> findAll();

    public PersonnelEmployeeScP findById(Long id);

    public PersonnelEmployeeScP save(PersonnelEmployeeScP personnelEmployeeScP);

    public void delete(Long id);

    public List<PersonnelEmployeeScP> personasDisponiblesAsignacionScPs();

    List<PersonnelEmployeeScP> personasHorarioAsignadoScP();
} 
