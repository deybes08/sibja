package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesFifth.PersonnelEmployeeFifth;

public interface IPersonnelEmployeeFifthService {

    public List<PersonnelEmployeeFifth> findAll();
    
    public List<PersonnelEmployeeFifth> listaPersonalSinValidar();

    public PersonnelEmployeeFifth save(PersonnelEmployeeFifth personnelEmployeeFifth);
}
