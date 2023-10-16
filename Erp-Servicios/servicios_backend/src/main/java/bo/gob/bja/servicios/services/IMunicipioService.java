package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.Municipio;
import bo.gob.bja.servicios.entitiesDtos.MunicipioDTO;
import java.util.List;

public interface IMunicipioService {

    public List<MunicipioDTO> findByIdDepartamento(Long idDepartamento);
    public Municipio findById(Long idMunicipio);
    public List<Municipio> findByCodigo(String codigo);
}
