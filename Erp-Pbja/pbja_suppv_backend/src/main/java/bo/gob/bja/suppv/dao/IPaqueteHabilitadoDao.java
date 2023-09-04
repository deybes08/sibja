package bo.gob.bja.suppv.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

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

        @Query(value = "select  \n"
                        + "    p.nro_documento, \n"
                        + "    p.fecha_nacimiento, \n"
                        + "    concat(p.nombres, ' ', p.primer_apellido, ' ', p.segundo_apellido) as nombre_completo, \n"
                        + "    cs.fecha_control as fecha_habilitacion, \n"
                        + "    s.numero_formulario_suppv, \n"
                        + "    ph.numero_paquete, \n"
                        + "    s.estado_subsidio \n"
                        + "from \n"
                        + "    subsidio.paquete_habilitado ph \n"
                        + "inner join subsidio.control_subsidio cs on \n"
                        + "    cs.id_control_subsidio = ph.idcontrolsubsidio \n"
                        + "inner join subsidio.subsidio s on \n"
                        + "    s.id_subsidio = cs.idsubsidio \n"
                        + "inner join nucleo_bono.embarazo e on \n"
                        + "    e.id_inscripcion = s.idinscripcion \n"
                        + "inner join nucleo_bono.beneficiario_condicion bc on \n"
                        + "    bc.id_beneficiario_condicion = e.id_beneficiario_condicion \n"
                        + "inner join nucleo_bono.beneficiario b on \n"
                        + "    b.idpersona = bc.idpersona \n"
                        + "inner join nucleo.persona p on \n"
                        + "    p.idpersona = b.idpersona \n"
                        + "where \n"
                        + "    s.estado_subsidio = 'ACTIVO' \n"
                        + "    or s.estado_subsidio = 'FINALIZADO' \n"
                        + "    and cs.fecha_control between :fechaInicial and :fechaFinal \n"
                        + "    and s.estado_registro \n"
                        + "    and ph.estado_registro \n"
                        + "    and ph.estado = 'ACTIVO'", nativeQuery = true)
        List<Object[]> getAllPackageToActive(LocalDate fechaInicial, LocalDate fechaFinal);
}
