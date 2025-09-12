package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployee;

public interface IPersonnelEmployeeSecondaryService {
    
    public List<PersonnelEmployee> findAll();

    public PersonnelEmployee findById(Long id);

    public PersonnelEmployee save(PersonnelEmployee personnelEmployee);

    public void delete(Long id);

    public List<PersonnelEmployee> personasDisponiblesAsignacion();

    List<PersonnelEmployee> personasHorarioAsignado();
}
