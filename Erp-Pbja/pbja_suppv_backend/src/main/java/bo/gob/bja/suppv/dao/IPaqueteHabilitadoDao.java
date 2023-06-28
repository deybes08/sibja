package bo.gob.bja.suppv.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.DetalleInscritasDTO;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long> {

    @Query(value = "select \n"
            + "	ph.* \n"
            + "from \n"
            + "	subsidio.paquete_habilitado ph \n"
            + "inner join subsidio.control_subsidio cs on \n"
            + "	cs.id_control_subsidio = ph.idcontrolsubsidio \n"
            + "inner join subsidio.subsidio s on \n"
            + "	s.id_subsidio = cs.idsubsidio \n"
            + "where \n"
            + "	s.id_subsidio = :idSubsidio and cs.estado_registro and s.estado_registro and ph.estado_registro \n"
            + " order by ph.numero_paquete asc", nativeQuery = true)
    List<PaqueteHabilitado> findPaqueteHabilitadosBySubsidio(Long idSubsidio);

    @Query(value = "select \n"
            + "	ph.* \n"
            + "from \n"
            + "	subsidio.paquete_habilitado ph \n"
            + "inner join subsidio.control_subsidio cs on \n"
            + "	cs.id_control_subsidio = ph.idcontrolsubsidio \n"
            + "inner join subsidio.subsidio s on \n"
            + "	s.id_subsidio = cs.idsubsidio \n"
            + "where cs.primera_habilitacion and\n"
            + "	s.id_subsidio = :idSubsidio and cs.estado_registro and s.estado_registro and ph.estado_registro \n"
            + " limit 1", nativeQuery = true)
    PaqueteHabilitado findPrimerPaqueteHabilitadoBySubsidio(Long idSubsidio);

    @Query(value = "select ph.*\n"
            + "from subsidio.paquete_habilitado ph \n"
            + "join subsidio.control_subsidio cs on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
            + "join subsidio.subsidio s on s.id_subsidio = cs.idsubsidio \n"
            + "where s.id_subsidio = :idSubsidio and ph.estado = 'ACTIVO' and cs.estado_registro and s.estado_registro", nativeQuery = true)
    PaqueteHabilitado verificarPrimerPaquete(Long idSubsidio); 
    
    PaqueteHabilitado findByIdPaqueteHabilitadoAndEstado(Long idPaquete, String estado);
}
