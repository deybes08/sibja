package bo.gob.bja.rrhhbackend.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Administrativo;
import bo.gob.bja.rrhhbackend.dto.AdministrativoDTO;

public interface IAdministrativoService {

    public Administrativo findById(Long id);

    public Administrativo save(Administrativo administrativo);

    public Page<Administrativo> findEmpleadoAdministrativo(String nombre, Pageable pageable);
    
    public Page<AdministrativoDTO> listarAdministrativos(String nombre, Pageable pageable);
    
    public Page<AdministrativoDTO> listarAdministrativosInfraestructura(String nombre, Pageable pageable, Long iduo);
    
    public Page<AdministrativoDTO> listarAdministrativosActivos(String nombre, Pageable pageable);
    
    public Page<AdministrativoDTO> listarAdministrativosPasivos(String nombre, Pageable pageable);
    
    public Page<AdministrativoDTO> listarAdministrativosInfraestructuraSinCondicion(String nombre, Pageable pageable);

}
