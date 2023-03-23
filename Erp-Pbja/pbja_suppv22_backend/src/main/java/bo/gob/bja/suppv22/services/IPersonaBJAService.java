package bo.gob.bja.suppv22.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.suppv22.entitiesSecondary.PersonaBJA;

public interface IPersonaBJAService {
    
    public List<PersonaBJA> buscaPersonaBja(String documento, Date nacimiento);
}
