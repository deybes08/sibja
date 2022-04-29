package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.Provincia;

public interface IProvinciaService {
    
    public List<Provincia> listProvinciasByDepartamento(Long IdDepartamento);
}
