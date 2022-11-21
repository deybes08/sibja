package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Provincia;

public interface IProvinciaService {
    
    public List<Provincia> listProvinciasByDepartamento(String codigoDepartamento);
}
