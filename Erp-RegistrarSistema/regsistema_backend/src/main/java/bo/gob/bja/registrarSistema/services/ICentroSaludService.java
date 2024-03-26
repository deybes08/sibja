package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface ICentroSaludService {
    
    public List<CentroSalud> findAll();

    public CentroSalud findById(Long id);

    public CentroSalud save(CentroSalud centroSalud);

    public void delete(Long id);

    public Page<CentroSalud> findByDescripcionAndMunicipioOrderByCodigoDesc(String descripcion, Municipio municipio, Pageable pageable);

    public Page<CentroSalud> findByDescripcionAndRedSaludAsignados(String descripcion, RedSalud redSalud, Pageable pageable);

    public List<CentroSalud> findCentroSaludDisponiblesByMunicipio(Municipio municipio);

    public List<CentroSalud> findCentroSaludByDepartamento(Long idDepartamento);

    public List<CentroSalud> findCentroSaludByMunicipioAndAsignacionMedico(Long idMunicipio, Long idPersona);
    
    public List<CentroSalud> findAllCentrosSaludAsignadosMedico(Long idPersona);
    
    public List<CentroSalud> centrosAsignadosMedico(Long idPersona);

    public List<CentroSalud> findAllCentrosSaludAsignadosMedicoMunicipio(Long idMunicipio, Long idPersona);
    
    public List<CentroSalud> findAllHealthCenterAssignedDepartment(Long idDepartment);
    
    public List<CentroSalud> searchByDescripcion(String descripcion);
    
    public List<CentroSalud> findByIdList(Long id);
    
   public List<CentroSalud> findAllHealthCenterAssignedRedHealth(Long idRedSalud);
   
   public List<CentroSalud> findAllHealthCenterAssignedByCodeHealthNetwork(List<String> codeHealthNetwork);
}
