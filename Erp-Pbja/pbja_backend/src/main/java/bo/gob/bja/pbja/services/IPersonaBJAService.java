package bo.gob.bja.pbja.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;

public interface IPersonaBJAService {
    
    public List<PersonaBJA> buscaPersonaBja(String documento, Date nacimiento);
}
