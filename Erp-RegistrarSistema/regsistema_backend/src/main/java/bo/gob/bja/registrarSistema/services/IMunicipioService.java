package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IMunicipioService {
    
    public List<Municipio> findAll();

    public Municipio findById(Long id);

    public Municipio save(Municipio municipio);

    public void delete(Long id);

    public Page<Municipio> findByDescripcionAndProvinciaOrderByDescripcionDesc(String descripcion, Provincia provincia, Pageable pageable);

    public List<Municipio> findByProvinciaAndEstadoTrue(Provincia provincia);

    public List<Municipio> findMunicipiosLibrePorMemorandumAndProvincia(Long idMemorandum, Long idProvincia);

    public List<Municipio> findMunicipiosAsignadosAllMedico(Long idPersona);

    public List<Municipio> findMunicipiosLibresByRedSaludAndProvincia(Long idProvincia, Long idRedSalud);

    public Municipio findByCodigoAndEstadoTrue(String codigoMunicipio);
    
    public List<Municipio> findMunicipiosSinAsignar(Long idDepartamento, Long idOrganigramaDetalle);
    
    public List<Municipio> findMunicipiosPorDepartamento(Long idDepartamento);

    public List<Municipio> findMunicipiosByDepartamento(Long idDepartamento);

    public List<Municipio> findAllMunicipiosActivos();
    
    public List<Municipio> findAllMunicipalityAssignedByCodeDepartamento(List<String> codeDepartment);
}
