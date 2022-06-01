package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludService {
    
    public List<RedSalud> findAll();

    public RedSalud findById(Long id);

    public RedSalud save(RedSalud redSalud);

    public void delete(Long id);

    public Page<RedSalud> findByNombreRedSaludAndMunicipioOrderByNombreRedSaludDesc(String descripcion, Municipio municipio, Pageable pageable);

    public List<RedSalud> findByMunicipioAndEstadoTrue(Municipio municipio);

    public List<RedSalud> findNoAsignados(Long idMunicipio, Long idCentroSalud);

    public Page<RedSalud> findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(String descripcion, Departamento departamento, Pageable pageable);

    public Page<RedSalud> findByNombreRedSaludAndDepartamentoProvincia(String descripcion, Departamento departamento, Provincia provincia, Pageable pageable);

    public Page<RedSalud> findByNombreRedSaludAndDepartamentoProvinciaMunicipio(String descripcion, Departamento departamento,
    Provincia provincia, Municipio municipio, Pageable pageable);
}
