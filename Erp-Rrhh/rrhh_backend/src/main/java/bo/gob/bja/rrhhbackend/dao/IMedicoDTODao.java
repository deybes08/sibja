package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.dto.MedicoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IMedicoDTODao extends JpaRepository<MedicoDTO, Long> {

    @Query(value = "select * from rrhh.f_buscador_medicos(?1) ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(?1) ",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicos(String nombre, Pageable pageable);

    @Query(value = "select * from rrhh.f_buscador_medicos(?1) where estado = true ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(?1) where estado = true",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicosActivos(String nombre, Pageable pageable);

    @Query(value = "select * from rrhh.f_buscador_medicos(?1) where estado = false ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(?1) where estado = false ",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicosPasivos(String nombre, Pageable pageable);

    @Query(value = " select * \n"
            + "from rrhh.f_buscador_medicos(:nombre) \n"
            + "where iduo = :iduo ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(:nombre) where iduo = :iduo ",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicosInfraestructura(String nombre, Pageable pageable, Long iduo);
    
    @Query(value = " select * \n"
            + "from rrhh.f_buscador_medicos(:nombre) \n"
            + "where iduo isnull ",
            countQuery = "select count(*) from rrhh.f_buscador_medicos(:nombre) where iduo isnull ",
            nativeQuery = true)
    Page<MedicoDTO> listarMedicosInfraestructuraSinCondicion(String nombre, Pageable pageable);
    
}
