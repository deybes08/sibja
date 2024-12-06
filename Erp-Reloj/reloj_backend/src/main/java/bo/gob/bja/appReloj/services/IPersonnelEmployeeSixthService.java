package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSixth.PersonnelEmployeeSixth;

public interface IPersonnelEmployeeSixthService {

    public List<PersonnelEmployeeSixth> findAll();
    
    public List<PersonnelEmployeeSixth> listaPersonalSinValidar();

    public PersonnelEmployeeSixth save(PersonnelEmployeeSixth personnelEmployeeSixth);
}
