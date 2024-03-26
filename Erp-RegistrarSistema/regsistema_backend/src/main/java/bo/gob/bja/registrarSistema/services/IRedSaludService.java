package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludService {

    public List<RedSalud> findAll();

    public RedSalud findById(Long id);

    public RedSalud save(RedSalud redSalud);

    public void delete(Long id);

    public Page<RedSalud> findByNombreRedSaludAndDepartamento(String descripcion, Long idDepartamento,
            Pageable pageable);

    public List<RedSalud> findNoAsignados(Long idDepartamento, Long idCentroSalud);
    
    public List<RedSalud> findAllHealthRedAssignedDepartamento(Long idDepartamento);
    
    public List<RedSalud> findAllHealthNetworkAssignedByCodeMunicipality(List<String> codeMunicipality);
}
