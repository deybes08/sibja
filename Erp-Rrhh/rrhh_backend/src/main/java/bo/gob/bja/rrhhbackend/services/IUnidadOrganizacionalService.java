package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.UnidadOrganizacional;

public interface IUnidadOrganizacionalService {
    
    public List<UnidadOrganizacional> findByAll();
    
    public UnidadOrganizacional findById(Long id);
    
    public UnidadOrganizacional save(UnidadOrganizacional uo);
    
    public List<UnidadOrganizacional> findByEstadoRegistro();  
    
    public List<UnidadOrganizacional> findByDirecccionAdministrativa(Long idda);
    
    public List<UnidadOrganizacional> findByIdInfraestructura(Long id);
    
    public List<UnidadOrganizacional> infraestructuraPorUsuario(String usuario);
    
    public List<UnidadOrganizacional> infraestructuraPorUsuarioCompleto(String usuario);

    public UnidadOrganizacional findByInfraestructura(Long idInfraestructura);

    public UnidadOrganizacional unidadOrganizacionalByMemorandum(Long idMemorandum);
}
