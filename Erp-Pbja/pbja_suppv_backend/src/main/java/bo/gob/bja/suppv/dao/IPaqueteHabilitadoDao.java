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

        @Query(value = "select ph.*\n"
                        + "from subsidio.paquete_habilitado ph \n"
                        + "join subsidio.control_subsidio cs on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
                        + "join subsidio.subsidio s on s.id_subsidio = cs.idsubsidio \n"
                        + "where s.id_subsidio = :idSubsidio and cs.estado_registro and s.estado_registro\n"
                        + "order by ph.fecha_hasta desc \n"
                        + "limit 1", nativeQuery = true)
        PaqueteHabilitado getFechaUltimoPaquete(Long idSubsidio);

        @Query(value = "select \n"
                        + "	ph.estado, \n"
                        + "	ph.id_paquete_habilitado, \n"
                        + "	p2.descripcion as area, \n"
                        + "	ph.numero_paquete, \n"
                        + "     ph.fecha_vigente, \n"
                        + "    CASE \n"
                        + "        when pds.nombre is null THEN 'NO ENTREGADO' \n"
                        + "        ELSE pds.nombre \n"
                        + "    END AS punto_distribucion, \n"
                        + "    CASE \n"
                        + "        when ep.fecha_entrega is null THEN 'SIN FECHA' \n"
                        + "        ELSE cast(ep.fecha_entrega as varchar) \n"
                        + "    END AS fecha_entrega, \n"
                        + "    CASE \n"
                        + "        when ep.hora_entrega is null THEN 'SIN HORA' \n"
                        + "        ELSE cast(ep.hora_entrega as varchar) \n"
                        + "    END AS hora_entrega, \n"
                        + "    CASE \n"
	                + "        when ep.entregado_brigada is null then false \n"
	                + "        else ep.entregado_brigada \n"
                        + "    END AS entregado_brigada \n"
                        + "from nucleo.persona p \n"
                        + "inner join nucleo_bono.beneficiario b on b.idpersona = p.idpersona \n"
                        + "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
                        + "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
                        + "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
                        + "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
                        + "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
                        + "inner join rrhh.parametricas p2 on p2.id_parametrica = ph.id_parametrica \n"
                        + "inner join nucleo_bono.tipo_area ta on ta.id_parametrica = p2.id_parametrica \n"
                        + "left join subsidio.entrega_paquete ep on ep.idpaquetehabilitado = ph.id_paquete_habilitado \n"
                        + "left join subsidio.punto_distribucion_sedem pds on pds.id_punto_distribucion_sedem = ep.idpuntodistribucionsedem \n"
                        + "where \n"
                        + "	s.id_subsidio = :idSubsidio \n"
                        + "order by ph.estado desc", nativeQuery = true)
        public List<Object[]> getDetallePaquetesHabilitados(Long idSubsidio);

        @Query(value = "select \n"
                        + "	ph.* \n"
                        + "from \n"
                        + "	subsidio.paquete_habilitado ph \n"
                        + "inner join subsidio.control_subsidio cs on \n"
                        + "	cs.id_control_subsidio = ph.idcontrolsubsidio \n"
                        + "inner join subsidio.subsidio s on \n"
                        + "	s.id_subsidio = cs.idsubsidio \n"
                        + "where \n"
                        + "	s.id_subsidio = :idSubsidio \n"
                        + "     and ph.estado <> 'ANULADO' \n"
                        + "	and ph.numero_paquete = :nroPaquete", nativeQuery = true)
        List<PaqueteHabilitado> verificarPaqueteHabilitado(Long idSubsidio, Integer nroPaquete);


        @Query(value = "select   \n" +
                "    p.nro_documento,  \n" +
                "    p.fecha_nacimiento,  \n" +
                "    concat(p.nombres, ' ', p.primer_apellido, ' ', p.segundo_apellido) as nombre_completo,  \n" +
                "    ph.fecha_vigente as fecha_habilitacion,  \n" +
                "    s.numero_formulario_suppv,  \n" +
                "    ph.numero_paquete,  \n" +
                "    s.estado_subsidio  \n" +
                "from  \n" +
                "    subsidio.paquete_habilitado ph  \n" +
                "inner join subsidio.control_subsidio cs on  \n" +
                "    cs.id_control_subsidio = ph.idcontrolsubsidio  \n" +
                "inner join subsidio.subsidio s on  \n" +
                "    s.id_subsidio = cs.idsubsidio  \n" +
                "inner join nucleo_bono.embarazo e on  \n" +
                "    e.id_inscripcion = s.idinscripcion  \n" +
                "inner join nucleo_bono.beneficiario_condicion bc on  \n" +
                "    bc.id_beneficiario_condicion = e.id_beneficiario_condicion  \n" +
                "inner join nucleo_bono.beneficiario b on  \n" +
                "    b.idpersona = bc.idpersona  \n" +
                "inner join nucleo.persona p on  \n" +
                "    p.idpersona = b.idpersona  \n" +
                "where  \n" +
                "    s.estado_subsidio = 'ACTIVO'                               \n" +
                "    and s.estado_registro  \n" +
                "    and ph.estado_registro  \n" +
                "    and ph.estado = 'ACTIVO'\n" +
                "    and \n" +
                "\tCASE \n" +
                "        WHEN :param = 0 \n" +
                "        THEN ph.fecha_vigente BETWEEN CURRENT_DATE AND date(CURRENT_DATE + INTERVAL '7 days')\n" +
                "        ELSE ph.fecha_vigente BETWEEN  date(CURRENT_DATE - INTERVAL '30 days')  AND date(CURRENT_DATE - INTERVAL '1 days')  \n" +
                "     END\n" +
                "    and \n" +
                " \tCASE \n" +
                "        WHEN :usuarioCreacion is null THEN true\n" +
                "        ELSE ph.usuario_creacion=:usuarioCreacion \n" +
                "     END"+
                " ORDER BY \n" +
                "    ph.fecha_vigente DESC, \n" +
                "    nombre_completo ASC, \n" +
                "    ph.numero_paquete ASC ", nativeQuery = true)
        List<Object[]> paquetesHabilitadoNoVigentes(String usuarioCreacion,Integer param);
}
