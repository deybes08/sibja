package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;

public interface IPersonnelEmployeeTOService {
    
    public List<PersonnelEmployeeTO> findAll();

    public PersonnelEmployeeTO findById(Long id);

    public PersonnelEmployeeTO save(PersonnelEmployeeTO personnelEmployeeTO);

    public void delete(Long id);

    public List<PersonnelEmployeeTO> personasDisponiblesAsignacionTO();

    List<PersonnelEmployeeTO> personasHorarioAsignadoTO();
}
