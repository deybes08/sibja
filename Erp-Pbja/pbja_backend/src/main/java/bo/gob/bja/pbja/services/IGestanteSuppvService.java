package bo.gob.bja.pbja.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.GestanteSuppv;

public interface IGestanteSuppvService {
    
    public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaGestanteSuppvDos(String documentoDos, Date nacimientoDos);
}
