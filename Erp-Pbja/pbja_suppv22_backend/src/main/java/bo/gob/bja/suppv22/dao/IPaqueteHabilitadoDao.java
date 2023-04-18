package bo.gob.bja.suppv22.dao;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.ControlSubsidio;
import bo.gob.bja.suppv22.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long> {

        public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);

        @Query(value = "select ph.* \n"
                        + "from subsidio.paquete_habilitado ph inner join subsidio.control_subsidio cs \n"
                        + "on ph.idcontrolsubsidio = cs.id_control_subsidio inner join subsidio.subsidio s \n"
                        + "on cs.idsubsidio = s.id_subsidio inner join nucleo_bono.embarazo e \n"
                        + "on s.idinscripcion = e.id_inscripcion inner join nucleo_bono.beneficiario_condicion bc \n"
                        + "on e.id_beneficiario_condicion = bc.id_beneficiario_condicion inner join nucleo_bono.beneficiario b \n"
                        + "on bc.idpersona = b.idpersona \n"
                        + "where bc.idpersona = :idBeneficiario", nativeQuery = true)
        public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario);

        @Query(value = "select ph.id_paquete_habilitado as codigo_paquete_habilitado, pm.descripcion as tipo_paquete, \n"
                        + "ph.numero_formulario_suppv as numero_formulario, case ph.numero_paquete when 1 then 5 when 2 then 6 when 3 then 7 when 4 then 8 end as mes_gestacion, cs.fecha_control as fecha_control_medico, \n"
                        + "cs.fecha_control as fecha_limite_del, ph.fecha_vigente as fecha_limite_al, m.descripcion as municipio, \n"
                        + "p.nro_documento as beneficiario_documento_identidad, p.complemento as beneficiario_complemento, \n"
                        + "case p.extension when 'LP' then 'LA PAZ' when 'OR' then 'ORURO' when 'CH' then 'CHUQUISACA' when 'CB' then 'COCHABAMBA' when 'PT' then 'POTOSI' \n"
                        + "when 'TJ' then 'TARIJA' when 'SC' then 'SANTA CRUZ' when 'BE' then 'BENI' when 'PD' then 'PANDO' else '' end as beneficiario_expedido, \n"
                        + "p.nombres as beneficiario_nombres, p.primer_apellido as beneficiario_primer_apellido, p.segundo_apellido as beneficiario_segundo_apellido, \n"
                        + "p.tercer_apellido as beneficiario_tercer_apellido, p.fecha_nacimiento as beneficiario_fecha_nacimiento, \n"
                        + "titular.nro_documento as persona_autorizada_documento_identidad, titular.fecha_nacimiento as persona_autorizada_fecha_nacimiento, \n"
                        + "concat(titular.nombres, ' ', titular.primer_apellido, ' ', titular.segundo_apellido, titular.tercer_apellido) as nombre_completo_titular, \n"
                        + "concat(medico.nombres, ' ', medico.primer_apellido, ' ', medico.segundo_apellido, ' ', medico.tercer_apellido) as medico_nombre_completo \n"
                        + "from nucleo_bono.beneficiario b \n"
                        + "inner join nucleo.persona p on p.idpersona = b.idpersona \n"
                        + "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
                        + "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
                        + "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
                        + "inner join nucleo_bono.tipo_area ta on ta.id_parametrica = s.id_parametrica \n"
                        + "inner join rrhh.parametricas pm on pm.id_parametrica = ta.id_parametrica \n"
                        + "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
                        + "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
                        + "inner join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centrosalud = ph.id_asignacion_centrosalud \n"
                        + "inner join nucleo.centro_salud csa on csa.id_centro_salud = acs.id_centro_salud \n"
                        + "inner join nucleo.municipio m on m.id_municipio = csa.id_municipio \n"
                        + "inner join ( \n"
                        + "   select s.id_subsidio , p.nro_documento ,p.fecha_nacimiento ,p.primer_apellido, p.nombres, \n"
                        + "   p.segundo_apellido, p.tercer_apellido \n"
                        + "       from nucleo_bono.titular t \n"
                        + "       inner join nucleo.persona p on p.idpersona = t.idpersona \n"
                        + "       inner join subsidio.asignacion_titular_suppv ats on ats.id_titular  = t.id_titular \n"
                        + "       inner join subsidio.subsidio s on s.id_subsidio = ats.id_subsidio \n"
                        + "       where ats.estado = true \n"
                        + ") titular on titular.id_subsidio= s.id_subsidio \n"
                        + "inner join (select p.*, acs.id_asignacion_centrosalud \n"
                        + "        from rrhh.medico m \n"
                        + "     inner join rrhh.empleado e on e.idpersona = m.idpersona \n"
                        + "     inner join nucleo.persona p on p.idpersona = e.idpersona \n"
                        + "     inner join rrhh.documento_asignacion da on da.idpersona = m.idpersona \n"
                        + "     inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
                        + "     where acs.activo = true \n"
                        + ") medico on ph.id_asignacion_centrosalud = medico.id_asignacion_centrosalud \n"
                        + "where concat(p.nro_documento, p.complemento) = :nroDocumento and p.fecha_nacimiento = :fechaNacimiento \n"
                        + "and ph.numero_formulario_suppv != '' and s.estado = true", nativeQuery = true)
        public List<Object[]> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);
}
