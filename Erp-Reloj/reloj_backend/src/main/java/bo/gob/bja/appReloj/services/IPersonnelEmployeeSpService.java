package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;

public interface IPersonnelEmployeeSpService {
    
    public List<PersonnelEmployeeSp> findAll();

    public PersonnelEmployeeSp findById(Long id);

    public PersonnelEmployeeSp save(PersonnelEmployeeSp personnelEmployeeSp);

    public void delete(Long id);

    public List<PersonnelEmployeeSp> personasDisponiblesAsignacionSp();

    public List<PersonnelEmployeeSp> personasHorarioAsignadoSp();
}
