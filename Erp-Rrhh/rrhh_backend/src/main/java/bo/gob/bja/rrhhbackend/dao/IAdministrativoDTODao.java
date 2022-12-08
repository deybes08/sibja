package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.dto.AdministrativoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAdministrativoDTODao extends JpaRepository<AdministrativoDTO, Long> {

    @Query(value = "select * from rrhh.f_buscador_administrativos(?1) ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(?1) ",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativos(String nombre, Pageable pageable);

    @Query(value = "select * from rrhh.f_buscador_administrativos(?1) where estado=true ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(?1) where estado=true",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativosActivos(String nombre, Pageable pageable);

    @Query(value = "select * from rrhh.f_buscador_administrativos(?1) where estado=false ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(?1) where estado=false ",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativosPasivos(String nombre, Pageable pageable);

    @Query(value = " select * \n"
            + "from rrhh.f_buscador_administrativos(:nombre) \n"
            + "where iduo = :iduo ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(:nombre) where iduo = :iduo ",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativosInfraestructura(String nombre, Pageable pageable, Long iduo);
    
    @Query(value = " select * \n"
            + "from rrhh.f_buscador_administrativos(:nombre) \n"
            + "where iduo isnull ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(:nombre) where iduo isnull ",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativosInfraestructuraSinCondicion(String nombre, Pageable pageable);
}
