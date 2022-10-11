package bo.gob.bja.rrhhbackend.daoSecondary;

import bo.gob.bja.rrhhbackend.entitiesSecondary.MedicoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IMedicoDTODao extends JpaRepository<MedicoDTO, Long> {

    @Query(value = "select * from rrhh.f_buscador_medicos(?1) ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(?1) ",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicos(String nombre, Pageable pageable);
}
