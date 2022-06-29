package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.PersonaBJA;

public interface IPersonaBJAService {
    
    public List<PersonaBJA> buscaPersonaBja(String documento, String nacimiento);
}
