package bo.gob.bja.pbja.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.CorresponsabilidadSuppv;
import bo.gob.bja.pbja.entitiesSecondary.GestanteSuppv;

public interface IGestanteSuppvService {
    
    public List<GestanteSuppv> buscaDatosPersonaGestanteBja(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaGestanteBjaPic(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaTitularGestantePic(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaElegible(String documento, Date nacimiento);

    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long idGestante);

    public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento);

}
