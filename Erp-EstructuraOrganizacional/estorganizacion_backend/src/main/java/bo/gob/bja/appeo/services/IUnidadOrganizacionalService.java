package bo.gob.bja.appeo.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.appeo.entities.UnidadOrganizacional;

public interface IUnidadOrganizacionalService {
    
    public List<UnidadOrganizacional> findByAll();
    
    public UnidadOrganizacional findById(Long id);
    
    public UnidadOrganizacional save(UnidadOrganizacional uo);
    
    public List<UnidadOrganizacional> findByEstadoRegistro();  
    
    public List<UnidadOrganizacional> findByDirecccionAdministrativa(Long idda);
    
    public Page<UnidadOrganizacional> findUnidadOrganizacional(Long idda, String descripcion, Pageable pageable); 
    
    public List<UnidadOrganizacional> findByIdInfraestructura(Long id);
    
    public List<UnidadOrganizacional> infraestructuraPorUsuario(String usuario);
    
    public List<UnidadOrganizacional> infraestructuraPorUsuarioCompleto(String usuario);

    public UnidadOrganizacional findByInfraestructura(Long idInfraestructura);

    public UnidadOrganizacional unidadOrganizacionalByMemorandum(Long idMemorandum);
}
