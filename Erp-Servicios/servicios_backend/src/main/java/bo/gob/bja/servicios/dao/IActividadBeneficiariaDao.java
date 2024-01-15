package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.ActividadBeneficiaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadBeneficiariaDao extends JpaRepository<ActividadBeneficiaria, Long> {

    @Query(value = "select ph.id_paquete_habilitado,\n"
            + "            concat(p.nro_documento , coalesce(p.complemento, '')) as nro_cedula, \n"
            + "            coalesce(p.\"extension\", '') as id_expedido,\n"
            + "            case \n"
            + "               	p.extension when 'LP' then 'LA PAZ' \n"
            + "            	when 'OR' then 'ORURO' \n"
            + "            	when 'CH' then 'CHUQUISACA' \n"
            + "            	when 'CB' then 'COCHABAMBA' \n"
            + "            	when 'PT' then 'POTOSI' \n"
            + "            	when 'TJ' then 'TARIJA' \n"
            + "            	when 'SC' then 'SANTA CRUZ' \n"
            + "            	when 'BE' then 'BENI' \n"
            + "            	when 'PD' then 'PANDO' \n"
            + "            	else '' \n"
            + "            end as expedido, \n"
            + "            p.nombres as nombres,\n"
            + "            coalesce(p.primer_apellido, '') as apellido_paterno, \n"
            + "            coalesce(p.segundo_apellido, '') as apellido_materno,\n"
            + "            coalesce(p.tercer_apellido, '') as tercer_apellido, \n"
            + "            p.fecha_nacimiento as fecha_nacimiento,\n"
            + "            cs.fecha_control as fecha_control,\n"
            + "            case \n"
            + "            	ph.numero_paquete when 1 then 5 \n"
            + "            	when 2 then 6 \n"
            + "            	when 3 then 7 \n"
            + "            	when 4 then 8 \n"
            + "            end as mes_gestacion,         \n"
            + "            trim(concat(coalesce(medico.nombres, ''), ' ', coalesce(medico.primer_apellido, ''), ' ', coalesce(medico.segundo_apellido, ''), ' ', coalesce(medico.tercer_apellido, ''))) as nombre_medico,\n"
            + "            s.numero_formulario_suppv as boleta_control,\n"
            + "            p2.descripcion as tipo_subsidio\n"
            + "            from nucleo_bono.embarazo e join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
            + "            join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
            + "            join subsidio.control_subsidio cs on cs.idsubsidio  = s.id_subsidio \n"
            + "            join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
            + "            join nucleo.persona p on p.idpersona = bc.idpersona \n"
            + "            join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centrosalud = ph.id_asignacion_centrosalud \n"
            + "            join rrhh.documento_asignacion da on da.id_documento_asignacion = acs.id_documento_asignacion \n"
            + "            join nucleo.persona medico on medico.idpersona = da.idpersona \n"
            + "            join subsidio.actividad_beneficiaria ab on ab.id_persona = p.idpersona \n"
            + "            join subsidio.actividad a on a.id_actividad = ab.id_actividad   \n"
            + "            join rrhh.parametricas p2 on p2.id_parametrica = ph.id_parametrica  \n"
            + "            where ph.id_paquete_habilitado not in(select et.idpaquetehabilitado from subsidio.entrega_paquete et where et.estado_registro)\n"
            + "            and s.numero_formulario_suppv != ''\n"
            + "            and s.estado_registro = true \n"
            + "            and s.estado_subsidio in ('ACTIVO','FINALIZADO') \n"
            + "            and a.estado_actividad = 'FINALIZADO' \n"
            + "			and a.id_actividad = :id \n"
            + "            and cs.fecha_control > TO_DATE(extract(year from current_date) || '-' || TO_CHAR((extract(month from current_date ) - 9), 'fm00') || '-01','YYYY-MM-DD')\n"
            + "            order by p.primer_apellido, p.segundo_apellido, p.nombres, cs.fecha_control desc", nativeQuery = true)
    public List<Object[]> beneficiariasHabilitadasActividades(Long id);
}
