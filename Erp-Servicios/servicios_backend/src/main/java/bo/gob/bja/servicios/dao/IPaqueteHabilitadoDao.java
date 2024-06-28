package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long> {

    @Query(value = "select * from subsidio.paquete_habilitado where id_paquete_habilitado=:id and estado='ENTREGADO' limit 1", nativeQuery = true)
    public PaqueteHabilitado verificarPaqueteEntregado(Long id);

    @Query(value = "select ph.id_paquete_habilitado as codigo_paquete_habilitado,pm.descripcion as tipo_paquete,s.numero_formulario_suppv as numero_formulario, \n"
    		+ "case ph.numero_paquete when 1 then 5 when 2 then 6 when 3 then 7 when 4 then 8 end as mes_gestacion, cs.fecha_control as fecha_control_medico, \n"
    		+ "cs.fecha_control as fecha_limite_del, ph.fecha_vigente as fecha_limite_al, m.codigo as codigo_municipio, m.descripcion as municipio, \n"
    		+ "p.nro_documento as beneficiario_documento_identidad, coalesce(p.complemento, '') as beneficiario_complemento, \n"
    		+ "case p.extension when 'LP' then 'LA PAZ' when 'OR' then 'ORURO' when 'CH' then 'CHUQUISACA' when 'CB' then 'COCHABAMBA' \n"
    		+ "	when 'PT' then 'POTOSI' when 'TJ' then 'TARIJA' when 'SC' then 'SANTA CRUZ' when 'BE' then 'BENI' when 'PD' then 'PANDO' else '' \n"
    		+ "end as beneficiario_expedido, p.nombres as beneficiario_nombres, coalesce(p.primer_apellido, '') as beneficiario_primer_apellido, \n"
    		+ "coalesce(p.segundo_apellido, '') as beneficiario_segundo_apellido, coalesce(p.tercer_apellido, '') as beneficiario_tercer_apellido, \n"
    		+ "p.fecha_nacimiento as beneficiario_fecha_nacimiento, titular.nro_documento as persona_autorizada_documento_identidad, \n"
    		+ "titular.fecha_nacimiento as persona_autorizada_fecha_nacimiento, \n"
    		+ "coalesce(concat(trim(titular.nombres), ' ', trim(titular.primer_apellido), ' ', trim(titular.segundo_apellido), ' ', trim(titular.tercer_apellido)), '') as nombre_completo_titular, \n"
    		+ "coalesce(concat(medico.nombres, ' ', medico.primer_apellido, ' ', medico.segundo_apellido, ' ', medico.tercer_apellido), '') as medico_nombre_completo, ph.numero_paquete \n"
    		+ "from nucleo_bono.beneficiario b \n"
    		+ "inner join nucleo.persona p on p.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
    		+ "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
    		+ "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
    		+ "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
    		+ "inner join nucleo_bono.tipo_area ta on ta.id_parametrica = ph.id_parametrica \n"
    		+ "inner join rrhh.parametricas pm on pm.id_parametrica = ta.id_parametrica \n"
    		+ "inner join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centrosalud = ph.id_asignacion_centrosalud \n"
    		+ "inner join nucleo.centro_salud csa on csa.id_centro_salud = acs.id_centro_salud \n"
    		+ "inner join nucleo.municipio m on m.id_municipio = csa.id_municipio \n"
    		+ "inner join ( \n"
    		+ "	select s.id_subsidio, p.nro_documento, p.fecha_nacimiento, coalesce(p.primer_apellido, '') as primer_apellido, \n"
    		+ "		p.nombres, coalesce(p.segundo_apellido, '') as segundo_apellido, coalesce(p.tercer_apellido, '') as tercer_apellido \n"
    		+ "	from nucleo_bono.titular t \n"
    		+ "	inner join nucleo.persona p on p.idpersona = t.idpersona \n"
    		+ "	inner join subsidio.asignacion_titular_suppv ats on ats.id_titular = t.id_titular \n"
    		+ "	inner join subsidio.subsidio s on s.id_subsidio = ats.id_subsidio \n"
    		+ "	where ats.estado_registro = true and ats.estado \n"
    		+ ") titular on titular.id_subsidio = s.id_subsidio \n"
    		+ "inner join ( \n"
    		+ "	select p.*, acs.id_asignacion_centrosalud \n"
    		+ "	from rrhh.medico m \n"
    		+ "	inner join rrhh.empleado e on e.idpersona = m.idpersona \n"
    		+ "	inner join nucleo.persona p on p.idpersona = e.idpersona \n"
    		+ "	inner join rrhh.documento_asignacion da on da.idpersona = m.idpersona \n"
    		+ "	inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
    		+ ") medico on ph.id_asignacion_centrosalud = medico.id_asignacion_centrosalud \n"
    		+ "where --ph.id_paquete_habilitado not in(select et.idpaquetehabilitado from subsidio.entrega_paquete et where et.estado_registro) \n"
    		+ "ph.estado != 'ENTREGADO'\n"
    		+ "and concat(p.nro_documento, p.complemento) = :nroDocumento\n"
    		+ "and p.fecha_nacimiento = :fechaNacimiento\n"
    		+ "and s.numero_formulario_suppv != '' \n"
    		+ "and s.estado_registro = true \n"
    		+ "and s.estado_subsidio in ('ACTIVO','FINALIZADO')\n"
    		+ "and cs.fecha_control > cast(current_date - interval '12 month' as date)\n"
    		+ "and current_date <= ph.fecha_vigente \n"
    		+ "order by ph.numero_paquete \n"
    		+ "limit 1", nativeQuery = true)
    public List<Object[]> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);

    @Query(value = "select ph.id_paquete_habilitado as codigo_paquete_habilitado,pm.descripcion as tipo_paquete, s.numero_formulario_suppv as numero_formulario, \n"
    		+ "case ph.numero_paquete when 1 then 5 when 2 then 6 	when 3 then 7 when 4 then 8 end as mes_gestacion, cs.fecha_control as fecha_control_medico, \n"
    		+ "cs.fecha_control as fecha_limite_del, ph.fecha_vigente as fecha_limite_al, m.codigo as codigo_municipio, m.descripcion as municipio, \n"
    		+ "p.nro_documento as beneficiario_documento_identidad, coalesce(p.complemento, '') as beneficiario_complemento, \n"
    		+ "case p.extension when 'LP' then 'LA PAZ' when 'OR' then 'ORURO' when 'CH' then 'CHUQUISACA' when 'CB' then 'COCHABAMBA' \n"
    		+ "	when 'PT' then 'POTOSI' when 'TJ' then 'TARIJA' when 'SC' then 'SANTA CRUZ' when 'BE' then 'BENI' when 'PD' then 'PANDO' else '' \n"
    		+ "end as beneficiario_expedido, p.nombres as beneficiario_nombres, coalesce(p.primer_apellido, '') as beneficiario_primer_apellido, \n"
    		+ "coalesce(p.segundo_apellido, '') as beneficiario_segundo_apellido, coalesce(p.tercer_apellido, '') as beneficiario_tercer_apellido, \n"
    		+ "p.fecha_nacimiento as beneficiario_fecha_nacimiento, titular.nro_documento as persona_autorizada_documento_identidad, \n"
    		+ "titular.fecha_nacimiento as persona_autorizada_fecha_nacimiento, \n"
    		+ "coalesce(concat(trim(titular.nombres), ' ', trim(titular.primer_apellido), ' ', trim(titular.segundo_apellido), ' ', trim(titular.tercer_apellido)), '') as nombre_completo_titular, \n"
    		+ "coalesce(concat(medico.nombres, ' ', medico.primer_apellido, ' ', medico.segundo_apellido, ' ', medico.tercer_apellido), '') as medico_nombre_completo, ph.numero_paquete \n"
    		+ "from subsidio.actividad_beneficiaria ab \n"
    		+ "inner join nucleo_bono.beneficiario b on ab.id_persona = b.idpersona\n"
    		+ "inner join nucleo.persona p on p.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
    		+ "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
    		+ "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
    		+ "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
    		+ "inner join nucleo_bono.tipo_area ta on ta.id_parametrica = ph.id_parametrica \n"
    		+ "inner join rrhh.parametricas pm on pm.id_parametrica = ta.id_parametrica \n"
    		+ "inner join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centrosalud = ph.id_asignacion_centrosalud \n"
    		+ "inner join nucleo.centro_salud csa on csa.id_centro_salud = acs.id_centro_salud \n"
    		+ "inner join nucleo.municipio m on m.id_municipio = csa.id_municipio \n"
    		+ "inner join ( \n"
    		+ "	select s.id_subsidio, p.nro_documento, 	p.fecha_nacimiento, coalesce(p.primer_apellido, '') as primer_apellido,\n"
    		+ "	p.nombres, coalesce(p.segundo_apellido, '') as segundo_apellido, coalesce(p.tercer_apellido, '') as tercer_apellido \n"
    		+ "	from nucleo_bono.titular t \n"
    		+ "	inner join nucleo.persona p on p.idpersona = t.idpersona \n"
    		+ "	inner join subsidio.asignacion_titular_suppv ats on ats.id_titular = t.id_titular \n"
    		+ "	inner join subsidio.subsidio s on s.id_subsidio = ats.id_subsidio \n"
    		+ "	where ats.estado = true \n"
    		+ ") titular on titular.id_subsidio = s.id_subsidio \n"
    		+ "inner join ( \n"
    		+ "	select p.*, acs.id_asignacion_centrosalud \n"
    		+ "	from rrhh.medico m \n"
    		+ "	inner join rrhh.empleado e on e.idpersona = m.idpersona \n"
    		+ "	inner join nucleo.persona p on p.idpersona = e.idpersona \n"
    		+ "	inner join rrhh.documento_asignacion da on da.idpersona = m.idpersona \n"
    		+ "	inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
    		+ ") medico on ph.id_asignacion_centrosalud = medico.id_asignacion_centrosalud \n"
    		+ "join subsidio.actividad a on ab.id_actividad = a.id_actividad \n"
    		+ "where --ph.id_paquete_habilitado not in(select et.idpaquetehabilitado from subsidio.entrega_paquete et where et.estado_registro)  \n"
    		+ "ph.estado != 'ENTREGADO'\n"
    		+ "and ab.id_actividad = :idActividad\n"
    		+ "and s.numero_formulario_suppv != '' \n"
    		+ "and s.estado_registro = true \n"
    		+ "and ab.estado_registro = true \n"
    		+ "---and current_date between a.desde and a.hasta \n"
    		+ "and s.estado_subsidio in ('ACTIVO','FINALIZADO')\n"
    		+ "---and cs.fecha_control > cast(current_date - interval '12 month' as date)\n"
			+ "and ph.fecha_vigente >= a.desde \n"
    		+ "order by ph.numero_paquete", nativeQuery = true)
    public List<Object[]> paqueteHabilitadoBrigada(Long idActividad);

    @Query(value = " select ph.*\n"
            + "from subsidio.paquete_habilitado ph\n"
            + "join subsidio.control_subsidio cs on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
            + "join subsidio.subsidio s on s.id_subsidio = cs.idsubsidio\n"
            + "join nucleo_bono.embarazo e on e.id_inscripcion = s.idinscripcion\n"
            + "join nucleo_bono.beneficiario_condicion bc on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
            + "join subsidio.actividad_beneficiaria ab on ab.id_persona = bc.idpersona \n"
            + "where id_paquete_habilitado = :idPaquete\n"
            + "and ph.estado_registro and ph.estado = 'ACTIVO'\n"
            + "and cs.estado_registro and s.estado_registro \n"
            + "and bc.estado_registro and ab.estado_registro ", nativeQuery = true)
    public List<PaqueteHabilitado> verificarBrigada(Long idPaquete);

	@Query(value = "select ph.id_paquete_habilitado as codigo_paquete_habilitado,pm.descripcion as tipo_paquete,s.numero_formulario_suppv as numero_formulario, \n"
    		+ "case ph.numero_paquete when 1 then 5 when 2 then 6 when 3 then 7 when 4 then 8 end as mes_gestacion, cs.fecha_control as fecha_control_medico, \n"
    		+ "cs.fecha_control as fecha_limite_del, ph.fecha_vigente as fecha_limite_al, m.codigo as codigo_municipio, m.descripcion as municipio, \n"
    		+ "p.nro_documento as beneficiario_documento_identidad, coalesce(p.complemento, '') as beneficiario_complemento, \n"
    		+ "case p.extension when 'LP' then 'LA PAZ' when 'OR' then 'ORURO' when 'CH' then 'CHUQUISACA' when 'CB' then 'COCHABAMBA' \n"
    		+ "	when 'PT' then 'POTOSI' when 'TJ' then 'TARIJA' when 'SC' then 'SANTA CRUZ' when 'BE' then 'BENI' when 'PD' then 'PANDO' else '' \n"
    		+ "end as beneficiario_expedido, p.nombres as beneficiario_nombres, coalesce(p.primer_apellido, '') as beneficiario_primer_apellido, \n"
    		+ "coalesce(p.segundo_apellido, '') as beneficiario_segundo_apellido, coalesce(p.tercer_apellido, '') as beneficiario_tercer_apellido, \n"
    		+ "p.fecha_nacimiento as beneficiario_fecha_nacimiento, titular.nro_documento as persona_autorizada_documento_identidad, \n"
    		+ "titular.fecha_nacimiento as persona_autorizada_fecha_nacimiento, \n"
    		+ "coalesce(concat(trim(titular.nombres), ' ', trim(titular.primer_apellido), ' ', trim(titular.segundo_apellido), ' ', trim(titular.tercer_apellido)), '') as nombre_completo_titular, \n"
    		+ "coalesce(concat(medico.nombres, ' ', medico.primer_apellido, ' ', medico.segundo_apellido, ' ', medico.tercer_apellido), '') as medico_nombre_completo, ph.numero_paquete \n"
    		+ "from nucleo_bono.beneficiario b \n"
    		+ "inner join nucleo.persona p on p.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
    		+ "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
    		+ "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
    		+ "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
    		+ "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
    		+ "inner join nucleo_bono.tipo_area ta on ta.id_parametrica = ph.id_parametrica \n"
    		+ "inner join rrhh.parametricas pm on pm.id_parametrica = ta.id_parametrica \n"
    		+ "inner join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centrosalud = ph.id_asignacion_centrosalud \n"
    		+ "inner join nucleo.centro_salud csa on csa.id_centro_salud = acs.id_centro_salud \n"
    		+ "inner join nucleo.municipio m on m.id_municipio = csa.id_municipio \n"
    		+ "inner join ( \n"
    		+ "	select s.id_subsidio, p.nro_documento, p.fecha_nacimiento, coalesce(p.primer_apellido, '') as primer_apellido, \n"
    		+ "		p.nombres, coalesce(p.segundo_apellido, '') as segundo_apellido, coalesce(p.tercer_apellido, '') as tercer_apellido \n"
    		+ "	from nucleo_bono.titular t \n"
    		+ "	inner join nucleo.persona p on p.idpersona = t.idpersona \n"
    		+ "	inner join subsidio.asignacion_titular_suppv ats on ats.id_titular = t.id_titular \n"
    		+ "	inner join subsidio.subsidio s on s.id_subsidio = ats.id_subsidio \n"
    		+ "	where ats.estado_registro = true and ats.estado \n"
    		+ ") titular on titular.id_subsidio = s.id_subsidio \n"
    		+ "inner join ( \n"
    		+ "	select p.*, acs.id_asignacion_centrosalud \n"
    		+ "	from rrhh.medico m \n"
    		+ "	inner join rrhh.empleado e on e.idpersona = m.idpersona \n"
    		+ "	inner join nucleo.persona p on p.idpersona = e.idpersona \n"
    		+ "	inner join rrhh.documento_asignacion da on da.idpersona = m.idpersona \n"
    		+ "	inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
    		+ ") medico on ph.id_asignacion_centrosalud = medico.id_asignacion_centrosalud \n"
    		+ "where --ph.id_paquete_habilitado not in(select et.idpaquetehabilitado from subsidio.entrega_paquete et where et.estado_registro) \n"
    		+ "ph.estado != 'ENTREGADO'\n"
    		+ "and concat(p.nro_documento, p.complemento) = :nroDocumento\n"
    		+ "and p.fecha_nacimiento = :fechaNacimiento\n"
    		+ "and s.numero_formulario_suppv != '' \n"
    		+ "and s.estado_registro = true \n"
    		+ "and s.estado_subsidio in ('ACTIVO','FINALIZADO')\n"
    		+ "and cs.fecha_control > cast(current_date - interval '12 month' as date)\n"
    		+ "order by ph.numero_paquete", nativeQuery = true)
    public List<Object[]> allPaquetesHabilitados(String nroDocumento, Date fechaNacimiento);

	@Query(value = "select ph.*\n" + 
				"from subsidio.paquete_habilitado ph \n" + 
				"inner join subsidio.control_subsidio cs on ph.idcontrolsubsidio = cs.id_control_subsidio \n" + 
				"inner join subsidio.subsidio s on s.id_subsidio = cs.idsubsidio\n" +
				"inner join nucleo_bono.embarazo e on e.id_inscripcion = s.idinscripcion\n" +
				"inner join nucleo_bono.beneficiario_condicion bc on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n" +
				"inner join subsidio.actividad_beneficiaria ab on ab.id_persona = bc.idpersona\n" + 
				"inner join subsidio.actividad a on a.id_actividad = ab.id_actividad \n" + 
				"where ph.id_paquete_habilitado = :idPaquete\n" + 
				"and ph.estado_registro and ph.estado = 'ACTIVO'\n" + 
				"and cs.estado_registro and s.estado_registro \n" + 
				"and bc.estado_registro and ab.estado_registro \n" +
				"and :fechaEntrega between a.desde and a.hasta ", nativeQuery = true)
    public List<PaqueteHabilitado> verificarBrigadaActualParaEntrega(LocalDate fechaEntrega, Long idPaquete);
}
