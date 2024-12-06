package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesThird.PersonnelEmployeeThird;

public interface IPersonnelEmployeeThirdService {

    public List<PersonnelEmployeeThird> findAll();
    
    public List<PersonnelEmployeeThird> listaPersonalSinValidar();

    public PersonnelEmployeeThird save(PersonnelEmployeeThird personnelEmployeeThird);
}
