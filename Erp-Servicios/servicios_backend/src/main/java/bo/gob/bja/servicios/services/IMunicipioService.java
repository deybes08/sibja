package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.Municipio;
import java.util.List;

public interface IMunicipioService {

    public List<Municipio> findByIdDepartamento(Long idDepartamento);
}
