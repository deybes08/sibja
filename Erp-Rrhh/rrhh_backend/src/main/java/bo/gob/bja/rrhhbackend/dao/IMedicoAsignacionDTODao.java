package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.dto.MedicoAsignacionDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IMedicoAsignacionDTODao extends JpaRepository<MedicoAsignacionDTO, Long> {

    @Query(value = " select * \n"
            + "from rrhh.f_buscador_medicos_asignaciones(:nombre) \n"
            + "where iduo = :iduo ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos_asignaciones(:nombre) where iduo = :iduo ",
            nativeQuery = true)
    Page<MedicoAsignacionDTO> listarMedicosInfraestructuraAsignacion(String nombre, Pageable pageable, Long iduo);
}
