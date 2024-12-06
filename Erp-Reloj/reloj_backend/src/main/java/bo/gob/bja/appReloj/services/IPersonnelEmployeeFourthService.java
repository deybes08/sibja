package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesFourth.PersonnelEmployeeFourth;

public interface IPersonnelEmployeeFourthService {

    public List<PersonnelEmployeeFourth> findAll();

    public List<PersonnelEmployeeFourth> listaPersonalSinValidar();

    public PersonnelEmployeeFourth save(PersonnelEmployeeFourth personnelEmployeeFourth);
}
