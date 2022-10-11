package bo.gob.bja.rrhhbackend.daoSecondary;

import bo.gob.bja.rrhhbackend.entitiesSecondary.AdministrativoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAdministrativoDTODao extends JpaRepository<AdministrativoDTO, Long> {

    @Query(value = "select * from rrhh.f_buscador_administrativos(?1) ",
            countQuery = "select count(*) from rrhh.f_buscador_administrativos(?1) ",
            nativeQuery = true)
    Page<AdministrativoDTO> listarAdministrativos(String nombre, Pageable pageable);
}
